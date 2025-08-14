import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;


public class PointsOnEllipse {
    private static double centerX;
    private static double centerY;
    private static double radiusX;
    private static double radiusY;

    private static final double LOWER_BOUND = 1e-38;
    private static final double UPPER_BOUND = 1e38;

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Укажите 2 аргумента: пути к файлу с эллипсом и к файлу с точками");
            System.exit(1);
        }

        scanEllipseFile(args[0]);
        processPointsFile(args[1]);
    }

    private static double readCoordinate(Scanner scanner, String context) {
        if(!scanner.hasNextDouble()) {
            throw new IllegalArgumentException("Файл должен содержать координаты для обеих осей");
        }
        double coordinate = scanner.nextDouble();
        if (coordinate != 0.0 && (Math.abs(coordinate) < LOWER_BOUND || Math.abs(coordinate) > UPPER_BOUND)) {
            throw new IllegalArgumentException(("Ошибка: точка " +coordinate + " " + context
                    + " вне диапазона от 10^(-38) до 10^38 "));
        }
        return coordinate;
    }

    private static void scanEllipseFile(String fileName) {
        try (Scanner ellipseScanner = new Scanner(new File(fileName)).useLocale(Locale.US)) {
            centerX = readCoordinate(ellipseScanner, "X центра");
            centerY = readCoordinate(ellipseScanner, "Y центра");
            radiusX = readCoordinate(ellipseScanner, "радиуса X");
            radiusY = readCoordinate(ellipseScanner, "радиуса Y");
        } catch (FileNotFoundException e) {
            System.err.println("Файл с координатами эллипса не найден: " + fileName);
            System.exit(1);
        }
    }

    private static int calculatePointPosition(double x, double y) {
        int position;
        double pointPosition = (Math.pow(x - centerX,2))/(Math.pow(radiusX,2))
                + (Math.pow(y - centerY,2))/(Math.pow(radiusY,2));

        if (Math.abs(pointPosition - 1.0) < 1e-10) {
            position = 0;
        } else if (pointPosition < 1.0) {
            position = 1;
        } else {
            position = 2;
        }
        return position;
    }

    private static void processPointsFile(String fileName) {
        try (Scanner pointsScanner = new Scanner(new File(fileName)).useLocale(Locale.US)) {
            int countPoints = 0;
            while (pointsScanner.hasNextDouble()) {
                    double x = readCoordinate(pointsScanner, "X точки");
                    double y = readCoordinate(pointsScanner, "Y точки");

                    int position = calculatePointPosition(x, y);
                    countPoints++;
                    System.out.println(position);
                    if(countPoints>100) {
                        System.err.println("Количество точек должно быть от 1 до 100");
                        System.exit(1);
                    }
            }
            if(countPoints<1) {
                System.err.println("Количество точек должно быть больше 0");
                System.exit(1);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Файл с точками не найден: " + fileName);
            System.exit(1);
        }
    }
}
