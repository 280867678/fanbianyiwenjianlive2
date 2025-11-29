package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class EnumMultiset<E extends Enum<E>> extends AbstractMultiset<E> implements Serializable {

    /* renamed from: c */
    public transient Class<E> f24931c;

    /* renamed from: d */
    public transient E[] f24932d;

    /* renamed from: e */
    public transient int[] f24933e;

    /* renamed from: f */
    public transient int f24934f;

    /* renamed from: g */
    public transient long f24935g;

    /* loaded from: classes2.dex */
    abstract class Itr<T> implements Iterator<T> {

        /* renamed from: a */
        public int f24937a = 0;

        /* renamed from: b */
        public int f24938b = -1;

        public Itr() {
        }

        /* renamed from: a */
        public abstract T mo18516a(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f24937a < EnumMultiset.this.f24932d.length) {
                int[] iArr = EnumMultiset.this.f24933e;
                int i = this.f24937a;
                if (iArr[i] > 0) {
                    return true;
                }
                this.f24937a = i + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T a = mo18516a(this.f24937a);
                int i = this.f24937a;
                this.f24938b = i;
                this.f24937a = i + 1;
                return a;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m18681a(this.f24938b >= 0);
            if (EnumMultiset.this.f24933e[this.f24938b] > 0) {
                EnumMultiset.m18519c(EnumMultiset.this);
                EnumMultiset.this.f24935g -= EnumMultiset.this.f24933e[this.f24938b];
                EnumMultiset.this.f24933e[this.f24938b] = 0;
            }
            this.f24938b = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: a */
    public /* bridge */ /* synthetic */ int mo17620a(Object obj, int i) {
        return m18521b((EnumMultiset<E>) ((Enum) obj), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: c */
    public /* bridge */ /* synthetic */ int mo17611c(Object obj, int i) {
        return m18523a((EnumMultiset<E>) ((Enum) obj), i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.f24933e, 0);
        this.f24935g = 0L;
        this.f24934f = 0;
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: i */
    public int mo17609i() {
        return this.f24934f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public Iterator<E> iterator() {
        return Multisets.m17921a((Multiset) this);
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: j */
    public Iterator<E> mo17608j() {
        return new EnumMultiset<E>.Itr<E>() { // from class: com.google.common.collect.EnumMultiset.1
            @Override // com.google.common.collect.EnumMultiset.Itr
            /* renamed from: a */
            public E mo18516a(int i) {
                return (E) EnumMultiset.this.f24932d[i];
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: m */
    public Iterator<Multiset.Entry<E>> mo17607m() {
        return new EnumMultiset<E>.Itr<Multiset.Entry<E>>() { // from class: com.google.common.collect.EnumMultiset.2
            @Override // com.google.common.collect.EnumMultiset.Itr
            /* renamed from: a */
            public Multiset.Entry<E> mo18516a(final int i) {
                return new Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.EnumMultiset.2.1
                    @Override // com.google.common.collect.Multiset.Entry
                    public int getCount() {
                        return EnumMultiset.this.f24933e[i];
                    }

                    @Override // com.google.common.collect.Multiset.Entry
                    /* renamed from: b */
                    public E mo17603b() {
                        return (E) EnumMultiset.this.f24932d[i];
                    }
                };
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return Ints.m17124b(this.f24935g);
    }

    /* renamed from: c */
    public static /* synthetic */ int m18519c(EnumMultiset enumMultiset) {
        int i = enumMultiset.f24934f;
        enumMultiset.f24934f = i - 1;
        return i;
    }

    /* renamed from: b */
    public void m18520b(Object obj) {
        Preconditions.m19035a(obj);
        if (!m18518c(obj)) {
            throw new ClassCastException("Expected an " + this.f24931c + " but got " + obj);
        }
    }

    /* renamed from: c */
    public final boolean m18518c(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        int ordinal = r5.ordinal();
        E[] eArr = this.f24932d;
        return ordinal < eArr.length && eArr[ordinal] == r5;
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17621a(Object obj) {
        if (obj == null || !m18518c(obj)) {
            return 0;
        }
        return this.f24933e[((Enum) obj).ordinal()];
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: b */
    public int mo17613b(Object obj, int i) {
        if (obj == null || !m18518c(obj)) {
            return 0;
        }
        Enum r1 = (Enum) obj;
        CollectPreconditions.m18684a(i, "occurrences");
        if (i == 0) {
            return mo17621a(obj);
        }
        int ordinal = r1.ordinal();
        int[] iArr = this.f24933e;
        int i2 = iArr[ordinal];
        if (i2 == 0) {
            return 0;
        }
        if (i2 <= i) {
            iArr[ordinal] = 0;
            this.f24934f--;
            this.f24935g -= i2;
        } else {
            iArr[ordinal] = i2 - i;
            this.f24935g -= i;
        }
        return i2;
    }

    /* renamed from: a */
    public int m18523a(E e, int i) {
        m18520b(e);
        CollectPreconditions.m18684a(i, "occurrences");
        if (i == 0) {
            return mo17621a(e);
        }
        int ordinal = e.ordinal();
        int i2 = this.f24933e[ordinal];
        long j = i;
        long j2 = i2 + j;
        Preconditions.m19027a(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.f24933e[ordinal] = (int) j2;
        if (i2 == 0) {
            this.f24934f++;
        }
        this.f24935g += j;
        return i2;
    }

    /* renamed from: b */
    public int m18521b(E e, int i) {
        m18520b(e);
        CollectPreconditions.m18684a(i, "count");
        int ordinal = e.ordinal();
        int[] iArr = this.f24933e;
        int i2 = iArr[ordinal];
        iArr[ordinal] = i;
        this.f24935g += i - i2;
        if (i2 == 0 && i > 0) {
            this.f24934f++;
        } else if (i2 > 0 && i == 0) {
            this.f24934f--;
        }
        return i2;
    }
}
