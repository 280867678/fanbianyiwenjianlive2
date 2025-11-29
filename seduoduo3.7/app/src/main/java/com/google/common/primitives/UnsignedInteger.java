package com.google.common.primitives;

import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {

    /* renamed from: a */
    public static final UnsignedInteger f26301a = m17079a(0);

    /* renamed from: b */
    public static final UnsignedInteger f26302b = m17079a(1);

    /* renamed from: c */
    public static final UnsignedInteger f26303c = m17079a(-1);

    /* renamed from: d */
    public final int f26304d;

    public UnsignedInteger(int i) {
        this.f26304d = i & (-1);
    }

    /* renamed from: a */
    public static UnsignedInteger m17079a(int i) {
        return new UnsignedInteger(i);
    }

    /* renamed from: b */
    public String m17077b(int i) {
        return UnsignedInts.m17073b(this.f26304d, i);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedInteger) && this.f26304d == ((UnsignedInteger) obj).f26304d;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) longValue();
    }

    public int hashCode() {
        return this.f26304d;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f26304d;
    }

    @Override // java.lang.Number
    public long longValue() {
        return UnsignedInts.m17074b(this.f26304d);
    }

    public String toString() {
        return m17077b(10);
    }

    /* renamed from: a */
    public int compareTo(UnsignedInteger unsignedInteger) {
        Preconditions.m19035a(unsignedInteger);
        return UnsignedInts.m17075a(this.f26304d, unsignedInteger.f26304d);
    }
}
