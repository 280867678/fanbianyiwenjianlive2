package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class UnsignedLong extends Number implements Comparable<UnsignedLong>, Serializable {

    /* renamed from: a */
    public static final UnsignedLong f26307a = new UnsignedLong(0);

    /* renamed from: b */
    public static final UnsignedLong f26308b = new UnsignedLong(1);

    /* renamed from: c */
    public static final UnsignedLong f26309c = new UnsignedLong(-1);

    /* renamed from: d */
    public final long f26310d;

    public UnsignedLong(long j) {
        this.f26310d = j;
    }

    /* renamed from: a */
    public int compareTo(UnsignedLong unsignedLong) {
        Preconditions.m19035a(unsignedLong);
        return UnsignedLongs.m17068a(this.f26310d, unsignedLong.f26310d);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        long j = this.f26310d;
        double d = Long.MAX_VALUE & j;
        return j < 0 ? d + 9.223372036854776E18d : d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedLong) && this.f26310d == ((UnsignedLong) obj).f26310d;
    }

    @Override // java.lang.Number
    public float floatValue() {
        long j = this.f26310d;
        float f = (float) (Long.MAX_VALUE & j);
        return j < 0 ? f + 9.223372E18f : f;
    }

    public int hashCode() {
        return Longs.m17114a(this.f26310d);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f26310d;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f26310d;
    }

    public String toString() {
        return UnsignedLongs.m17067b(this.f26310d);
    }
}
