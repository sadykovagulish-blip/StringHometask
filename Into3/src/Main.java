import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// abstract class — запрещает создавать объект напрямую (new Courier() выдаст ошибку).
// Слово public не пишем, так как в одном файле Main.java public может быть только главный класс Main.
abstract class Courier {
    // private — принцип инкапсуляции: поле скрыто, напрямую из другого класса его не прочитать и не изменить.
    private String courierId;

    // Конструктор: имя строго совпадает с именем класса, типа возврата (void/String) НЕТ.
    // Срабатывает в момент создания любого наследника через вызов super(courierId).
    public Courier(String courierId) {
        // this.courierId — поле текущего объекта, courierId справа — параметр, пришедший в скобках.
        this.courierId = courierId;
    }

    // Геттер (Getter): публичное «окошко», через которое внешний код может безопасно узнать ID курьера.
    public String getCourierId() {
        return this.courierId;
    }

    // abstract метод: не имеет тела { ... } и заканчивается точкой с запятой ';'.
    // Это обязательное правило: каждый дочерний класс ДОЛЖЕН написать свою формулу расчёта.
    public abstract double calculateFee(double distanceKm);

    // Bonus-метод: возвращает имя реального класса объекта (например, "BikeCourier") и его ID.
    public String describe() {
        return "Courier type: " + this.getClass().getSimpleName() + " (ID: " + this.courierId + ")";
    }
}



// 1. ВЕЛОКУРЬЕР (1-й наследник)
class BikeCourier extends Courier {
    // public static final — так в Java объявляется константа класса (максимум 10 км).
    public static final double MAX_DISTANCE = 10.0;

    public BikeCourier(String courierId) {
        super(courierId); // Вызов конструктора родителя Courier, чтобы сохранить ID.
    }

    // @Override — аннотация-страховка: подтверждает, что мы переписываем метод родителя.
    @Override
    public double calculateFee(double distanceKm) {
        // Если дистанция больше 10 км — генерируем (выбрасываем) исключение с текстом из задания.
        if (distanceKm > MAX_DISTANCE) {
            throw new IllegalArgumentException("Bike courier: distance too long");
        }
        return 100 + 15 * distanceKm; // Базовая ставка 100 + 15 за каждый км.
    }
}

// 2. АВТОКУРЬЕР (2-й наследник)
class CarCourier extends Courier {
    // Собственное приватное поле машины (есть ли холодильник).
    private boolean hasRefrigerator;

    public CarCourier(String courierId, boolean hasRefrigerator) {
        super(courierId); // Сначала инициализируем родительскую часть (ID).
        this.hasRefrigerator = hasRefrigerator; // Затем сохраняем своё поле.
    }

    @Override
    public double calculateFee(double distanceKm) {
        double fee = 200 + 25 * distanceKm;
        // Если холодильник есть (true), прибавляем 150 к итоговой сумме.
        if (this.hasRefrigerator) {
            fee += 150;
        }
        return fee;
    }
}

// 3. ЭЛЕКТРОКАР (3-й уровень иерархии — наследуется от CarCourier!)
class ElectricCarCourier extends CarCourier {
    private double batteryKwh;

    public ElectricCarCourier(String courierId, boolean hasRefrigerator, double batteryKwh) {
        // Вызываем конструктор родителя CarCourier, передавая ему сразу два параметра.
        super(courierId, hasRefrigerator);
        this.batteryKwh = batteryKwh;
    }

    @Override
    public double calculateFee(double distanceKm) {
        // super.calculateFee(...) вызывает метод расчёта обычной машины CarCourier,
        // чтобы не дублировать формулу (200 + 25 * км + холодильник), и применяет эко-скидку 10% (* 0.9).
        double baseFee = super.calculateFee(distanceKm);
        return baseFee * 0.9;
    }

    // Bonus: переопределяем describe() только в этом классе, как требует задание.
    @Override
    public String describe() {
        return "Eco Electric Courier " + getCourierId() + " (" + this.batteryKwh + " kWh)";
    }
}

// 4. ДРОН-КУРЬЕР (4-й наследник)
class DroneCourier extends Courier {
    private double rangeKm; // Максимальная дальность полёта дрона.

    public DroneCourier(String courierId, double rangeKm) {
        super(courierId);
        this.rangeKm = rangeKm;
    }

    @Override
    public double calculateFee(double distanceKm) {
        // Если заказ дальше максимальной дальности полёта дрона — выбрасываем ошибку.
        if (distanceKm > this.rangeKm) {
            throw new IllegalArgumentException("Drone courier: out of range");
        }
        return 300 + 40 * distanceKm;
    }
}




public class Main {
    public static void main(String[] args) {
        // Создаём 4 объекта разных классов (значения подобраны так, чтобы совпасть с контрольным выводом).
        BikeCourier bike = new BikeCourier("B-1");
        CarCourier car = new CarCourier("C-1", true);
        ElectricCarCourier ecar = new ElectricCarCourier("E-1", false, 60);
        DroneCourier drone = new DroneCourier("D-1", 8);

        // List<Courier> — полиморфный список: хранит любые объекты, являющиеся наследниками Courier.
        List<Courier> fleet = new ArrayList<>();
        fleet.add(bike);
        fleet.add(car);
        fleet.add(ecar);
        fleet.add(drone);

        // Массив дистанций заказов из задания.
        double[] orders = {5, 12, 3};

        System.out.println("=== Part C: Polymorphic Delivery Fee Calculation ===");
        // Внешний цикл по курьерам, внутренний — по заказам (циклы for-each).
        for (Courier courier : fleet) {
            for (double km : orders) {
                // try-catch перехватывает ошибку дистанции, чтобы цикл продолжился для следующих заказов.
                try {
                    // ПОЛИМОРФИЗМ: одна и та же команда вызывает разный код в зависимости от типа курьера.
                    double fee = courier.calculateFee(km);
                    // Locale.US гарантирует точку в дробных числах (175.00 вместо 175,00).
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

        // ============================================================
        // Part D: Проверки абстракции и инкапсуляции (в Java блокируются компилятором)
        // ============================================================

        // 1. Попытка создать объект абстрактного класса:
        // Courier c = new Courier("X-1");
        // Ошибка компиляции: Courier is abstract; cannot be instantiated

        // 2. Попытка создать пустой подкласс без реализации обязательного метода calculateFee():
        // class BrokenCourier extends Courier { public BrokenCourier(String id) { super(id); } }
        // Ошибка компиляции: BrokenCourier is not abstract and does not override abstract method calculateFee(double) in Courier

        // 3. Попытка обратиться к приватному полю снаружи класса:
        // System.out.println(bike.courierId);
        // Ошибка компиляции: courierId has private access in Courier
    }
}















