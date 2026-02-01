public class Main {
    public static void main(String[] args) {
        int ticketPrice = 20556; // Стоимость билета
        int numberOfBonuses = 20; // количесво рублей для 1 бонусной мили
        int bonusMiles = ticketPrice / numberOfBonuses; // расчет количесва бонусных миль
        System.out.println("Начислено " + bonusMiles + " бонусных миль");
    }
}

