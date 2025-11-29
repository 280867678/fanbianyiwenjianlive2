package org.eclipse.jetty.util;

import java.util.AbstractList;
import java.util.NoSuchElementException;
import java.util.Queue;

/* renamed from: org.eclipse.jetty.util.a */
/* loaded from: classes.dex */
public class C20858a<E> extends AbstractList<E> implements Queue<E> {

    /* renamed from: a */
    public static final int f65002a = 64;

    /* renamed from: b */
    public static final int f65003b = 32;

    /* renamed from: c */
    protected final Object f65004c;

    /* renamed from: d */
    protected final int f65005d;

    /* renamed from: e */
    protected Object[] f65006e;

    /* renamed from: f */
    protected int f65007f;

    /* renamed from: g */
    protected int f65008g;

    /* renamed from: h */
    protected int f65009h;

    public C20858a() {
        this(64, -1);
    }

    public C20858a(int i) {
        this(i, -1);
    }

    public C20858a(int i, int i2) {
        this(i, i2, null);
    }

    public C20858a(int i, int i2, Object obj) {
        this.f65004c = obj == null ? this : obj;
        this.f65005d = i2;
        this.f65006e = new Object[i];
    }

    /* renamed from: a */
    public int m3603a() {
        int length;
        synchronized (this.f65004c) {
            length = this.f65006e.length;
        }
        return length;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Queue
    public boolean add(E e) {
        if (offer(e)) {
            return true;
        }
        throw new IllegalStateException("Full");
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        boolean b;
        synchronized (this.f65004c) {
            b = m3598b((C20858a<E>) e);
        }
        return b;
    }

    /* renamed from: b */
    private boolean m3598b(E e) {
        if (this.f65009h == this.f65006e.length && !m3600b()) {
            return false;
        }
        this.f65009h++;
        Object[] objArr = this.f65006e;
        int i = this.f65008g;
        this.f65008g = i + 1;
        objArr[i] = e;
        if (this.f65008g == objArr.length) {
            this.f65008g = 0;
        }
        return true;
    }

    /* renamed from: a */
    public void m3601a(E e) {
        if (!m3598b((C20858a<E>) e)) {
            throw new IllegalStateException("Full");
        }
    }

    @Override // java.util.Queue
    public E element() {
        E b;
        synchronized (this.f65004c) {
            if (!isEmpty()) {
                b = m3599b(this.f65007f);
            } else {
                throw new NoSuchElementException();
            }
        }
        return b;
    }

    /* renamed from: b */
    private E m3599b(int i) {
        return (E) this.f65006e[i];
    }

    @Override // java.util.Queue
    public E peek() {
        synchronized (this.f65004c) {
            if (isEmpty()) {
                return null;
            }
            return m3599b(this.f65007f);
        }
    }

    @Override // java.util.Queue
    public E poll() {
        synchronized (this.f65004c) {
            if (this.f65009h == 0) {
                return null;
            }
            return m3597c();
        }
    }

    /* renamed from: c */
    private E m3597c() {
        E b = m3599b(this.f65007f);
        Object[] objArr = this.f65006e;
        int i = this.f65007f;
        objArr[i] = null;
        this.f65009h--;
        int i2 = i + 1;
        this.f65007f = i2;
        if (i2 == objArr.length) {
            this.f65007f = 0;
        }
        return b;
    }

    @Override // java.util.Queue
    public E remove() {
        E c;
        synchronized (this.f65004c) {
            if (this.f65009h != 0) {
                c = m3597c();
            } else {
                throw new NoSuchElementException();
            }
        }
        return c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        synchronized (this.f65004c) {
            this.f65009h = 0;
            this.f65007f = 0;
            this.f65008g = 0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        boolean z;
        synchronized (this.f65004c) {
            z = this.f65009h == 0;
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i;
        synchronized (this.f65004c) {
            i = this.f65009h;
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        E a;
        synchronized (this.f65004c) {
            if (i >= 0) {
                if (i < this.f65009h) {
                    a = m3602a(i);
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65009h + ")");
        }
        return a;
    }

    /* renamed from: a */
    public E m3602a(int i) {
        return m3599b((this.f65007f + i) % this.f65006e.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i) {
        E b;
        synchronized (this.f65004c) {
            if (i >= 0) {
                if (i < this.f65009h) {
                    int length = (this.f65007f + i) % this.f65006e.length;
                    b = m3599b(length);
                    if (length < this.f65008g) {
                        System.arraycopy(this.f65006e, length + 1, this.f65006e, length, this.f65008g - length);
                        this.f65008g--;
                        this.f65009h--;
                    } else {
                        System.arraycopy(this.f65006e, length + 1, this.f65006e, length, (this.f65006e.length - length) - 1);
                        if (this.f65008g > 0) {
                            this.f65006e[this.f65006e.length - 1] = this.f65006e[0];
                            System.arraycopy(this.f65006e, 1, this.f65006e, 0, this.f65008g - 1);
                            this.f65008g--;
                        } else {
                            this.f65008g = this.f65006e.length - 1;
                        }
                        this.f65009h--;
                    }
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65009h + ")");
        }
        return b;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        E b;
        synchronized (this.f65004c) {
            if (i >= 0) {
                if (i < this.f65009h) {
                    int i2 = this.f65007f + i;
                    if (i2 >= this.f65006e.length) {
                        i2 -= this.f65006e.length;
                    }
                    b = m3599b(i2);
                    this.f65006e[i2] = e;
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65009h + ")");
        }
        return b;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        synchronized (this.f65004c) {
            if (i >= 0) {
                if (i <= this.f65009h) {
                    if (this.f65009h == this.f65006e.length && !m3600b()) {
                        throw new IllegalStateException("Full");
                    }
                    if (i == this.f65009h) {
                        add(e);
                    } else {
                        int i2 = this.f65007f + i;
                        if (i2 >= this.f65006e.length) {
                            i2 -= this.f65006e.length;
                        }
                        this.f65009h++;
                        this.f65008g++;
                        if (this.f65008g == this.f65006e.length) {
                            this.f65008g = 0;
                        }
                        if (i2 < this.f65008g) {
                            System.arraycopy(this.f65006e, i2, this.f65006e, i2 + 1, this.f65008g - i2);
                            this.f65006e[i2] = e;
                        } else {
                            if (this.f65008g > 0) {
                                System.arraycopy(this.f65006e, 0, this.f65006e, 1, this.f65008g);
                                this.f65006e[0] = this.f65006e[this.f65006e.length - 1];
                            }
                            System.arraycopy(this.f65006e, i2, this.f65006e, i2 + 1, (this.f65006e.length - i2) - 1);
                            this.f65006e[i2] = e;
                        }
                    }
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65009h + ")");
        }
    }

    /* renamed from: b */
    protected boolean m3600b() {
        synchronized (this.f65004c) {
            if (this.f65005d <= 0) {
                return false;
            }
            Object[] objArr = new Object[this.f65006e.length + this.f65005d];
            int length = this.f65006e.length - this.f65007f;
            if (length > 0) {
                System.arraycopy(this.f65006e, this.f65007f, objArr, 0, length);
            }
            if (this.f65007f != 0) {
                System.arraycopy(this.f65006e, 0, objArr, length, this.f65008g);
            }
            this.f65006e = objArr;
            this.f65007f = 0;
            this.f65008g = this.f65009h;
            return true;
        }
    }
}
