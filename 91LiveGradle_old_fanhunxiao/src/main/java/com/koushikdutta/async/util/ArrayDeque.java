package com.koushikdutta.async.util;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p007b.p012b.p013a.p021e.AbstractC0696d;

public class ArrayDeque<E> extends AbstractCollection<E> implements AbstractC0696d<E>, Cloneable, Serializable {

    /* renamed from: a */
    public static final /* synthetic */ boolean f1597a = (!ArrayDeque.class.desiredAssertionStatus());
    public static final long serialVersionUID = 2340985798034038923L;

    /* renamed from: b */
    public transient Object[] f1598b = new Object[16];

    /* renamed from: c */
    public transient int f1599c;

    /* renamed from: d */
    public transient int f1600d;

    /* access modifiers changed from: private */
    /* renamed from: com.koushikdutta.async.util.ArrayDeque$a */
    public class C2142a implements Iterator<E> {

        /* renamed from: a */
        public int f1601a;

        /* renamed from: b */
        public int f1602b;

        /* renamed from: c */
        public int f1603c;

        public C2142a() {
            this.f1601a = ArrayDeque.this.f1599c;
            this.f1602b = ArrayDeque.this.f1600d;
            this.f1603c = -1;
        }

        public boolean hasNext() {
            return this.f1601a != this.f1602b;
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.f1601a != this.f1602b) {
                E e = (E) ArrayDeque.this.f1598b[this.f1601a];
                if (ArrayDeque.this.f1600d != this.f1602b || e == null) {
                    throw new ConcurrentModificationException();
                }
                int i = this.f1601a;
                this.f1603c = i;
                this.f1601a = (i + 1) & (ArrayDeque.this.f1598b.length - 1);
                return e;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            int i = this.f1603c;
            if (i >= 0) {
                if (ArrayDeque.this.mo34587b((ArrayDeque) i)) {
                    this.f1601a = (this.f1601a - 1) & (ArrayDeque.this.f1598b.length - 1);
                    this.f1602b = ArrayDeque.this.f1600d;
                }
                this.f1603c = -1;
                return;
            }
            throw new IllegalStateException();
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        mo34581a(readInt);
        this.f1599c = 0;
        this.f1600d = readInt;
        for (int i = 0; i < readInt; i++) {
            this.f1598b[i] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        int length = this.f1598b.length - 1;
        for (int i = this.f1599c; i != this.f1600d; i = (i + 1) & length) {
            objectOutputStream.writeObject(this.f1598b[i]);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        if (r3.f1598b[r0] == null) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r2[(r2.length - 1) & (r1 - 1)] != null) goto L_0x003b;
     */
    /* renamed from: a */
    public final void mo34580a() {
        if (f1597a || this.f1598b[this.f1600d] == null) {
            if (!f1597a) {
                int i = this.f1599c;
                int i2 = this.f1600d;
                if (i != i2) {
                    Object[] objArr = this.f1598b;
                    if (objArr[i] != null) {
                    }
                }
                throw new AssertionError();
            }
            if (!f1597a) {
                Object[] objArr2 = this.f1598b;
                if (objArr2[(this.f1599c - 1) & (objArr2.length - 1)] != null) {
                    throw new AssertionError();
                }
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public final void mo34581a(int i) {
        int i2 = 8;
        if (i >= 8) {
            int i3 = i | (i >>> 1);
            int i4 = i3 | (i3 >>> 2);
            int i5 = i4 | (i4 >>> 4);
            int i6 = i5 | (i5 >>> 8);
            i2 = (i6 | (i6 >>> 16)) + 1;
            if (i2 < 0) {
                i2 >>>= 1;
            }
        }
        this.f1598b = new Object[i2];
    }

    /* renamed from: a */
    public final <T> T[] mo34582a(T[] tArr) {
        int i = this.f1599c;
        int i2 = this.f1600d;
        if (i < i2) {
            System.arraycopy(this.f1598b, i, tArr, 0, size());
        } else if (i > i2) {
            Object[] objArr = this.f1598b;
            int length = objArr.length - i;
            System.arraycopy(objArr, i, tArr, 0, length);
            System.arraycopy(this.f1598b, 0, tArr, length, this.f1600d);
        }
        return tArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e) {
        addLast(e);
        return true;
    }

    public void addFirst(E e) {
        if (e != null) {
            Object[] objArr = this.f1598b;
            int length = (this.f1599c - 1) & (objArr.length - 1);
            this.f1599c = length;
            objArr[length] = e;
            if (this.f1599c == this.f1600d) {
                mo34586b();
                return;
            }
            return;
        }
        throw new NullPointerException("e == null");
    }

    public void addLast(E e) {
        if (e != null) {
            Object[] objArr = this.f1598b;
            int i = this.f1600d;
            objArr[i] = e;
            int length = (objArr.length - 1) & (i + 1);
            this.f1600d = length;
            if (length == this.f1599c) {
                mo34586b();
                return;
            }
            return;
        }
        throw new NullPointerException("e == null");
    }

    /* renamed from: b */
    public final void mo34586b() {
        if (f1597a || this.f1599c == this.f1600d) {
            int i = this.f1599c;
            Object[] objArr = this.f1598b;
            int length = objArr.length;
            int i2 = length - i;
            int i3 = length << 1;
            if (i3 >= 0) {
                Object[] objArr2 = new Object[i3];
                System.arraycopy(objArr, i, objArr2, 0, i2);
                System.arraycopy(this.f1598b, 0, objArr2, i2, i);
                this.f1598b = objArr2;
                this.f1599c = 0;
                this.f1600d = length;
                return;
            }
            throw new IllegalStateException("Sorry, deque too big");
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    public final boolean mo34587b(int i) {
        mo34580a();
        Object[] objArr = this.f1598b;
        int length = objArr.length - 1;
        int i2 = this.f1599c;
        int i3 = this.f1600d;
        int i4 = (i - i2) & length;
        int i5 = (i3 - i) & length;
        if (i4 >= ((i3 - i2) & length)) {
            throw new ConcurrentModificationException();
        } else if (i4 < i5) {
            if (i2 <= i) {
                System.arraycopy(objArr, i2, objArr, i2 + 1, i4);
            } else {
                System.arraycopy(objArr, 0, objArr, 1, i);
                objArr[0] = objArr[length];
                System.arraycopy(objArr, i2, objArr, i2 + 1, length - i2);
            }
            objArr[i2] = null;
            this.f1599c = (i2 + 1) & length;
            return false;
        } else {
            if (i < i3) {
                System.arraycopy(objArr, i + 1, objArr, i, i5);
                this.f1600d = i3 - 1;
            } else {
                System.arraycopy(objArr, i + 1, objArr, i, length - i);
                objArr[length] = objArr[0];
                System.arraycopy(objArr, 1, objArr, 0, i3);
                this.f1600d = (i3 - 1) & length;
            }
            return true;
        }
    }

    public void clear() {
        int i = this.f1599c;
        int i2 = this.f1600d;
        if (i != i2) {
            this.f1600d = 0;
            this.f1599c = 0;
            int length = this.f1598b.length - 1;
            do {
                this.f1598b[i] = null;
                i = (i + 1) & length;
            } while (i != i2);
        }
    }

    @Override // java.lang.Object
    public ArrayDeque<E> clone() {
        try {
            ArrayDeque<E> arrayDeque = (ArrayDeque) super.clone();
            System.arraycopy(this.f1598b, 0, arrayDeque.f1598b, 0, this.f1598b.length);
            return arrayDeque;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f1598b.length - 1;
        int i = this.f1599c;
        while (true) {
            Object obj2 = this.f1598b[i];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                return true;
            }
            i = (i + 1) & length;
        }
    }

    @Override // java.util.Queue
    public E element() {
        return getFirst();
    }

    public E getFirst() {
        E e = (E) this.f1598b[this.f1599c];
        if (e != null) {
            return e;
        }
        throw new NoSuchElementException();
    }

    public E getLast() {
        Object[] objArr = this.f1598b;
        E e = (E) objArr[(this.f1600d - 1) & (objArr.length - 1)];
        if (e != null) {
            return e;
        }
        throw new NoSuchElementException();
    }

    public boolean isEmpty() {
        return this.f1599c == this.f1600d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new C2142a();
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        return offerLast(e);
    }

    public boolean offerLast(E e) {
        addLast(e);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return peekFirst();
    }

    public E peekFirst() {
        return (E) this.f1598b[this.f1599c];
    }

    @Override // java.util.Queue
    public E poll() {
        return pollFirst();
    }

    public E pollFirst() {
        int i = this.f1599c;
        Object[] objArr = this.f1598b;
        E e = (E) objArr[i];
        if (e == null) {
            return null;
        }
        objArr[i] = null;
        this.f1599c = (i + 1) & (objArr.length - 1);
        return e;
    }

    @Override // java.util.Queue
    public E remove() {
        return removeFirst();
    }

    public boolean remove(Object obj) {
        return removeFirstOccurrence(obj);
    }

    public E removeFirst() {
        E pollFirst = pollFirst();
        if (pollFirst != null) {
            return pollFirst;
        }
        throw new NoSuchElementException();
    }

    public boolean removeFirstOccurrence(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f1598b.length - 1;
        int i = this.f1599c;
        while (true) {
            Object obj2 = this.f1598b[i];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                mo34587b(i);
                return true;
            }
            i = (i + 1) & length;
        }
    }

    public int size() {
        return (this.f1600d - this.f1599c) & (this.f1598b.length - 1);
    }

    public Object[] toArray() {
        return mo34582a(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        mo34582a(tArr);
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }
}
