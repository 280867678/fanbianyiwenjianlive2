package p063c.p120j.p189c.p192y;

import java.math.BigDecimal;

/* renamed from: c.j.c.y.g */
/* loaded from: classes.dex */
public final class C2863g extends Number {

    /* renamed from: a */
    private final String f12312a;

    public C2863g(String str) {
        this.f12312a = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f12312a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2863g)) {
            return false;
        }
        String str = this.f12312a;
        String str2 = ((C2863g) obj).f12312a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f12312a);
    }

    public int hashCode() {
        return this.f12312a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f12312a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f12312a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f12312a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f12312a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f12312a).longValue();
        }
    }

    public String toString() {
        return this.f12312a;
    }
}
