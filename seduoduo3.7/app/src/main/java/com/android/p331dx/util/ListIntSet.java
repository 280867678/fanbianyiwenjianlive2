package com.android.p331dx.util;

import java.util.NoSuchElementException;

/* renamed from: com.android.dx.util.ListIntSet */
/* loaded from: classes.dex */
public class ListIntSet implements IntSet {

    /* renamed from: a */
    public final IntList f11141a = new IntList();

    public ListIntSet() {
        this.f11141a.m33289t();
    }

    @Override // com.android.p331dx.util.IntSet
    /* renamed from: a */
    public boolean mo33277a(int i) {
        return this.f11141a.m33296f(i) >= 0;
    }

    @Override // com.android.p331dx.util.IntSet
    public void add(int i) {
        int d = this.f11141a.m33298d(i);
        if (d < 0) {
            this.f11141a.m33302a(-(d + 1), i);
        }
    }

    @Override // com.android.p331dx.util.IntSet
    public IntIterator iterator() {
        return new IntIterator() { // from class: com.android.dx.util.ListIntSet.1

            /* renamed from: a */
            public int f11142a = 0;

            @Override // com.android.p331dx.util.IntIterator
            public boolean hasNext() {
                return this.f11142a < ListIntSet.this.f11141a.size();
            }

            @Override // com.android.p331dx.util.IntIterator
            public int next() {
                if (hasNext()) {
                    IntList intList = ListIntSet.this.f11141a;
                    int i = this.f11142a;
                    this.f11142a = i + 1;
                    return intList.get(i);
                }
                throw new NoSuchElementException();
            }
        };
    }

    public String toString() {
        return this.f11141a.toString();
    }

    @Override // com.android.p331dx.util.IntSet
    /* renamed from: a */
    public void mo33276a(IntSet intSet) {
        int i = 0;
        if (intSet instanceof ListIntSet) {
            ListIntSet listIntSet = (ListIntSet) intSet;
            int size = this.f11141a.size();
            int size2 = listIntSet.f11141a.size();
            int i2 = 0;
            while (i < size2 && i2 < size) {
                while (i < size2 && listIntSet.f11141a.get(i) < this.f11141a.get(i2)) {
                    i++;
                    add(listIntSet.f11141a.get(i));
                }
                if (i == size2) {
                    break;
                }
                while (i2 < size && listIntSet.f11141a.get(i) >= this.f11141a.get(i2)) {
                    i2++;
                }
            }
            while (i < size2) {
                i++;
                add(listIntSet.f11141a.get(i));
            }
            this.f11141a.m33289t();
        } else if (intSet instanceof BitIntSet) {
            BitIntSet bitIntSet = (BitIntSet) intSet;
            while (i >= 0) {
                this.f11141a.m33300c(i);
                i = Bits.m33365b(bitIntSet.f11111a, i + 1);
            }
            this.f11141a.m33289t();
        } else {
            IntIterator it = intSet.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
        }
    }

    @Override // com.android.p331dx.util.IntSet
    /* renamed from: a */
    public int mo33278a() {
        return this.f11141a.size();
    }
}
