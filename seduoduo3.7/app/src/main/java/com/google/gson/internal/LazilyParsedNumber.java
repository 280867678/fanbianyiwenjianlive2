package com.google.gson.internal;

import java.math.BigDecimal;

/* loaded from: classes2.dex */
public final class LazilyParsedNumber extends Number {

    /* renamed from: a */
    public final String f27712a;

    public LazilyParsedNumber(String str) {
        this.f27712a = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f27712a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazilyParsedNumber)) {
            return false;
        }
        String str = this.f27712a;
        String str2 = ((LazilyParsedNumber) obj).f27712a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f27712a);
    }

    public int hashCode() {
        return this.f27712a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f27712a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f27712a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f27712a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f27712a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f27712a).longValue();
        }
    }

    public String toString() {
        return this.f27712a;
    }
}
