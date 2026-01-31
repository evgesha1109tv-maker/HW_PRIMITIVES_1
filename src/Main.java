public class Main {
    public static void main(String[] args) {
        int ticket_price = 20556; // Стоимость билета
        int number_of_bonuses = 20; // количесво рублей для 1 бонусной мили
        int bonus_miles = ticket_price / number_of_bonuses; // расчет количесва бонусных миль
        System.out.println("Начислено " + bonus_miles + " бонусных миль");
    }
}

