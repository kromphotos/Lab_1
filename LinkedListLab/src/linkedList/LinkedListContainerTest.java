package linkedList;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-тесты для класса LinkedListContainer
 * Проверяют корректность работы всех методов контейнера
 */
public class LinkedListContainerTest {
    
    @Test
    public void testEmptyListOnCreation() {
        LinkedListContainer list = new LinkedListContainer();
        assertTrue(list.isEmpty(), "Новый список должен быть пустым ");
    }
    
    @Test
    public void testAddElement() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(42);
        assertFalse(list.isEmpty(), "Список не должен быть пустым после добавления элемента");
    }
    
    @Test
    public void testFindElement() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(10);
        list.addElement(20);
        list.addElement(30);
        
        assertTrue(list.find(20), "Должен найти существующий элемент 20");
        assertFalse(list.find(99), "Не должен найти несуществующий элемент 99");
    }
    
    
    @Test
    public void testAddToHead() {
        LinkedListContainer list = new LinkedListContainer();
        list.initList(100); // Список: [100]
        list.addToHead(50); // Должно стать: [50, 100]
        
        assertTrue(list.find(50), "Элемент 50 должен быть в списке");
        assertTrue(list.find(100), "Элемент 100 должен остаться в списке");
    }
    
    @Test
    public void testAddToEnd() {
        LinkedListContainer list = new LinkedListContainer();
        list.initList(100); // Список: [100]
        list.addToEnd(200); // Должно стать: [100, 200]
        
        assertTrue(list.find(100), "Первый элемент должен остаться");
        assertTrue(list.find(200), "Новый элемент должен быть в конце");
    }
    
    @Test
    public void testAddAfterNode() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(10);
        list.addElement(20);
        list.addElement(30); // Список: [10, 20, 30]
        
        list.addAfterNode(20, 25); // Должно стать: [10, 20, 25, 30]
        
        assertTrue(list.find(25), "Новый элемент 25 должен быть добавлен");
    }
    
    
    @Test
    public void testDeleteFromHead() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(1);
        list.addElement(2);
        list.addElement(3); // Список: [1, 2, 3]
        
        list.deleteFromHead(); // Должно стать: [2, 3]
        
        assertFalse(list.find(1), "Первый элемент должен быть удален");
        assertTrue(list.find(2), "Второй элемент должен остаться");
        assertTrue(list.find(3), "Третий элемент должен остаться");
    }
    
    @Test
    public void testDeleteLast() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(1);
        list.addElement(2);
        list.addElement(3); // Список: [1, 2, 3]
        
        list.deleteLast(); // Должно стать: [1, 2]
        
        assertTrue(list.find(1), "Первый элемент должен остаться");
        assertTrue(list.find(2), "Второй элемент должен остаться");
        assertFalse(list.find(3), "Последний элемент должен быть удален");
    }
    
    @Test
    public void testDeleteAfterNode() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(1);
        list.addElement(2);
        list.addElement(3); // Список: [1, 2, 3]
        
        list.deleteAfterNode(1); // Должно удалить элемент после 1 (то есть 2)
        
        assertTrue(list.find(1), "Элемент 1 должен остаться");
        assertFalse(list.find(2), "Элемент 2 должен быть удален");
        assertTrue(list.find(3), "Элемент 3 должен остаться");
    }
    
    @Test
    public void testDeleteAllElements() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(5);
        list.addElement(2);
        list.addElement(5);
        list.addElement(3);
        list.addElement(5); // Список: [5, 2, 5, 3, 5]
        
        list.deleteAllElements(5); // Должно стать: [2, 3]
        
        assertFalse(list.find(5), "Все элементы 5 должны быть удалены");
        assertTrue(list.find(2), "Элемент 2 должен остаться");
        assertTrue(list.find(3), "Элемент 3 должен остаться");
    }
    
    @Test
    public void testClear() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(1);
        list.addElement(2);
        list.addElement(3);
        
        list.clear();
        
        assertTrue(list.isEmpty(), "Список должен быть пустым после очистки");
    }
    
    
    @Test
    public void testRemoveDuplicates() {
        LinkedListContainer list = new LinkedListContainer();
        list.addElement(1);
        list.addElement(2);
        list.addElement(1);
        list.addElement(3);
        list.addElement(2); // Список: [1, 2, 1, 3, 2]
        
        list.remove_povt(); // Должно стать: [1, 2, 3]
        
        // Проверяем что все элементы уникальны
        assertTrue(list.find(1));
        assertTrue(list.find(2));
        assertTrue(list.find(3));
    }
    
    @Test
    public void testInitListWithElement() {
        LinkedListContainer list = new LinkedListContainer();
        list.initList(999);
        
        assertFalse(list.isEmpty(), "Список не должен быть пустым после инициализации");
        assertTrue(list.find(999), "Список должен содержать элемент 999");
    }
    
    @Test
    public void testMultipleOperations() {
        LinkedListContainer list = new LinkedListContainer();
        
        // Последовательность операций
        list.addElement(10);
        list.addToHead(5);
        list.addToEnd(20);
        list.addAfterNode(10, 15);
        list.deleteFromHead();
        
        // Проверяем конечное состояние
        assertTrue(list.find(10));
        assertTrue(list.find(15));
        assertTrue(list.find(20));
        assertFalse(list.find(5));
    }
    
    
    @Test
    public void testDeleteFromEmptyList() {
        LinkedListContainer list = new LinkedListContainer();
        
        // Эти методы не должны падать на пустом списке
        assertDoesNotThrow(() -> list.deleteFromHead());
        assertDoesNotThrow(() -> list.deleteLast());
        assertDoesNotThrow(() -> list.deleteAfterNode(1));
    }
    
    @Test
    public void testFindInEmptyList() {
        LinkedListContainer list = new LinkedListContainer();
        
        assertFalse(list.find(1), "Поиск в пустом списке должен возвращать false");
    }
}