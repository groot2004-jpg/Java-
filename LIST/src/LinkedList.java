import java.util.NoSuchElementException;

public class LinkedList<E> extends AbstractList<E> {
    private int size = 0;
    private Node<E> head;
    private Node<E> tail;

    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        Node(Node<E> prev, E data, Node<E> next) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public E get(int index) {
        checkIndex(index);
        return getNode(index).data;
    }

    @Override
    public E set(int index, E element) {
        checkIndex(index);
        Node<E> node = getNode(index);
        E oldVal = node.data;
        node.data = element;
        return oldVal;
    }

    @Override
    public void add(int index, E element) {
        checkIndexForAdd(index);

        if (index == size) {
            // Добавление в конец
            final Node<E> l = tail;
            final Node<E> newNode = new Node<>(l, element, null);
            tail = newNode;
            if (l == null) {
                head = newNode;
            } else {
                l.next = newNode;
            }
        } else {
            // Вставка в середину
            Node<E> successor = getNode(index);
            Node<E> predecessor = successor.prev;
            final Node<E> newNode = new Node<>(predecessor, element, successor);
            successor.prev = newNode;
            if (predecessor == null) {
                head = newNode;
            } else {
                predecessor.next = newNode;
            }
        }
        size++;
    }

    @Override
    public E remove(int index) {
        checkIndex(index);
        Node<E> nodeToRemove = getNode(index);
        final E element = nodeToRemove.data;
        final Node<E> next = nodeToRemove.next;
        final Node<E> prev = nodeToRemove.prev;

        if (prev == null) {
            head = next;
        } else {
            prev.next = next;
            nodeToRemove.prev = null;
        }

        if (next == null) {
            tail = prev;
        } else {
            next.prev = prev;
            nodeToRemove.next = null;
        }

        nodeToRemove.data = null;
        size--;
        return element;
    }

    @Override
    public void clear() {
        // Помогаем сборщику мусора
        Node<E> current = head;
        while (current != null) {
            Node<E> next = current.next;
            current.data = null;
            current.next = null;
            current.prev = null;
            current = next;
        }
        head = null;
        tail = null;
        size = 0;
    }

    // Внутренний класс итератора для LinkedList
    private class LinkedListIterator implements Iterator<E> {
        private Node<E> currentNode = head;

        @Override
        public boolean hasNext() {
            return currentNode != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Больше нет элементов для итерации");
            }
            E data = currentNode.data;
            currentNode = currentNode.next;
            return data;
        }
    }

    @Override
    public Iterator<E> iterator() {
        return new LinkedListIterator();
    }

    // Оптимизированный метод для получения узла по индексу
    private Node<E> getNode(int index) {
        if (index < (size >> 1)) {
            // Ищем с начала
            Node<E> x = head;
            for (int i = 0; i < index; i++) {
                x = x.next;
            }
            return x;
        } else {
            // Ищем с конца
            Node<E> x = tail;
            for (int i = size - 1; i > index; i--) {
                x = x.prev;
            }
            return x;
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }
    }

    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс для вставки: " + index + ", Размер: " + size);
        }
    }
}
