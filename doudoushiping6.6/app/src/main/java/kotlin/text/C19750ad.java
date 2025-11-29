package kotlin.text;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19161aq;
import kotlin.C19167au;
import kotlin.C19173ay;
import kotlin.C19187be;
import kotlin.C19195bk;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\u0002*\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a\u001c\u0010\u0010\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0002*\u00020\u0001H\u0007ø\u0001\u0000\u001a\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000\u001a\u0014\u0010\u0014\u001a\u00020\u0007*\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a\u001c\u0010\u0014\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0007*\u00020\u0001H\u0007ø\u0001\u0000\u001a\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u0007*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000\u001a\u0014\u0010\u0018\u001a\u00020\n*\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001a\u001c\u0010\u0018\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001a\u001a\u0011\u0010\u001b\u001a\u0004\u0018\u00010\n*\u00020\u0001H\u0007ø\u0001\u0000\u001a\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000\u001a\u0014\u0010\u001c\u001a\u00020\r*\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a\u001c\u0010\u001c\u001a\u00020\r*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001e\u001a\u0011\u0010\u001f\u001a\u0004\u0018\u00010\r*\u00020\u0001H\u0007ø\u0001\u0000\u001a\u0019\u0010\u001f\u001a\u0004\u0018\u00010\r*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m10020e = {"toString", "", "Lkotlin/UByte;", "radix", "", "toString-LxnNnR4", "(BI)Ljava/lang/String;", "Lkotlin/UInt;", "toString-V7xB4Y4", "(II)Ljava/lang/String;", "Lkotlin/ULong;", "toString-JSWoG40", "(JI)Ljava/lang/String;", "Lkotlin/UShort;", "toString-olVBNx4", "(SI)Ljava/lang/String;", "toUByte", "(Ljava/lang/String;)B", "(Ljava/lang/String;I)B", "toUByteOrNull", "toUInt", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "toUIntOrNull", "toULong", "(Ljava/lang/String;)J", "(Ljava/lang/String;I)J", "toULongOrNull", "toUShort", "(Ljava/lang/String;)S", "(Ljava/lang/String;I)S", "toUShortOrNull", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "UStringsKt")
/* renamed from: kotlin.text.ad */
/* loaded from: classes.dex */
public final class C19750ad {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final String m10004a(byte b, int i) {
        String num = Integer.toString(b & 255, C19746a.m9982a(i));
        C19563ae.m10749b(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        return num;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final String m9999a(short s, int i) {
        String num = Integer.toString(s & 65535, C19746a.m9982a(i));
        C19563ae.m10749b(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        return num;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final String m10003a(int i, int i2) {
        String l = Long.toString(i & 4294967295L, C19746a.m9982a(i2));
        C19563ae.m10749b(l, "java.lang.Long.toString(this, checkRadix(radix))");
        return l;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final String m10002a(long j, int i) {
        return C19195bk.m14082a(j, C19746a.m9982a(i));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final byte m10001a(@AbstractC21186d String toUByte) {
        C19563ae.m10736f(toUByte, "$this$toUByte");
        C19161aq e = m9992e(toUByte);
        if (e != null) {
            return e.m14441b();
        }
        C19769o.m9816j(toUByte);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final byte m10000a(@AbstractC21186d String toUByte, int i) {
        C19563ae.m10736f(toUByte, "$this$toUByte");
        C19161aq e = m9991e(toUByte, i);
        if (e != null) {
            return e.m14441b();
        }
        C19769o.m9816j(toUByte);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: b */
    public static final short m9998b(@AbstractC21186d String toUShort) {
        C19563ae.m10736f(toUShort, "$this$toUShort");
        C19187be f = m9990f(toUShort);
        if (f != null) {
            return f.m14155b();
        }
        C19769o.m9816j(toUShort);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: b */
    public static final short m9997b(@AbstractC21186d String toUShort, int i) {
        C19563ae.m10736f(toUShort, "$this$toUShort");
        C19187be f = m9989f(toUShort, i);
        if (f != null) {
            return f.m14155b();
        }
        C19769o.m9816j(toUShort);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: c */
    public static final int m9996c(@AbstractC21186d String toUInt) {
        C19563ae.m10736f(toUInt, "$this$toUInt");
        C19167au g = m9988g(toUInt);
        if (g != null) {
            return g.m14365b();
        }
        C19769o.m9816j(toUInt);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: c */
    public static final int m9995c(@AbstractC21186d String toUInt, int i) {
        C19563ae.m10736f(toUInt, "$this$toUInt");
        C19167au g = m9987g(toUInt, i);
        if (g != null) {
            return g.m14365b();
        }
        C19769o.m9816j(toUInt);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: d */
    public static final long m9994d(@AbstractC21186d String toULong) {
        C19563ae.m10736f(toULong, "$this$toULong");
        C19173ay h = m9986h(toULong);
        if (h != null) {
            return h.m14285b();
        }
        C19769o.m9816j(toULong);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: d */
    public static final long m9993d(@AbstractC21186d String toULong, int i) {
        C19563ae.m10736f(toULong, "$this$toULong");
        C19173ay h = m9985h(toULong, i);
        if (h != null) {
            return h.m14285b();
        }
        C19769o.m9816j(toULong);
        throw null;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: e */
    public static final C19161aq m9992e(@AbstractC21186d String toUByteOrNull) {
        C19563ae.m10736f(toUByteOrNull, "$this$toUByteOrNull");
        return m9991e(toUByteOrNull, 10);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: e */
    public static final C19161aq m9991e(@AbstractC21186d String toUByteOrNull, int i) {
        C19563ae.m10736f(toUByteOrNull, "$this$toUByteOrNull");
        C19167au g = m9987g(toUByteOrNull, i);
        if (g == null) {
            return null;
        }
        int b = g.m14365b();
        if (C19195bk.m14084a(b, C19167au.m14364b(255)) > 0) {
            return null;
        }
        return C19161aq.m14435c(C19161aq.m14440b((byte) b));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: f */
    public static final C19187be m9990f(@AbstractC21186d String toUShortOrNull) {
        C19563ae.m10736f(toUShortOrNull, "$this$toUShortOrNull");
        return m9989f(toUShortOrNull, 10);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: f */
    public static final C19187be m9989f(@AbstractC21186d String toUShortOrNull, int i) {
        C19563ae.m10736f(toUShortOrNull, "$this$toUShortOrNull");
        C19167au g = m9987g(toUShortOrNull, i);
        if (g == null) {
            return null;
        }
        int b = g.m14365b();
        if (C19195bk.m14084a(b, C19167au.m14364b(65535)) > 0) {
            return null;
        }
        return C19187be.m14149c(C19187be.m14154b((short) b));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: g */
    public static final C19167au m9988g(@AbstractC21186d String toUIntOrNull) {
        C19563ae.m10736f(toUIntOrNull, "$this$toUIntOrNull");
        return m9987g(toUIntOrNull, 10);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: g */
    public static final C19167au m9987g(@AbstractC21186d String toUIntOrNull, int i) {
        C19563ae.m10736f(toUIntOrNull, "$this$toUIntOrNull");
        C19746a.m9982a(i);
        int length = toUIntOrNull.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char charAt = toUIntOrNull.charAt(0);
        int i3 = 1;
        if (charAt >= '0') {
            i3 = 0;
        } else if (length == 1 || charAt != '+') {
            return null;
        }
        int b = C19167au.m14364b(i);
        int b2 = C19195bk.m14079b(-1, b);
        while (i3 < length) {
            int a = C19746a.m9983a(toUIntOrNull.charAt(i3), i);
            if (a < 0 || C19195bk.m14084a(i2, b2) > 0) {
                return null;
            }
            int b3 = C19167au.m14364b(i2 * b);
            int b4 = C19167au.m14364b(C19167au.m14364b(a) + b3);
            if (C19195bk.m14084a(b4, b3) < 0) {
                return null;
            }
            i3++;
            i2 = b4;
        }
        return C19167au.m14359c(i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: h */
    public static final C19173ay m9986h(@AbstractC21186d String toULongOrNull) {
        C19563ae.m10736f(toULongOrNull, "$this$toULongOrNull");
        return m9985h(toULongOrNull, 10);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19432i
    /* renamed from: h */
    public static final C19173ay m9985h(@AbstractC21186d String toULongOrNull, int i) {
        C19563ae.m10736f(toULongOrNull, "$this$toULongOrNull");
        C19746a.m9982a(i);
        int length = toULongOrNull.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char charAt = toULongOrNull.charAt(0);
        if (charAt < '0') {
            if (length == 1 || charAt != '+') {
                return null;
            }
            i2 = 1;
        }
        long b = C19167au.m14364b(i) & 4294967295L;
        long b2 = C19195bk.m14077b(-1L, C19173ay.m14284b(b));
        long j = 0;
        while (i2 < length) {
            int a = C19746a.m9983a(toULongOrNull.charAt(i2), i);
            if (a < 0 || C19195bk.m14081a(j, b2) > 0) {
                return null;
            }
            long b3 = C19173ay.m14284b(j * C19173ay.m14284b(b));
            long b4 = C19173ay.m14284b(C19173ay.m14284b(C19167au.m14364b(a) & 4294967295L) + b3);
            if (C19195bk.m14081a(b4, b3) < 0) {
                return null;
            }
            i2++;
            j = b4;
        }
        return C19173ay.m14279c(j);
    }
}
