import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.*;


public class MinMoves {
    public static void main(String[] args) throws UnsupportedEncodingException {
        if (args.length != 1) {
            System.err.println("Укажите путь к файлу с элементами массива");
            System.exit(1);
        }
        List<Integer> nums = scanFile(args[0]);
        int minMoves = calcMoves(nums);
        if(minMoves>20) {
            System.out.println("20 ходов недостаточно " +
                    "для приведения всех элементов массива к одному числу");
        } else {
            System.out.println("Минимальное количество ходов: " + minMoves);
        }
    }

    public static int calcMoves(List<Integer> nums) {
        Collections.sort(nums);
        int median;
        if (nums.size() % 2 == 0) {
            median = (nums.get(nums.size()/2) + nums.get(nums.size()/2-1))/2;
        } else {
            median = nums.get(nums.size()/2);
        }
        int minMoves = 0;
        for (int num : nums) {
            minMoves += Math.abs(num - median);
        }
        return minMoves;
    }

    public static List<Integer> scanFile(String fileName) {
        List<Integer> nums = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(fileName)).useLocale(Locale.US)) {
            while (scanner.hasNextInt()) {
                nums.add(scanner.nextInt());
            }
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + fileName);
            System.exit(1);
        }
        return nums;
    }
}
