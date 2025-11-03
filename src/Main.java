public class Main {
    public static void main(String[] args) {
        // Начальная сумма на счету клиента
        int initialBalance = 100;

        // Сумма пополнения
        int replenishment = 1100;

        // Порог для получения бонуса
        int bonusThreshold = 1000;

        // Сумма за которую дают 1 бонусный рубль
        int rublesPerBonus = 100;

        // Переменная для хранения бонусных рублей
        int bonus = 0;

        // Проверяем, превысила ли сумма пополнения порог
        if (replenishment > bonusThreshold) {
            // Рассчитываем бонус: за каждые полные 100 рублей сверх порога
            bonus = replenishment / rublesPerBonus;
        }

        // Итоговая сумма на счету
        int finalBalance = initialBalance + replenishment + bonus;

        // Выводим результаты
        System.out.println("Начальный счёт: " + initialBalance + " рублей");
        System.out.println("Сумма пополнения: " + replenishment + " рублей");
        System.out.println("Бонусные рубли: " + bonus + " рублей");
        System.out.println("Итоговый счёт: " + finalBalance + " рублей");
    }
}