package com.koushikdutta.async.util;

import b.b.a.e.d;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public class ArrayDeque<E> extends AbstractCollection<E> implements d<E>, Cloneable, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ boolean f554a = !ArrayDeque.class.desiredAssertionStatus();
    public static final long serialVersionUID = 2340985798034038923L;

    /* renamed from: b  reason: collision with root package name */
    public transient Object[] f555b = new Object[16];
    public transient int c;
    public transient int d;

    /* loaded from: classes3.dex */
    private class a implements Iterator<E> {

        /* renamed from: a  reason: collision with root package name */
        public int f556a;

        /* renamed from: b  reason: collision with root package name */
        public int f557b;
        public int c;

        public a() {
            this.f556a = ArrayDeque.this.c;
            this.f557b = ArrayDeque.this.d;
            this.c = -1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f556a != this.f557b;
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.f556a != this.f557b) {
                E e = (E) ArrayDeque.this.f555b[this.f556a];
                if (ArrayDeque.this.d != this.f557b || e == null) {
                    throw new ConcurrentModificationException();
                }
                int i = this.f556a;
                this.c = i;
                this.f556a = (i + 1) & (ArrayDeque.this.f555b.length - 1);
                return e;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            int i = this.c;
            if (i >= 0) {
                if (ArrayDeque.this.b(i)) {
                    this.f556a = (this.f556a - 1) & (ArrayDeque.this.f555b.length - 1);
                    this.f557b = ArrayDeque.this.d;
                }
                this.c = -1;
                return;
            }
            throw new IllegalStateException();
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        a(readInt);
        this.c = 0;
        this.d = readInt;
        for (int i = 0; i < readInt; i++) {
            this.f555b[i] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        int length = this.f555b.length - 1;
        for (int i = this.c; i != this.d; i = (i + 1) & length) {
            objectOutputStream.writeObject(this.f555b[i]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
        if (r3.f555b[r0] == null) goto L_0x003b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
        if (r2[(r2.length - 1) & (r1 - 1)] != null) goto L_0x003b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        if (f554a || this.f555b[this.d] == null) {
            if (!f554a) {
                int i = this.c;
                int i2 = this.d;
                if (i != i2) {
                    Object[] objArr = this.f555b;
                    if (objArr[i] != null) {
                    }
                    throw new AssertionError();
                }
            }
            if (!f554a) {
                Object[] objArr2 = this.f555b;
                if (objArr2[(this.c - 1) & (objArr2.length - 1)] != null) {
                    throw new AssertionError();
                }
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    public final void a(int i) {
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
        this.f555b = new Object[i2];
    }

    public final <T> T[] a(T[] tArr) {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            System.arraycopy(this.f555b, i, tArr, 0, size());
        } else if (i > i2) {
            Object[] objArr = this.f555b;
            int length = objArr.length - i;
            System.arraycopy(objArr, i, tArr, 0, length);
            System.arraycopy(this.f555b, 0, tArr, length, this.d);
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
            Object[] objArr = this.f555b;
            int length = (this.c - 1) & (objArr.length - 1);
            this.c = length;
            objArr[length] = e;
            if (this.c == this.d) {
                b();
                return;
            }
            return;
        }
        throw new NullPointerException("e == null");
    }

    public void addLast(E e) {
        if (e != null) {
            Object[] objArr = this.f555b;
            int i = this.d;
            objArr[i] = e;
            int length = (objArr.length - 1) & (i + 1);
            this.d = length;
            if (length == this.c) {
                b();
                return;
            }
            return;
        }
        throw new NullPointerException("e == null");
    }

    public final void b() {
        if (f554a || this.c == this.d) {
            int i = this.c;
            Object[] objArr = this.f555b;
            int length = objArr.length;
            int i2 = length - i;
            int i3 = length << 1;
            if (i3 >= 0) {
                Object[] objArr2 = new Object[i3];
                System.arraycopy(objArr, i, objArr2, 0, i2);
                System.arraycopy(this.f555b, 0, objArr2, i2, i);
                this.f555b = objArr2;
                this.c = 0;
                this.d = length;
                return;
            }
            throw new IllegalStateException("Sorry, deque too big");
        }
        throw new AssertionError();
    }

    public final boolean b(int i) {
        a();
        Object[] objArr = this.f555b;
        int length = objArr.length - 1;
        int i2 = this.c;
        int i3 = this.d;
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
            this.c = (i2 + 1) & length;
            return false;
        } else {
            if (i < i3) {
                System.arraycopy(objArr, i + 1, objArr, i, i5);
                this.d = i3 - 1;
            } else {
                System.arraycopy(objArr, i + 1, objArr, i, length - i);
                objArr[length] = objArr[0];
                System.arraycopy(objArr, 1, objArr, 0, i3);
                this.d = (i3 - 1) & length;
            }
            return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        int i = this.c;
        int i2 = this.d;
        if (i != i2) {
            this.d = 0;
            this.c = 0;
            int length = this.f555b.length - 1;
            do {
                this.f555b[i] = null;
                i = (i + 1) & length;
            } while (i != i2);
        }
    }

    public ArrayDeque<E> clone() {
        try {
            ArrayDeque<E> arrayDeque = (ArrayDeque) super.clone();
            System.arraycopy(this.f555b, 0, arrayDeque.f555b, 0, this.f555b.length);
            return arrayDeque;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f555b.length - 1;
        int i = this.c;
        while (true) {
            Object obj2 = this.f555b[i];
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
        E e = (E) this.f555b[this.c];
        if (e != null) {
            return e;
        }
        throw new NoSuchElementException();
    }

    public E getLast() {
        Object[] objArr = this.f555b;
        E e = (E) objArr[(this.d - 1) & (objArr.length - 1)];
        if (e != null) {
            return e;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.c == this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a();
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
        return (E) this.f555b[this.c];
    }

    @Override // java.util.Queue
    public E poll() {
        return pollFirst();
    }

    public E pollFirst() {
        int i = this.c;
        Object[] objArr = this.f555b;
        E e = (E) objArr[i];
        if (e == null) {
            return null;
        }
        objArr[i] = null;
        this.c = (i + 1) & (objArr.length - 1);
        return e;
    }

    @Override // java.util.Queue
    public E remove() {
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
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
        int length = this.f555b.length - 1;
        int i = this.c;
        while (true) {
            Object obj2 = this.f555b[i];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                b(i);
                return true;
            }
            i = (i + 1) & length;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return (this.d - this.c) & (this.f555b.length - 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return a(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        a(tArr);
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }
}
