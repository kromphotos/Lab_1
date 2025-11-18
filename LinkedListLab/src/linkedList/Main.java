package linkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedListContainer list = new LinkedListContainer();
        int number;
        int element;
        int zadanelement;

        System.out.println("0 - функция addElement() - добавление нового элемента");
        System.out.println("1 - функция isEmpty() - проверка на пустоту");
        System.out.println("2 - функция initList() - инициализация списка");
        System.out.println("3 - функция addToHead() - добавление элемента в начало");
        System.out.println("4 - функция addToEnd() - добавление элемента в конец");
        System.out.println("5 - функция addAfterNode() - добавление элемента после заданного");
        System.out.println("6 - функция deleteFromHead() - удаления элемента из начала");
        System.out.println("7 - функция deleteAfterNode() - удаление элемента после заданного");
        System.out.println("8 - функция deleteLast() - удаление последнего элемента");
        System.out.println("9 - функция deleteAllElements() - удаление всех вхождений заданного элемента");
        System.out.println("10 - функция Clear() - удаление всех элементов");
        System.out.println("11 - функция Find() - поиск заданного элемента");
        System.out.println("12 - функция printElements() - вывод элементов на экран");
        System.out.println("13 - функция remove_povt() - удаление повторяющихся элементов");
        System.out.println("14 - выход");

        while (true) {
            System.out.println("\nВведите номер функции: ");
            number = scanner.nextInt();
            
            if (number == 14) {
                System.out.println("Выход из программы!");
                break;
            }
            
            switch (number) {
                case 0:
                    System.out.println("Введите элемент который хотите добавить");
                    element = scanner.nextInt();
                    list.addElement(element);
                    break;
                case 1:
                    System.out.println("Список пустой: " + list.isEmpty());
                    break;
                case 2:
                    list.initList();
                    System.out.println("Список инициализирован!");
                    break;
                case 3:
                    System.out.println("Введите элемент который хотите добавить в начало");
                    element = scanner.nextInt();
                    list.addToHead(element);
                    break;
                case 4:
                    System.out.println("Введите элемент который хотите добавить в конец");
                    element = scanner.nextInt();
                    list.addToEnd(element);
                    break;
                case 5:
                    System.out.println("Введите заданный элемент");
                    zadanelement = scanner.nextInt();
                    System.out.println("Введите элемент который нужно добавить после заданного");
                    element = scanner.nextInt();
                    list.addAfterNode(zadanelement, element);
                    break;
                case 6:
                    list.deleteFromHead();
                    System.out.println("Первый элемент удален!");
                    break;
                case 7:
                    System.out.println("Введите заданный элемент");
                    zadanelement = scanner.nextInt();
                    list.deleteAfterNode(zadanelement);
                    break;
                case 8:
                    list.deleteLast();
                    System.out.println("Последний элемент удален!");
                    break;
                case 9:
                    System.out.println("Введите заданный элемент");
                    zadanelement = scanner.nextInt();
                    list.deleteAllElements(zadanelement);
                    break;
                case 10:
                    list.clear();
                    System.out.println("Список очищен!");
                    break;
                case 11:
                    System.out.println("Введите заданный элемент");
                    zadanelement = scanner.nextInt();
                    System.out.println("Элемент найден: " + list.find(zadanelement));
                    break;
                case 12:
                    System.out.print("Элементы списка: ");
                    list.printElements();
                    break;
                case 13:
                    list.remove_povt();
                    System.out.println("Повторяющиеся элементы удалены!");
                    break;
                default:
                    System.out.println("Неверный номер функции!");
            }
        }
        
        scanner.close();
    }
}