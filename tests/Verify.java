import de.uka.ilkd.key.control.KeYEnvironment;
import de.uka.ilkd.key.proof.io.ProofSaver;
import java.io.File;
import static de.uka.ilkd.key.strategy.StrategyProperties.*;

public final class Verify {
    public static void main(String[] args) throws Exception {
        if (args.length == 1 && args[0].equals("replay")) {
            var saved = KeYEnvironment.load(new File("proofs/BinarySearch.proof").getCanonicalFile());
            try {
                var proof = saved.getLoadedProof();
                if (saved.getReplayResult().hasErrors() || !proof.closed()) {
                    throw new AssertionError("Replay failed");
                }
                System.out.println(proof.getStatistics());
                System.out.println("Replay OK. Open goals: " + proof.openGoals().size());
            } finally {
                saved.dispose();
            }
            return;
        }
        var choices = de.uka.ilkd.key.settings.ProofSettings.DEFAULT_SETTINGS.getChoiceSettings();
        var options = new java.util.HashMap<>(choices.getDefaultChoices());
        options.put("intRules", "intRules:arithmeticSemanticsCheckingOF");
        choices.setDefaultChoices(options);
        var env = KeYEnvironment.load(new File("src/BinarySearch.java").getCanonicalFile());
        try {
            for (var contract : env.getSpecificationRepository().getAllContracts()) {
                if (!contract.getName().contains("BinarySearch") ||
                    !contract.getName().contains("search")) continue;
                System.out.println("Contract: " + contract.getName());
                var proof = env.createProof(contract.createProofObl(env.getInitConfig(), contract));
                proof.getSettings().getStrategySettings().setMaxSteps(15000);
                var settings = proof.getSettings().getStrategySettings();
                var props = settings.getActiveStrategyProperties();
                props.setProperty(NON_LIN_ARITH_OPTIONS_KEY, NON_LIN_ARITH_DEF_OPS);
                props.setProperty(QUANTIFIERS_OPTIONS_KEY, QUANTIFIERS_INSTANTIATE);
                settings.setActiveStrategyProperties(props);
                proof.setActiveStrategy(env.getInitConfig().getProfile()
                        .getDefaultStrategyFactory().create(proof, props));
                env.getProofControl().startAndWaitForAutoMode(proof);
                System.out.println(proof.getStatistics());
                System.out.println("Open goals: " + proof.openGoals().size());
                if (!proof.closed()) {
                    for (var g : proof.openGoals()) System.out.println(g.sequent());
                    throw new AssertionError("Proof incomplete");
                }
                File output = new File("build/BinarySearch.proof").getCanonicalFile();
                output.getParentFile().mkdirs();
                ProofSaver.saveToFile(output, proof);
                System.out.println("Proof closed and saved.");
                return;
            }
            throw new IllegalStateException("No search contract found");
        } finally {
            env.dispose();
        }
    }
}
