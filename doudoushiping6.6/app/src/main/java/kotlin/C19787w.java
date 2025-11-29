package kotlin;

import com.google.android.exoplayer2.text.p214f.C6639b;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0001H\u0087\n\u001a\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\n\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0001H\u0087\n\u001a\r\u0010\u0006\u001a\u00020\u0001*\u00020\u0001H\u0087\b\u001a\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u0015\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\n\u001a\u0015\u0010\u000b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0087\f\u001a\u0015\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0087\f\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\n\u001a\r\u0010\u0010\u001a\u00020\u0011*\u00020\u0001H\u0087\b\u001a!\u0010\u0010\u001a\u00020\u0011*\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0087\b\u001a\r\u0010\u0015\u001a\u00020\u0001*\u00020\rH\u0087\b\u001a\r\u0010\u0015\u001a\u00020\u0001*\u00020\u0016H\u0087\b\u001a\r\u0010\u0017\u001a\u00020\u0001*\u00020\u0001H\u0087\n\u001a\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f¨\u0006\u0019"}, m10020e = {"and", "Ljava/math/BigInteger;", "other", "dec", C6639b.f21508d, "inc", "inv", "minus", "or", "plus", "rem", "shl", "n", "", "shr", "times", "toBigDecimal", "Ljava/math/BigDecimal;", "scale", "mathContext", "Ljava/math/MathContext;", "toBigInteger", "", "unaryMinus", "xor", "kotlin-stdlib"}, m10019f = "kotlin/NumbersKt", m10017h = 1)
/* renamed from: kotlin.w */
/* loaded from: classes.dex */
public class C19787w extends C19786v {
    @AbstractC19477f
    /* renamed from: a */
    private static final BigInteger m9421a(@AbstractC21186d BigInteger plus, BigInteger bigInteger) {
        C19563ae.m10736f(plus, "$this$plus");
        BigInteger add = plus.add(bigInteger);
        C19563ae.m10749b(add, "this.add(other)");
        return add;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final BigInteger m9418b(@AbstractC21186d BigInteger minus, BigInteger bigInteger) {
        C19563ae.m10736f(minus, "$this$minus");
        BigInteger subtract = minus.subtract(bigInteger);
        C19563ae.m10749b(subtract, "this.subtract(other)");
        return subtract;
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final BigInteger m9416c(@AbstractC21186d BigInteger times, BigInteger bigInteger) {
        C19563ae.m10736f(times, "$this$times");
        BigInteger multiply = times.multiply(bigInteger);
        C19563ae.m10749b(multiply, "this.multiply(other)");
        return multiply;
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final BigInteger m9414d(@AbstractC21186d BigInteger div, BigInteger bigInteger) {
        C19563ae.m10736f(div, "$this$div");
        BigInteger divide = div.divide(bigInteger);
        C19563ae.m10749b(divide, "this.divide(other)");
        return divide;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: e */
    private static final BigInteger m9412e(@AbstractC21186d BigInteger rem, BigInteger bigInteger) {
        C19563ae.m10736f(rem, "$this$rem");
        BigInteger remainder = rem.remainder(bigInteger);
        C19563ae.m10749b(remainder, "this.remainder(other)");
        return remainder;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final BigInteger m9425a(@AbstractC21186d BigInteger unaryMinus) {
        C19563ae.m10736f(unaryMinus, "$this$unaryMinus");
        BigInteger negate = unaryMinus.negate();
        C19563ae.m10749b(negate, "this.negate()");
        return negate;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: b */
    private static final BigInteger m9420b(@AbstractC21186d BigInteger inc) {
        C19563ae.m10736f(inc, "$this$inc");
        BigInteger add = inc.add(BigInteger.ONE);
        C19563ae.m10749b(add, "this.add(BigInteger.ONE)");
        return add;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: c */
    private static final BigInteger m9417c(@AbstractC21186d BigInteger dec) {
        C19563ae.m10736f(dec, "$this$dec");
        BigInteger subtract = dec.subtract(BigInteger.ONE);
        C19563ae.m10749b(subtract, "this.subtract(BigInteger.ONE)");
        return subtract;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: d */
    private static final BigInteger m9415d(@AbstractC21186d BigInteger bigInteger) {
        BigInteger not = bigInteger.not();
        C19563ae.m10749b(not, "this.not()");
        return not;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: f */
    private static final BigInteger m9411f(@AbstractC21186d BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger and = bigInteger.and(bigInteger2);
        C19563ae.m10749b(and, "this.and(other)");
        return and;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: g */
    private static final BigInteger m9410g(@AbstractC21186d BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger or = bigInteger.or(bigInteger2);
        C19563ae.m10749b(or, "this.or(other)");
        return or;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: h */
    private static final BigInteger m9409h(@AbstractC21186d BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger xor = bigInteger.xor(bigInteger2);
        C19563ae.m10749b(xor, "this.xor(other)");
        return xor;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigInteger m9424a(@AbstractC21186d BigInteger bigInteger, int i) {
        BigInteger shiftLeft = bigInteger.shiftLeft(i);
        C19563ae.m10749b(shiftLeft, "this.shiftLeft(n)");
        return shiftLeft;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: b */
    private static final BigInteger m9419b(@AbstractC21186d BigInteger bigInteger, int i) {
        BigInteger shiftRight = bigInteger.shiftRight(i);
        C19563ae.m10749b(shiftRight, "this.shiftRight(n)");
        return shiftRight;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigInteger m9427a(int i) {
        BigInteger valueOf = BigInteger.valueOf(i);
        C19563ae.m10749b(valueOf, "BigInteger.valueOf(this.toLong())");
        return valueOf;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigInteger m9426a(long j) {
        BigInteger valueOf = BigInteger.valueOf(j);
        C19563ae.m10749b(valueOf, "BigInteger.valueOf(this)");
        return valueOf;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: e */
    private static final BigDecimal m9413e(@AbstractC21186d BigInteger bigInteger) {
        return new BigDecimal(bigInteger);
    }

    /* renamed from: a */
    static /* synthetic */ BigDecimal m9422a(BigInteger bigInteger, int i, MathContext mathContext, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            mathContext = MathContext.UNLIMITED;
            C19563ae.m10749b(mathContext, "MathContext.UNLIMITED");
        }
        return new BigDecimal(bigInteger, i, mathContext);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final BigDecimal m9423a(@AbstractC21186d BigInteger bigInteger, int i, MathContext mathContext) {
        return new BigDecimal(bigInteger, i, mathContext);
    }
}
