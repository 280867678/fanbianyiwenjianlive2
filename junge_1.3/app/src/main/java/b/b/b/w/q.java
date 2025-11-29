package b.b.b.w;

import java.math.BigDecimal;

/* loaded from: classes.dex */
public final class q extends Number {

    /* renamed from: b  reason: collision with root package name */
    public final String f2459b;

    public q(String str) {
        this.f2459b = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f2459b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        String str = this.f2459b;
        String str2 = ((q) obj).f2459b;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f2459b);
    }

    public int hashCode() {
        return this.f2459b.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f2459b);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f2459b);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f2459b).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f2459b);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f2459b).longValue();
        }
    }

    public String toString() {
        return this.f2459b;
    }
}
