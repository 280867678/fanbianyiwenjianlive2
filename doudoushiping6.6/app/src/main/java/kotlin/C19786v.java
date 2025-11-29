package kotlin;

import com.google.android.exoplayer2.text.p214f.C6639b;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0087\n\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\n\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0001H\u0087\n\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\n\u001a\r\u0010\n\u001a\u00020\u0001*\u00020\u000bH\u0087\b\u001a\u0015\u0010\n\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0087\b\u001a\r\u0010\n\u001a\u00020\u0001*\u00020\u000eH\u0087\b\u001a\u0015\u0010\n\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\f\u001a\u00020\rH\u0087\b\u001a\r\u0010\n\u001a\u00020\u0001*\u00020\u000fH\u0087\b\u001a\u0015\u0010\n\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0087\b\u001a\r\u0010\n\u001a\u00020\u0001*\u00020\u0010H\u0087\b\u001a\u0015\u0010\n\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\f\u001a\u00020\rH\u0087\b\u001a\r\u0010\u0011\u001a\u00020\u0001*\u00020\u0001H\u0087\n¨\u0006\u0012"}, m10020e = {"dec", "Ljava/math/BigDecimal;", C6639b.f21508d, "other", "inc", "minus", "mod", "plus", "rem", "times", "toBigDecimal", "", "mathContext", "Ljava/math/MathContext;", "", "", "", "unaryMinus", "kotlin-stdlib"}, m10019f = "kotlin/NumbersKt", m10017h = 1)
/* renamed from: kotlin.v */
/* loaded from: classes3.dex */
class C19786v {
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9435a(@AbstractC21186d BigDecimal plus, BigDecimal bigDecimal) {
        C19563ae.m10736f(plus, "$this$plus");
        BigDecimal add = plus.add(bigDecimal);
        C19563ae.m10749b(add, "this.add(other)");
        return add;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final BigDecimal m9433b(@AbstractC21186d BigDecimal minus, BigDecimal bigDecimal) {
        C19563ae.m10736f(minus, "$this$minus");
        BigDecimal subtract = minus.subtract(bigDecimal);
        C19563ae.m10749b(subtract, "this.subtract(other)");
        return subtract;
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final BigDecimal m9431c(@AbstractC21186d BigDecimal times, BigDecimal bigDecimal) {
        C19563ae.m10736f(times, "$this$times");
        BigDecimal multiply = times.multiply(bigDecimal);
        C19563ae.m10749b(multiply, "this.multiply(other)");
        return multiply;
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final BigDecimal m9430d(@AbstractC21186d BigDecimal div, BigDecimal bigDecimal) {
        C19563ae.m10736f(div, "$this$div");
        BigDecimal divide = div.divide(bigDecimal, RoundingMode.HALF_EVEN);
        C19563ae.m10749b(divide, "this.divide(other, RoundingMode.HALF_EVEN)");
        return divide;
    }

    @AbstractC19199c(m14071a = "Use rem(other) instead", m14070b = @AbstractC19146af(m14500a = "rem(other)", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    @AbstractC19477f
    /* renamed from: e */
    private static final BigDecimal m9429e(@AbstractC21186d BigDecimal mod, BigDecimal bigDecimal) {
        C19563ae.m10736f(mod, "$this$mod");
        BigDecimal remainder = mod.remainder(bigDecimal);
        C19563ae.m10749b(remainder, "this.remainder(other)");
        return remainder;
    }

    @AbstractC19477f
    /* renamed from: f */
    private static final BigDecimal m9428f(@AbstractC21186d BigDecimal rem, BigDecimal bigDecimal) {
        C19563ae.m10736f(rem, "$this$rem");
        BigDecimal remainder = rem.remainder(bigDecimal);
        C19563ae.m10749b(remainder, "this.remainder(other)");
        return remainder;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9436a(@AbstractC21186d BigDecimal unaryMinus) {
        C19563ae.m10736f(unaryMinus, "$this$unaryMinus");
        BigDecimal negate = unaryMinus.negate();
        C19563ae.m10749b(negate, "this.negate()");
        return negate;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: b */
    private static final BigDecimal m9434b(@AbstractC21186d BigDecimal inc) {
        C19563ae.m10736f(inc, "$this$inc");
        BigDecimal add = inc.add(BigDecimal.ONE);
        C19563ae.m10749b(add, "this.add(BigDecimal.ONE)");
        return add;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: c */
    private static final BigDecimal m9432c(@AbstractC21186d BigDecimal dec) {
        C19563ae.m10736f(dec, "$this$dec");
        BigDecimal subtract = dec.subtract(BigDecimal.ONE);
        C19563ae.m10749b(subtract, "this.subtract(BigDecimal.ONE)");
        return subtract;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9440a(int i) {
        BigDecimal valueOf = BigDecimal.valueOf(i);
        C19563ae.m10749b(valueOf, "BigDecimal.valueOf(this.toLong())");
        return valueOf;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9439a(int i, MathContext mathContext) {
        return new BigDecimal(i, mathContext);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9438a(long j) {
        BigDecimal valueOf = BigDecimal.valueOf(j);
        C19563ae.m10749b(valueOf, "BigDecimal.valueOf(this)");
        return valueOf;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9437a(long j, MathContext mathContext) {
        return new BigDecimal(j, mathContext);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9442a(float f) {
        return new BigDecimal(String.valueOf(f));
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9441a(float f, MathContext mathContext) {
        return new BigDecimal(String.valueOf(f), mathContext);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9444a(double d) {
        return new BigDecimal(String.valueOf(d));
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9443a(double d, MathContext mathContext) {
        return new BigDecimal(String.valueOf(d), mathContext);
    }
}
