// 1. ИНСТРУМЕНТ: import — подключает готовые библиотеки Java в наш файл.

import java.util.ArrayList; // Динамический список (массив, который сам расширяется).
import java.util.List;      // Общий интерфейс списка (нужен для полиморфизма коллекций).
import java.util.Locale;    // Настройка регионального формата (чтобы дробные числа писались через точку 175.00).

// ============================================================
// ЧАСТЬ A: АБСТРАКТНЫЙ БАЗОВЫЙ КЛАСС
// ============================================================

// 2. ИНСТРУМЕНТ: abstract class — создаёт класс-шаблон (анкету).
// Функция: запрещает создавать объект напрямую через new Courier() и служит основой для наследников.
abstract class Courier {

    // 3. ИНСТРУМЕНТ: private — модификатор доступа (Инкапсуляция).
    // Функция: прячет поле courierId внутри этого класса. Никто снаружи не может изменить его напрямую.
    private String courierId;

    // 4. ИНСТРУМЕНТ: Конструктор (public Courier(...)) — специальный блок инициализации.
    // Функция: срабатывает при рождении наследника (через super) и записывает стартовый ID в память объекта.
    public Courier(String courierId) {
        // 5. ИНСТРУМЕНТ: this — ссылка на текущий конкретный объект.
        // Функция: отличает внутреннее поле объекта (this.courierId) от входящего параметра (courierId).
        this.courierId = courierId;
    }

    // 6. ИНСТРУМЕНТ: Геттер (getCourierId) — публичный метод чтения.
    // Функция: безопасно отдаёт значение закрытого поля courierId наружу (только для чтения).
    public String getCourierId() {
        return this.courierId;
    }

    // 7. ИНСТРУМЕНТ: abstract метод — метод без тела (без { ... }, сразу с точкой с запятой ';').
    // Функция: жёсткий контракт. Заставляет каждый дочерний класс написать свою формулу расчёта цены.
    public abstract double calculateFee(double distanceKm);

    // 8. ИНСТРУМЕНТ: getClass().getSimpleName() — рефлексия (самоанализ объекта).
    // Функция: во время работы программы узнаёт точное имя класса объекта (например, "BikeCourier").
    public String describe() {
        return "Courier type: " + this.getClass().getSimpleName() + " (ID: " + this.courierId + ")";
    }
}

// ============================================================
// ЧАСТЬ B: НАСЛЕДОВАНИЕ И ПЕРЕОПРЕДЕЛЕНИЕ МЕТОДОВ
// ============================================================

// 9. ИНСТРУМЕНТ: extends — ключевое слово наследования.
// Функция: связывает BikeCourier с Courier, передавая ему все методы и поля родителя.
class BikeCourier extends Courier {

    // 10. ИНСТРУМЕНТ: public static final — объявление константы.
    // Функция: static делает переменную общей для всех велосипедов, final запрещает её изменять.
    public static final double MAX_DISTANCE = 10.0;

    public BikeCourier(String courierId) {
        // 11. ИНСТРУМЕНТ: super(...) — вызов конструктора родительского класса.
        // Функция: передаёт courierId наверх в класс Courier, чтобы там сработала запись this.courierId = courierId.
        super(courierId);
    }

    // 12. ИНСТРУМЕНТ: @Override — аннотация переопределения.
    // Функция: сообщает компилятору, что мы заменяем метод родителя, и защищает от опечаток в названии метода.
    @Override
    public double calculateFee(double distanceKm) {
        // 13. ИНСТРУМЕНТ: throw new IllegalArgumentException(...) — генерация исключения.
        // Функция: экстренно прерывает расчёт и выбрасывает сообщение об ошибке, если дистанция больше 10 км.
        if (distanceKm > MAX_DISTANCE) {
            throw new IllegalArgumentException("Bike courier: distance too long");
        }
        return 100 + 15 * distanceKm;
    }
}

class CarCourier extends Courier {
    private boolean hasRefrigerator;

    public CarCourier(String courierId, boolean hasRefrigerator) {
        super(courierId);
        this.hasRefrigerator = hasRefrigerator;
    }

