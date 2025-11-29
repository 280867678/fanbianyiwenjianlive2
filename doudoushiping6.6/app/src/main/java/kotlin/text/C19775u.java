package kotlin.text;

import android.support.p014f.C0460a;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000X\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0005H\u0082\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\b\u001a\u00020\t*\u00020\u0003H\u0087\b\u001a\u0015\u0010\b\u001a\u00020\t*\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0087\b\u001a\u000e\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u0003H\u0007\u001a\u0016\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a\r\u0010\r\u001a\u00020\u000e*\u00020\u0003H\u0087\b\u001a\u0015\u0010\r\u001a\u00020\u000e*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u0003H\u0007\u001a\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\r\u0010\u0012\u001a\u00020\u0013*\u00020\u0003H\u0087\b\u001a\r\u0010\u0014\u001a\u00020\u0015*\u00020\u0003H\u0087\b\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\r\u0010\u0016\u001a\u00020\u0017*\u00020\u0003H\u0087\b\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001a\u001a\u00020\u001b*\u00020\u0003H\u0087\b\u001a\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001e\u001a\u00020\u0010*\u00020\u0003H\u0087\b\u001a\u0015\u0010\u001e\u001a\u00020\u0010*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\r\u0010\u001f\u001a\u00020 *\u00020\u0003H\u0087\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\r\u0010!\u001a\u00020\"*\u00020\u0003H\u0087\b\u001a\u0015\u0010!\u001a\u00020\"*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\u0015\u0010#\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\u0015\u0010#\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\u0015\u0010#\u001a\u00020\u0003*\u00020 2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b\u001a\u0015\u0010#\u001a\u00020\u0003*\u00020\"2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087\b¨\u0006$"}, m10020e = {"screenFloatValue", C0460a.f1912er, "str", "", "parse", "Lkotlin/Function1;", "screenFloatValue$StringsKt__StringNumberConversionsJVMKt", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "toBigDecimal", "Ljava/math/BigDecimal;", "mathContext", "Ljava/math/MathContext;", "toBigDecimalOrNull", "toBigInteger", "Ljava/math/BigInteger;", "radix", "", "toBigIntegerOrNull", "toBoolean", "", "toByte", "", "toDouble", "", "toDoubleOrNull", "(Ljava/lang/String;)Ljava/lang/Double;", "toFloat", "", "toFloatOrNull", "(Ljava/lang/String;)Ljava/lang/Float;", "toInt", "toLong", "", "toShort", "", "toString", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.u */
/* loaded from: classes3.dex */
class C19775u extends C19774t {
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: a */
    private static final String m9850a(byte b, int i) {
        String num = Integer.toString(b, C19746a.m9982a(C19746a.m9982a(i)));
        C19563ae.m10749b(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        return num;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: a */
    private static final String m9844a(short s, int i) {
        String num = Integer.toString(s, C19746a.m9982a(C19746a.m9982a(i)));
        C19563ae.m10749b(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        return num;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: a */
    private static final String m9849a(int i, int i2) {
        String num = Integer.toString(i, C19746a.m9982a(i2));
        C19563ae.m10749b(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        return num;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: a */
    private static final String m9848a(long j, int i) {
        String l = Long.toString(j, C19746a.m9982a(i));
        C19563ae.m10749b(l, "java.lang.Long.toString(this, checkRadix(radix))");
        return l;
    }

    @AbstractC19477f
    /* renamed from: f */
    private static final boolean m9834f(@AbstractC21186d String str) {
        return Boolean.parseBoolean(str);
    }

    @AbstractC19477f
    /* renamed from: g */
    private static final byte m9832g(@AbstractC21186d String str) {
        return Byte.parseByte(str);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: b */
    private static final byte m9842b(@AbstractC21186d String str, int i) {
        return Byte.parseByte(str, C19746a.m9982a(i));
    }

    @AbstractC19477f
    /* renamed from: h */
    private static final short m9831h(@AbstractC21186d String str) {
        return Short.parseShort(str);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: c */
    private static final short m9839c(@AbstractC21186d String str, int i) {
        return Short.parseShort(str, C19746a.m9982a(i));
    }

    @AbstractC19477f
    /* renamed from: i */
    private static final int m9830i(@AbstractC21186d String str) {
        return Integer.parseInt(str);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: d */
    private static final int m9837d(@AbstractC21186d String str, int i) {
        return Integer.parseInt(str, C19746a.m9982a(i));
    }

    @AbstractC19477f
    /* renamed from: j */
    private static final long m9829j(@AbstractC21186d String str) {
        return Long.parseLong(str);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: e */
    private static final long m9835e(@AbstractC21186d String str, int i) {
        return Long.parseLong(str, C19746a.m9982a(i));
    }

    @AbstractC19477f
    /* renamed from: k */
    private static final float m9828k(@AbstractC21186d String str) {
        return Float.parseFloat(str);
    }

    @AbstractC19477f
    /* renamed from: l */
    private static final double m9827l(@AbstractC21186d String str) {
        return Double.parseDouble(str);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: m */
    private static final BigInteger m9826m(@AbstractC21186d String str) {
        return new BigInteger(str);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: f */
    private static final BigInteger m9833f(@AbstractC21186d String str, int i) {
        return new BigInteger(str, C19746a.m9982a(i));
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21187e
    /* renamed from: d */
    public static final BigInteger m9838d(@AbstractC21186d String toBigIntegerOrNull) {
        C19563ae.m10736f(toBigIntegerOrNull, "$this$toBigIntegerOrNull");
        return C19769o.m9847a(toBigIntegerOrNull, 10);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21187e
    /* renamed from: a */
    public static final BigInteger m9847a(@AbstractC21186d String toBigIntegerOrNull, int i) {
        C19563ae.m10736f(toBigIntegerOrNull, "$this$toBigIntegerOrNull");
        C19746a.m9982a(i);
        int length = toBigIntegerOrNull.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        if (length != 1) {
            if (toBigIntegerOrNull.charAt(0) == '-') {
                i2 = 1;
            }
            while (i2 < length) {
                if (C19746a.m9983a(toBigIntegerOrNull.charAt(i2), i) < 0) {
                    return null;
                }
                i2++;
            }
        } else if (C19746a.m9983a(toBigIntegerOrNull.charAt(0), i) < 0) {
            return null;
        }
        return new BigInteger(toBigIntegerOrNull, C19746a.m9982a(i));
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: n */
    private static final BigDecimal m9825n(@AbstractC21186d String str) {
        return new BigDecimal(str);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: b */
    private static final BigDecimal m9841b(@AbstractC21186d String str, MathContext mathContext) {
        return new BigDecimal(str, mathContext);
    }

    /* renamed from: a */
    private static final <T> T m9845a(String str, AbstractC19518b<? super String, ? extends T> bVar) {
        try {
            if (C19768n.f60406a.matches(str)) {
                return bVar.invoke(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: b */
    public static final Float m9843b(@AbstractC21186d String toFloatOrNull) {
        C19563ae.m10736f(toFloatOrNull, "$this$toFloatOrNull");
        try {
            if (C19768n.f60406a.matches(toFloatOrNull)) {
                return Float.valueOf(Float.parseFloat(toFloatOrNull));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: c */
    public static final Double m9840c(@AbstractC21186d String toDoubleOrNull) {
        C19563ae.m10736f(toDoubleOrNull, "$this$toDoubleOrNull");
        try {
            if (C19768n.f60406a.matches(toDoubleOrNull)) {
                return Double.valueOf(Double.parseDouble(toDoubleOrNull));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21187e
    /* renamed from: e */
    public static final BigDecimal m9836e(@AbstractC21186d String toBigDecimalOrNull) {
        C19563ae.m10736f(toBigDecimalOrNull, "$this$toBigDecimalOrNull");
        try {
            if (C19768n.f60406a.matches(toBigDecimalOrNull)) {
                return new BigDecimal(toBigDecimalOrNull);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21187e
    /* renamed from: a */
    public static final BigDecimal m9846a(@AbstractC21186d String toBigDecimalOrNull, @AbstractC21186d MathContext mathContext) {
        C19563ae.m10736f(toBigDecimalOrNull, "$this$toBigDecimalOrNull");
        C19563ae.m10736f(mathContext, "mathContext");
        try {
            if (C19768n.f60406a.matches(toBigDecimalOrNull)) {
                return new BigDecimal(toBigDecimalOrNull, mathContext);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
