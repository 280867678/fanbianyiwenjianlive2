package p063c.p118i.p187c.p190y;

import java.math.BigDecimal;

/* renamed from: c.i.c.y.g */
/* loaded from: classes.dex */
public final class C2821g extends Number {

    /* renamed from: a */
    private final String f12278a;

    public C2821g(String str) {
        this.f12278a = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f12278a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2821g)) {
            return false;
        }
        String str = this.f12278a;
        String str2 = ((C2821g) obj).f12278a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f12278a);
    }

    public int hashCode() {
        return this.f12278a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f12278a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f12278a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f12278a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f12278a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f12278a).longValue();
        }
    }

    public String toString() {
        return this.f12278a;
    }
}
