import java.util.Arrays;
import java.util.Scanner;

public final class Main {
    private static int run(int[] a, int key) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) {
                throw new IllegalArgumentException("Масив має бути впорядкований за неспаданням.");
            }
        }
        int result = BinarySearch.search(a, key);
        System.out.printf("%s, ключ %d → %s%n", Arrays.toString(a), key,
                result == -1 ? "не знайдено (-1)" : "індекс " + result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Бінарний пошук. Індекси починаються з нуля.");
        if (args.length == 1 && args[0].equals("demo")) {
            int[] data = {2, 5, 8, 12, 16, 23, 38};
            run(data, 23);
            run(data, 15);
            run(new int[]{1, 4, 4, 4, 7}, 4);
            run(new int[0], 0);
            return;
        }
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("Числа за неспаданням через пробіл (Enter – порожній масив, q – вихід): ");
            if (!in.hasNextLine()) break;
            String line = in.nextLine().trim();
            if (line.equalsIgnoreCase("q")) break;
            try {
                int[] a = line.isEmpty() ? new int[0] :
                        Arrays.stream(line.split("\\s+")).mapToInt(Integer::parseInt).toArray();
                System.out.print("Ключ пошуку: ");
                if (!in.hasNextLine()) break;
                run(a, Integer.parseInt(in.nextLine().trim()));
            } catch (NumberFormatException e) {
                System.out.println("Введіть цілі числа в діапазоні типу int.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
