import java.util.ArrayList;
import java.util.List;

// ============================================================
// PART A: Главный шаблон (Абстрактный базовый класс)
// ============================================================
abstract class PaymentProcessor {
    // Инкапсуляция: приватный ID магазина, скрытый от внешнего мира
    private String merchantId;

    // Конструктор: вызывается наследниками через super(merchantId)
    public PaymentProcessor(String merchantId) {
        this.merchantId = merchantId;
    }

    // Абстрактный метод: строгий контракт — каждый наследник ОБЯЗАН его реализовать
    public abstract boolean processPayment(double amount);

    // Геттер: безопасный способ узнать ID магазина
    public String getMerchantId() {
        return this.merchantId;
    }
}

// ============================================================
// PART B: Конкретные наследники с переопределением методов
// ============================================================

// 1. Оплата банковской картой
class CreditCardPayment extends PaymentProcessor {
    private String cardNumber;
    private String cvv;

    public CreditCardPayment(String merchantId, String cardNumber, String cvv) {
        super(merchantId); // Передаём ID родителю
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean processPayment(double amount) {
        // Проверка: длина номера карты ровно 16 символов
        boolean isValid = this.cardNumber.length() == 16;
        System.out.println("CreditCard [" + getMerchantId() + "] на сумму $" + amount + " -> Валидно: " + isValid);
        return isValid;
    }
}

// 2. Оплата через PayPal
class PayPalPayment extends PaymentProcessor {
    private String emailAddress;

    public PayPalPayment(String merchantId, String emailAddress) {
        super(merchantId);
        this.emailAddress = emailAddress;
    }

    @Override
    public boolean processPayment(double amount) {
        // Проверка: в почте есть и '@', и '.'
        boolean isValid = this.emailAddress.contains("@") && this.emailAddress.contains(".");
        System.out.println("PayPal [" + getMerchantId() + "] на сумму $" + amount + " -> Валидно: " + isValid);
        return isValid;
    }
}

// 3. Оплата криптовалютой
class CryptoPayment extends PaymentProcessor {
    private String walletAddress;

    public CryptoPayment(String merchantId, String walletAddress) {
        super(merchantId);
        this.walletAddress = walletAddress;
    }

    @Override
    public boolean processPayment(double amount) {
        // Проверка: адрес кошелька начинается с "0x" (стандарт Ethereum)
        boolean isValid = this.walletAddress.startsWith("0x");
        System.out.println("Crypto [" + getMerchantId() + "] на сумму $" + amount + " -> Валидно: " + isValid);
        return isValid;
    }
}

// ============================================================
// PART C: Полиморфный запуск (Точка входа в программу)
// ============================================================
public class Main {
    public static void main(String[] args) {
        // 1. Создаём единую очередь из разных типов платежей
        List<PaymentProcessor> paymentQueue = new ArrayList<>();
        paymentQueue.add(new CreditCardPayment("MERCH_01", "1234567812345678", "123"));
        paymentQueue.add(new PayPalPayment("MERCH_02", "student@alatoo.edu.kg"));
        paymentQueue.add(new CryptoPayment("MERCH_03", "0x71C7656EC7ab88b098defB751B7401B5f6d8976F"));
        paymentQueue.add(new CreditCardPayment("MERCH_04", "12345", "999")); // Неверная карта для теста

        // 2 и 3. Единый полиморфный цикл без единого if/else!
        System.out.println("=== Обработка очереди платежей ===");
        for (PaymentProcessor payment : paymentQueue) {
            payment.processPayment(250.00);
        }

        // 4. Проверка безопасности абстракции:
        // Если раскомментировать строку ниже, Java выдаст ошибку компиляции,
        // так как нельзя создать объект абстрактного класса напрямую:
        // PaymentProcessor p = new PaymentProcessor("M123");
    }
}
