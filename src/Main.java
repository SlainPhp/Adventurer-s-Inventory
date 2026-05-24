import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> inventory = new LinkedHashMap<>();
        Scanner scanner = new Scanner(System.in);


        System.out.println("Добро пожаловать в Инвентарь приключенца!");
        System.out.println("Выберите действие :");
        System.out.println("0 - Меню");
        System.out.println("1 - Добавить новый предмет");
        System.out.println("2 - Изменить количество предметов");
        System.out.println("3 - Удалить предмет");
        System.out.println("4 - Найти предмет по названию");
        System.out.println("5 - Показать весь инвентарь");
        System.out.println("6 - Выход");

        while (true) {
            int input = scanner.nextInt();
            scanner.nextLine();

            if(input == 0) {
                System.out.println("Добро пожаловать в Инвентарь приключенца!");
                System.out.println("Выберите действие :");
                System.out.println("0 - Меню");
                System.out.println("1 - Добавить новый предмет");
                System.out.println("2 - Изменить количество предметов");
                System.out.println("3 - Удалить предмет");
                System.out.println("4 - Найти предмет по названию");
                System.out.println("5 - Показать весь инвентарь");
                System.out.println("6 - Выход");
            }
            if(input == 1) {
                System.out.println("Введите название предмета :");
                String itemName = scanner.nextLine();

                if(itemName == null ) {
                    System.out.println("Введите корректное название");
                }
                System.out.println("Введите количество :");
                int quantity = scanner.nextInt();
                if(inventory.containsKey(itemName)) {
                    int currentquantity = inventory.get(itemName);
                    int newQuantity = currentquantity + quantity;
                    inventory.put(itemName, newQuantity);
                    System.out.println("У вас уже есть этот предмет, значение было увеличино до " + newQuantity);
                if(quantity <= 0) {
                    System.out.println("Введите корректное количество");
                    }
                }else {
                    inventory.put(itemName, quantity);
                    System.out.println("Вы добавили предмет " + itemName + " с количеством " + quantity);
                }
            }
            if(input == 2) {
                System.out.println("Введите название предмета у которого хотите изменить количество");
                String itemName = scanner.nextLine();
                if(inventory.containsKey(itemName)) {
                    System.out.println("Введите новое количество");
                    int quantity = scanner.nextInt();
                    if(quantity == 0) {
                        inventory.remove(itemName);
                        System.out.println("У вас закончился предмет " + itemName);
                    }else {
                        inventory.put(itemName, quantity);
                        System.out.println("Вы изменили количество предмета " + itemName + " на " + quantity);
                    }
                }else {
                    System.out.println("Такого предмета у вас нет в инвентаре");
                }
            }
            if (input == 3) {
                System.out.println("Введите название предмета, который хотите удалить");
                String itemName = scanner.nextLine();
                if(!inventory.containsKey(itemName)) {
                    System.out.println("У вас нет такого предмета");
                }if(itemName == null) {
                    System.out.println("Введите корректное название");
                }
                if(inventory.containsKey(itemName) && itemName != null){
                    inventory.remove(itemName);
                    System.out.println("Предмет " + itemName + " успешно удален");
                }
            }
            if(input == 4) {
                System.out.println("Введите название предмета, который хотите найти");
                String itemName = scanner.nextLine();
                if (inventory.containsKey(itemName)) {
                    int quantity = inventory.get(itemName);
                    System.out.println("Найден предмет " + itemName + " с количеством " + quantity);
                }else {
                    System.out.println("У вас нет предмета " + itemName + " в инвентаре");
                }
            }
            if(input == 5) {
                if (inventory.isEmpty()) {
                    System.out.println("У вас нет предметов в инвентаре");
                } else {
                    System.out.println("Текущий инвентарь :");
                    for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
                        System.out.println(entry);
                    }
                }
            }
            if(input == 6) {
                System.out.println("Завершение программы");
                scanner.close();
                break;
            }
        }
    }
}