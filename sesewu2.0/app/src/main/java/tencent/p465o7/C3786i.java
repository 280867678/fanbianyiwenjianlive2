package tencent.p465o7;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.i */
/* loaded from: classes.dex */
public final class C3786i implements AbstractC3891p {

    /* renamed from: a */
    public final Double f15696a;

    public C3786i(Double d) {
        if (d == null) {
            this.f15696a = Double.valueOf(Double.NaN);
        } else {
            this.f15696a = d;
        }
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        return this.f15696a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3786i)) {
            return false;
        }
        return this.f15696a.equals(((C3786i) obj).f15696a);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        return new C3786i(this.f15696a);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        boolean z = false;
        if (!Double.isNaN(this.f15696a.doubleValue()) && this.f15696a.doubleValue() != 0.0d) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        int i;
        if (Double.isNaN(this.f15696a.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(this.f15696a.doubleValue())) {
            return this.f15696a.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal stripTrailingZeros = BigDecimal.valueOf(this.f15696a.doubleValue()).stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        if (stripTrailingZeros.scale() > 0) {
            i = stripTrailingZeros.precision();
        } else {
            i = stripTrailingZeros.scale();
        }
        decimalFormat.setMinimumFractionDigits(i - 1);
        String format = decimalFormat.format(stripTrailingZeros);
        int indexOf = format.indexOf("E");
        if (indexOf <= 0) {
            return format;
        }
        int parseInt = Integer.parseInt(format.substring(indexOf + 1));
        if ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) {
            return format.replace("E-", "e-").replace("E", "e+");
        }
        return stripTrailingZeros.toPlainString();
    }

    public final int hashCode() {
        return this.f15696a.hashCode();
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return null;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    public final AbstractC3891p mo5674l(String str, C3806j4 j4Var, List list) {
        if ("toString".equals(str)) {
            return new C3951t(mo5676h());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", mo5676h(), str));
    }

    public final String toString() {
        return mo5676h();
    }
}