    @Override
    public double calculateFee(double distanceKm) {
        double fee = 200 + 25 * distanceKm;
        if (this.hasRefrigerator) {
            fee += 150; // Сокращённая запись для fee = fee + 150.
        }
        return fee;
    }
}

// 3-й уровень иерархии: Электрокар наследуется от Машины, а Машина — от Курьера.
class ElectricCarCourier extends CarCourier {
    private double batteryKwh;

    public ElectricCarCourier(String courierId, boolean hasRefrigerator, double batteryKwh) {
        super(courierId, hasRefrigerator); // Передаёт два параметра в конструктор CarCourier.
        this.batteryKwh = batteryKwh;
    }

    @Override
    public double calculateFee(double distanceKm) {
        // 14. ИНСТРУМЕНТ: super.имяМетода(...) — вызов родительской версии метода.
        // Функция: берёт готовую цену из CarCourier (не дублируя формулу) и умножает её на 0.9 для скидки 10%.
        double baseFee = super.calculateFee(distanceKm);
        return baseFee * 0.9;
    }

    @Override
    public String describe() {
        return "Eco Electric Courier " + getCourierId() + " (" + this.batteryKwh + " kWh)";
    }
}

class DroneCourier extends Courier {
    private double rangeKm;

    public DroneCourier(String courierId, double rangeKm) {
        super(courierId);
        this.rangeKm = rangeKm;
    }

    @Override
    public double calculateFee(double distanceKm) {
        if (distanceKm > this.rangeKm) {
            throw new IllegalArgumentException("Drone courier: out of range");
        }
        return 300 + 40 * distanceKm;
    }
}

// ============================================================
// ЧАСТЬ C: ПОЛИМОРФИЗМ И ОБРАБОТКА ОШИБОК
// ============================================================

// 15. ИНСТРУМЕНТ: public class Main и public static void main — точка входа.
// Функция: место, с которого виртуальная машина Java начинает запуск всей программы.
public class Main {
    public static void main(String[] args) {

        // 16. ИНСТРУМЕНТ: new — оператор создания объекта в памяти.
        // Функция: выделяет память и запускает конструктор соответствующего класса.
        BikeCourier bike = new BikeCourier("B-1");
        CarCourier car = new CarCourier("C-1", true);
        ElectricCarCourier ecar = new ElectricCarCourier("E-1", false, 60);
        DroneCourier drone = new DroneCourier("D-1", 8);

        // 17. ИНСТРУМЕНТ: List<Courier> — полиморфная коллекция.
        // Функция: объединяет разные типы курьеров в один общий список под единым родительским типом Courier.
        List<Courier> fleet = new ArrayList<>();
        fleet.add(bike);
        fleet.add(car);
        fleet.add(ecar);
        fleet.add(drone);

        double[] orders = {5, 12, 3};

        System.out.println("=== Part C: Polymorphic Delivery Fee Calculation ===");

        // 18. ИНСТРУМЕНТ: Цикл for-each (for (Тип элемент : коллекция)).
        // Функция: по очереди достаёт каждого курьера из списка fleet и каждую дистанцию из массива orders.
        for (Courier courier : fleet) {
            for (double km : orders) {

                // 19. ИНСТРУМЕНТ: Блок try / catch — перехватчик ошибок.
                // Функция: ловит исключение IllegalArgumentException (от велосипеда или дрона),
                // печатает текст отказа и НЕ даёт всей программе аварийно упасть.
                try {
                    // 20. ИНСТРУМЕНТ: Динамическая диспетчеризация (Полиморфизм).
                    // Функция: одна команда calculateFee(km) сама выбирает нужную формулу в зависимости от объекта.
                    double fee = courier.calculateFee(km);

                    // 21. ИНСТРУМЕНТ: System.out.printf — форматированный вывод.
                    // Функция: красиво подставляет текст (%s), целое число (%.0f) и число с 2 знаками после точки (%.2f).
                    System.out.printf(Locale.US, "%s %.0f km -> %.2f%n", courier.getCourierId(), km, fee);
                } catch (IllegalArgumentException e) {
                    System.out.println("rejected: " + e.getMessage());
                }
            }
        }

        System.out.println("\n=== Bonus: Courier Descriptions ===");
        for (Courier courier : fleet) {
            System.out.println(courier.describe());
        }
    }
}

