package linkedList;

/**
 * Класс контейнера на основе односвязного списка.
 * Реализует основные операции для работы со списком: добавление, удаление, поиск элементов.
 * Использование встроенных коллекций Java запрещено - реализация собственная.
 * 
 * @author Анпилогова Кристина
 */
public class LinkedListContainer {
    /**
     * Внутренний класс, представляющий узел списка.
     * Содержит данные и ссылку на следующий узел.
     */
    private static class Node {
        /** Данные, хранящиеся в узле */
        public int data;
        /** Ссылка на следующий узел в списке */
        public Node next;
        
        /**
         * Конструктор узла с заданными данными.
         * 
         * @param data данные для хранения в узле
         */
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    
    /** Голова списка - первый узел */
    private Node head;
    
    /**
     * Конструктор по умолчанию.
     * Создает пустой список.
     */
    public LinkedListContainer() {
        this.head = null;
    }
    
    /**
     * Добавляет новый элемент в конец списка.
     * Если список пустой, инициализирует его с переданным элементом.
     * 
     * @param element элемент для добавления в список
     */
    public void addElement(int element) {
        if (isEmpty()) {
            initList(element);
            return;
        }
        Node ptr = head;
        while (ptr.next != null) {
            ptr = ptr.next;
        }
        Node p = new Node(element);
        ptr.next = p;
    }
    
    /**
     * Проверяет, пуст ли список.
     * 
     * @return true если список не содержит элементов, false в противном случае
     */
    public boolean isEmpty() {
        return head == null;
    }
    
    /**
     * Инициализирует список с элементом по умолчанию (0).
     * Если список уже содержал элементы, они будут удалены.
     */
    public void initList() {
        head = new Node(0);
    }
    
    /**
     * Инициализирует список с заданным элементом.
     * Если список уже содержал элементы, они будут удалены.
     * 
     * @param elem элемент для инициализации списка
     */
    public void initList(int elem) {
        head = new Node(elem);
    }
    
    /**
     * Добавляет элемент в начало списка.
     * 
     * @param elem элемент для добавления в начало списка
     * @throws IllegalStateException если список пустой
     */
    public void addToHead(int elem) {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        Node p = new Node(elem);
        p.next = head;
        head = p;
    }
    
    /**
     * Добавляет элемент в конец списка.
     * 
     * @param elem элемент для добавления в конец списка
     * @throws IllegalStateException если список пустой
     */
    public void addToEnd(int elem) {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        Node p = new Node(elem);
        Node ptr = head;
        while (ptr.next != null) {
            ptr = ptr.next;
        }
        ptr.next = p;
    }
    
    /**
     * Добавляет новый элемент после первого найденного элемента с заданным значением.
     * 
     * @param elem заданный элемент, после которого нужно добавить новый
     * @param new_elem новый элемент для добавления
     * @throws IllegalStateException если список пустой
     */
    public void addAfterNode(int elem, int new_elem) {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        Node ptr = head;
        while (ptr != null && ptr.data != elem) {
            ptr = ptr.next;
        }
        if (ptr == null) {
            System.out.println("Элемент не найден!");
            return;
        }
        Node p = new Node(new_elem);
        p.next = ptr.next;
        ptr.next = p;
    }
    
    /**
     * Удаляет первый элемент списка.
     * 
     * @throws IllegalStateException если список пустой
     */
    public void deleteFromHead() {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        head = head.next;
    }
    
    /**
     * Удаляет элемент, следующий за первым найденным элементом с заданным значением.
     * 
     * @param elem элемент, после которого нужно удалить следующий
     * @throws IllegalStateException если список пустой или элемент не найден
     */
    public void deleteAfterNode(int elem) {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        Node ptr = head;
        while (ptr != null && ptr.data != elem) {
            ptr = ptr.next;
        }
        if (ptr == null || ptr.next == null) {
            System.out.println("Элемент не найден или нет следующего элемента!");
            return;
        }
        ptr.next = ptr.next.next;
    }
   
    /**
     * Удаляет последний элемент списка.
     * 
     * @throws IllegalStateException если список пустой
     */
    public void deleteLast() {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node p1 = head;
        Node p2 = head.next;
        while (p2.next != null) {
            p1 = p2;
            p2 = p2.next;
        }
        p1.next = null;
    }
    
    /**
     * Удаляет все вхождения заданного элемента из списка.
     * 
     * @param removeElem элемент, все вхождения которого нужно удалить
     * @throws IllegalStateException если список пустой
     */
    public void deleteAllElements(int removeElem) {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        
        while (head != null && head.data == removeElem) {
            deleteFromHead();
        }
        
        if (isEmpty()) {
            return;
        }
        
        Node ptr = head;
        while (ptr != null && ptr.next != null) {
            if (ptr.next.data == removeElem) {
                ptr.next = ptr.next.next;
            } else {
                ptr = ptr.next;
            }
        }
    }
    
    /**
     * Очищает список, удаляя все элементы.
     * После вызова этого метода список становится пустым.
     */
    public void clear() {
        head = null;
    }
    
    /**
     * Ищет элемент в списке.
     * 
     * @param elem элемент для поиска
     * @return true если элемент найден, false в противном случае
     */
    public boolean find(int elem) {
        if (!isEmpty()) {
            Node cur = head;
            while (cur != null && cur.data != elem) {
                cur = cur.next;
            }
            return cur != null;
        }
        return false;
    }
    
    /**
     * Выводит все элементы списка в консоль.
     * Элементы выводятся в порядке их следования в списке.
     */
    public void printElements() {
        if (isEmpty()) {
            System.out.println("Список пустой!");
            return;
        }
        Node ptr = head;
        while (ptr != null) {
            System.out.print(ptr.data + " ");
            ptr = ptr.next;
        }
        System.out.println();
    }
    
    /**
     * Удаляет все повторяющиеся элементы из списка.
     * Для каждого элемента удаляет все его последующие вхождения.
     * Сохраняется только первое вхождение каждого уникального элемента.
     */
    public void remove_povt() {
        if (!isEmpty()) {
            Node p = head;
            while (p != null) {
                Node p_2 = p;
                while (p_2.next != null) {
                    if (p_2.next.data == p.data) {
                        p_2.next = p_2.next.next;
                    } else {
                        p_2 = p_2.next;
                    }
                }
                p = p.next;
            }
        }
    }
}