package p063c.p118i.p187c.p190y;

import java.math.BigDecimal;

/* renamed from: c.i.c.y.g */
/* loaded from: classes.dex */
public final class C2839g extends Number {

    /* renamed from: a */
    private final String f12284a;

    public C2839g(String str) {
        this.f12284a = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f12284a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2839g)) {
            return false;
        }
        String str = this.f12284a;
        String str2 = ((C2839g) obj).f12284a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f12284a);
    }

    public int hashCode() {
        return this.f12284a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f12284a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f12284a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f12284a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f12284a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f12284a).longValue();
        }
    }

    public String toString() {
        return this.f12284a;
    }
}
