import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        System.out.println("\nЗадание 1");
        int year = 2021;
        checkLeapYear(year);//вызываем метод проверки года, передаём число по значению 2021

        System.out.println("\nЗадание 2");
        int osType = 0; // 0 — iOS, 1 — Android
        int clientDeviceYear = 2015;

        //оборачиваем вызов в try-catch для безопасной обработки unchecked исключения
        try {
            suggestApplicationVersion(osType, clientDeviceYear);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка в задаче 2: " + e.getMessage());
        }

        System.out.println("\nЗадание 3");
        int deliveryDistance = 95;

        //вызываем метод расчета и сохраняем возвращенный результат в переменную days
        int days = calculateDeliveryDays(deliveryDistance);

        //проверяем, вернул ли метод ошибку (-1)
        if (days == -1) {
            System.out.println("Свыше 100 км доставки нет.");
        } else {
            System.out.println("Потребуется дней: " + days);
        }
    }

    /**
     * Задание 1- високосность
     */
    public static void checkLeapYear(int yearNumber) {
        //високосный, если делится на 400 !или! (делится на 4 И НЕ делится на 100)
        if (yearNumber % 400 == 0 || (yearNumber % 4 == 0 && yearNumber % 100 != 0)) {
            System.out.println(yearNumber + " год — високосный год");
        } else {
            System.out.println(yearNumber + " год — невисокосный год");
        }
    }

    /**
     * Задание 2 - мобильное приложение (с исключением и валидацией данных)
     */
    public static void suggestApplicationVersion(int os, int deviceYear) {
        //получаем текущий год с компьютера
        int currentYear = LocalDate.now().getYear();
        //LocalDate.now()-встроенный класс в Java (из пакета java.time), созданный для работы с датами, now()-метод

        if (os != 0 && os != 1) {
            throw new IllegalArgumentException("Некорректный тип ОС (допустимы только 0 или 1)");
        }
        if (deviceYear < 1970 || deviceYear > currentYear + 1) {
            throw new IllegalArgumentException("Некорректный год выпуска устройства");
        }

        if (os == 0 && deviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (os == 0 && deviceYear >= currentYear) {
            System.out.println("Установите обычную версию приложения для iOS по ссылке");
        } else if (os == 1 && deviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (os == 1 && deviceYear >= currentYear) {
            System.out.println("Установите обычную версию приложения для Android по ссылке");
        } else {
            System.out.println("Неизвестная операционная система");
        }
    }

    /**
     * Задание 3: расчет дней доставки банковской карты
     */
    public static int calculateDeliveryDays(int distance) {
        if (distance > 100) {
            return -1; //сигнал об ошибке доставки, убираем невозможный вариант
        }

        int days = 1; //базовая доставка занимает мин 1 день

        if (distance > 20) {
            days++; //дальше 20 км + 1 день
        }
        if (distance > 60) {
            days++; //дальше 60 км ещё +1 день
        }
        return days; //возвращаем итого дней
    }
}