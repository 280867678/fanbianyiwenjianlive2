package com.android.p331dx.util;

import java.util.NoSuchElementException;

/* renamed from: com.android.dx.util.BitIntSet */
/* loaded from: classes.dex */
public class BitIntSet implements IntSet {

    /* renamed from: a */
    public int[] f11111a;

    public BitIntSet(int i) {
        this.f11111a = Bits.m33373a(i);
    }

    @Override // com.android.p331dx.util.IntSet
    /* renamed from: a */
    public boolean mo33277a(int i) {
        return i < Bits.m33366b(this.f11111a) && Bits.m33363c(this.f11111a, i);
    }

    @Override // com.android.p331dx.util.IntSet
    public void add(int i) {
        m33374b(i);
        Bits.m33368a(this.f11111a, i, true);
    }

    /* renamed from: b */
    public final void m33374b(int i) {
        if (i >= Bits.m33366b(this.f11111a)) {
            int[] a = Bits.m33373a(Math.max(i + 1, Bits.m33366b(this.f11111a) * 2));
            int[] iArr = this.f11111a;
            System.arraycopy(iArr, 0, a, 0, iArr.length);
            this.f11111a = a;
        }
    }

    @Override // com.android.p331dx.util.IntSet
    public IntIterator iterator() {
        return new IntIterator() { // from class: com.android.dx.util.BitIntSet.1

            /* renamed from: a */
            public int f11112a;

            {
                this.f11112a = Bits.m33365b(BitIntSet.this.f11111a, 0);
            }

            @Override // com.android.p331dx.util.IntIterator
            public boolean hasNext() {
                return this.f11112a >= 0;
            }

            @Override // com.android.p331dx.util.IntIterator
            public int next() {
                if (hasNext()) {
                    int i = this.f11112a;
                    this.f11112a = Bits.m33365b(BitIntSet.this.f11111a, i + 1);
                    return i;
                }
                throw new NoSuchElementException();
            }
        };
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        int b = Bits.m33365b(this.f11111a, 0);
        boolean z = true;
        while (b >= 0) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(b);
            b = Bits.m33365b(this.f11111a, b + 1);
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // com.android.p331dx.util.IntSet
    /* renamed from: a */
    public void mo33276a(IntSet intSet) {
        if (intSet instanceof BitIntSet) {
            BitIntSet bitIntSet = (BitIntSet) intSet;
            m33374b(Bits.m33366b(bitIntSet.f11111a) + 1);
            Bits.m33367a(this.f11111a, bitIntSet.f11111a);
        } else if (intSet instanceof ListIntSet) {
            ListIntSet listIntSet = (ListIntSet) intSet;
            int size = listIntSet.f11141a.size();
            if (size > 0) {
                m33374b(listIntSet.f11141a.get(size - 1));
            }
            for (int i = 0; i < listIntSet.f11141a.size(); i++) {
                Bits.m33368a(this.f11111a, listIntSet.f11141a.get(i), true);
            }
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
        return Bits.m33371a(this.f11111a);
    }
}
