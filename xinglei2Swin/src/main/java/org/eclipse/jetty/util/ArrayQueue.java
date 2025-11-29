package org.eclipse.jetty.util;

import java.util.AbstractList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class ArrayQueue<E> extends AbstractList<E> implements Queue<E> {
    public static final int DEFAULT_CAPACITY = 64;
    public static final int DEFAULT_GROWTH = 32;
    protected Object[] _elements;
    protected final int _growCapacity;
    protected final Object _lock;
    protected int _nextE;
    protected int _nextSlot;
    protected int _size;

    public ArrayQueue() {
        this(64, -1);
    }

    public ArrayQueue(int i) {
        this(i, -1);
    }

    public ArrayQueue(int i, int i2) {
        this(i, i2, null);
    }

    public ArrayQueue(int i, int i2, Object obj) {
        if (obj == null) {
            obj = this;
        }
        this._lock = obj;
        this._growCapacity = i2;
        this._elements = new Object[i];
    }

    public int getCapacity() {
        int length;
        synchronized (this._lock) {
            length = this._elements.length;
        }
        return length;
    }

    public boolean add(E e) {
        if (offer(e) != null) {
            return true;
        }
        throw new IllegalStateException("Full");
    }

    public boolean offer(E e) {
        synchronized (this._lock) {
            e = enqueue(e);
        }
        return e;
    }

    private boolean enqueue(E e) {
        if (this._size == this._elements.length && !grow()) {
            return false;
        }
        this._size++;
        Object[] objArr = this._elements;
        int i = this._nextSlot;
        this._nextSlot = i + 1;
        objArr[i] = e;
        if (this._nextSlot == objArr.length) {
            this._nextSlot = 0;
        }
        return true;
    }

    public void addUnsafe(E e) {
        if (enqueue(e) == null) {
            throw new IllegalStateException("Full");
        }
    }

    public E element() {
        E at;
        synchronized (this._lock) {
            if (isEmpty()) {
                throw new NoSuchElementException();
            }
            at = at(this._nextE);
        }
        return at;
    }

    private E at(int i) {
        return this._elements[i];
    }

    public E peek() {
        synchronized (this._lock) {
            if (isEmpty()) {
                return null;
            }
            E at = at(this._nextE);
            return at;
        }
    }

    public E poll() {
        synchronized (this._lock) {
            if (this._size == 0) {
                return null;
            }
            E dequeue = dequeue();
            return dequeue;
        }
    }

    private E dequeue() {
        E at = at(this._nextE);
        Object[] objArr = this._elements;
        int i = this._nextE;
        objArr[i] = null;
        this._size--;
        i++;
        this._nextE = i;
        if (i == objArr.length) {
            this._nextE = 0;
        }
        return at;
    }

    public E remove() {
        E dequeue;
        synchronized (this._lock) {
            if (this._size != 0) {
                dequeue = dequeue();
            } else {
                throw new NoSuchElementException();
            }
        }
        return dequeue;
    }

    public void clear() {
        synchronized (this._lock) {
            this._size = 0;
            this._nextE = 0;
            this._nextSlot = 0;
        }
    }

    public boolean isEmpty() {
        boolean z;
        synchronized (this._lock) {
            z = this._size == 0;
        }
        return z;
    }

    public int size() {
        int i;
        synchronized (this._lock) {
            i = this._size;
        }
        return i;
    }

    public E get(int i) {
        synchronized (this._lock) {
            if (i >= 0) {
                if (i < this._size) {
                    i = getUnsafe(i);
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("!(0<");
            stringBuilder.append(i);
            stringBuilder.append("<=");
            stringBuilder.append(this._size);
            stringBuilder.append(")");
            throw new IndexOutOfBoundsException(stringBuilder.toString());
        }
        return i;
    }

    public E getUnsafe(int i) {
        return at((this._nextE + i) % this._elements.length);
    }

    public E remove(int i) {
        synchronized (this._lock) {
            if (i >= 0) {
                if (i < this._size) {
                    int length = (this._nextE + i) % this._elements.length;
                    i = at(length);
                    if (length < this._nextSlot) {
                        System.arraycopy(this._elements, length + 1, this._elements, length, this._nextSlot - length);
                        this._nextSlot--;
                        this._size--;
                    } else {
                        System.arraycopy(this._elements, length + 1, this._elements, length, (this._elements.length - length) - 1);
                        if (this._nextSlot > 0) {
                            this._elements[this._elements.length - 1] = this._elements[0];
                            System.arraycopy(this._elements, 1, this._elements, 0, this._nextSlot - 1);
                            this._nextSlot--;
                        } else {
                            this._nextSlot = this._elements.length - 1;
                        }
                        this._size--;
                    }
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("!(0<");
            stringBuilder.append(i);
            stringBuilder.append("<=");
            stringBuilder.append(this._size);
            stringBuilder.append(")");
            throw new IndexOutOfBoundsException(stringBuilder.toString());
        }
        return i;
    }

    public E set(int i, E e) {
        synchronized (this._lock) {
            if (i >= 0) {
                if (i < this._size) {
                    int i2 = this._nextE + i;
                    if (i2 >= this._elements.length) {
                        i2 -= this._elements.length;
                    }
                    i = at(i2);
                    this._elements[i2] = e;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("!(0<");
            stringBuilder.append(i);
            stringBuilder.append("<=");
            stringBuilder.append(this._size);
            stringBuilder.append(")");
            throw new IndexOutOfBoundsException(stringBuilder.toString());
        }
        return i;
    }

    public void add(int i, E e) {
        synchronized (this._lock) {
            if (i >= 0) {
                if (i <= this._size) {
                    if (this._size == this._elements.length) {
                        if (!grow()) {
                            throw new IllegalStateException("Full");
                        }
                    }
                    if (i == this._size) {
                        add(e);
                    } else {
                        int i2 = this._nextE + i;
                        if (i2 >= this._elements.length) {
                            i2 -= this._elements.length;
                        }
                        this._size++;
                        this._nextSlot++;
                        if (this._nextSlot == this._elements.length) {
                            this._nextSlot = 0;
                        }
                        if (i2 < this._nextSlot) {
                            System.arraycopy(this._elements, i2, this._elements, i2 + 1, this._nextSlot - i2);
                            this._elements[i2] = e;
                        } else {
                            if (this._nextSlot > 0) {
                                System.arraycopy(this._elements, 0, this._elements, 1, this._nextSlot);
                                this._elements[0] = this._elements[this._elements.length - 1];
                            }
                            System.arraycopy(this._elements, i2, this._elements, i2 + 1, (this._elements.length - i2) - 1);
                            this._elements[i2] = e;
                        }
                    }
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("!(0<");
            stringBuilder.append(i);
            stringBuilder.append("<=");
            stringBuilder.append(this._size);
            stringBuilder.append(")");
            throw new IndexOutOfBoundsException(stringBuilder.toString());
        }
    }

    protected boolean grow() {
        synchronized (this._lock) {
            if (this._growCapacity <= 0) {
                return false;
            }
            Object obj = new Object[(this._elements.length + this._growCapacity)];
            int length = this._elements.length - this._nextE;
            if (length > 0) {
                System.arraycopy(this._elements, this._nextE, obj, 0, length);
            }
            if (this._nextE != 0) {
                System.arraycopy(this._elements, 0, obj, length, this._nextSlot);
            }
            this._elements = obj;
            this._nextE = 0;
            this._nextSlot = this._size;
            return true;
        }
    }
}
