public class RoundArrayPath
{
    public static void main( String[] args )
    {
        int[] params = checkArgs(args);
        commonPath(params[0], params[1], params[2], params[3]);
    }

    private static int[] checkArgs(String[] args) {
        if (args.length != 4) {
            throw new IllegalArgumentException("Необходимо последовательно ввести значения n и m для 2-х массивов (4 аргумента)");
        }
        try{
            int n1 = Integer.parseInt(args[0]);
            int m1 = Integer.parseInt(args[1]);
            int n2 = Integer.parseInt(args[2]);
            int m2 = Integer.parseInt(args[3]);
            if (n1 <= 0 || m1 <= 0 || n2 <= 0 || m2 <= 0) {
                throw new IllegalArgumentException("Числа должны быть положительными");
            }
            return new int[] {n1,m1,n2,m2};
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Аргументы должны быть числами");
        }
    }

    private static void commonPath(int n1, int m1, int n2, int m2) {
        String path1 = findPath(n1, m1);
        String path2 = findPath(n2, m2);
        System.out.print("Путь: "+path1+path2);
    }

    private static String findPath(int n, int m) {
        int cur = 1;
        StringBuilder path = new StringBuilder();
        m=m-1;
        do {
            path.append(cur);
            cur = (cur - 1 + m)%n + 1;
        } while (cur != 1);
        return path.toString();
    }
}


