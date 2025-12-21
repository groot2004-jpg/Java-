public abstract class AbstractList<E> {
    public abstract E get(int index);
    public abstract E set(int index, E element);
    public abstract void add(int index, E element);
    public abstract E remove(int index);
    public abstract int size();
    public abstract void clear();

    public void add(E element) {
        add(size(), element);
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public int indexOf(Object o) {
        for (int i = 0; i < size(); i++) {
            if (o == null ? get(i) == null : o.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    public boolean remove(Object o) {
        int index = indexOf(o);
        if (index >= 0) {
            remove(index);
            return true;
        }
        return false;
    }

    public abstract Iterator<E> iterator();

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        Iterator<E> it = iterator();
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            E e = it.next();
            sb.append(e == this ? "(this Collection)" : e);
            if (!it.hasNext()) {
                return sb.append(']').toString();
            }
            sb.append(',').append(' ');
        }
    }
}
