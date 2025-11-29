package com.google.common.util.concurrent;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public class AtomicDouble extends Number implements Serializable {

    /* renamed from: a */
    public transient AtomicLong f26490a;

    public AtomicDouble(double d) {
        this.f26490a = new AtomicLong(Double.doubleToRawLongBits(d));
    }

    /* renamed from: b */
    public final double m16844b() {
        return Double.longBitsToDouble(this.f26490a.get());
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return m16844b();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) m16844b();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) m16844b();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) m16844b();
    }

    public String toString() {
        return Double.toString(m16844b());
    }

    public AtomicDouble() {
        this(0.0d);
    }
}
