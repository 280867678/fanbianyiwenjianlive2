package org.slf4j.helpers;

import com.amazonaws.services.p092s3.internal.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: org.slf4j.helpers.d */
/* loaded from: classes.dex */
public final class C21543d {

    /* renamed from: a */
    static final char f66732a = '{';

    /* renamed from: b */
    static final char f66733b = '}';

    /* renamed from: c */
    static final String f66734c = "{}";

    /* renamed from: d */
    private static final char f66735d = '\\';

    /* renamed from: a */
    public static final C21542c m1060a(String str, Object obj) {
        return m1058a(str, new Object[]{obj});
    }

    /* renamed from: a */
    public static final C21542c m1059a(String str, Object obj, Object obj2) {
        return m1058a(str, new Object[]{obj, obj2});
    }

    /* renamed from: a */
    static final Throwable m1045a(Object[] objArr) {
        if (!(objArr == null || objArr.length == 0)) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final C21542c m1058a(String str, Object[] objArr) {
        Throwable a = m1045a(objArr);
        if (a != null) {
            objArr = m1043b(objArr);
        }
        return m1057a(str, objArr, a);
    }

    /* renamed from: b */
    private static Object[] m1043b(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        return objArr2;
    }

    /* renamed from: a */
    public static final C21542c m1057a(String str, Object[] objArr, Throwable th) {
        int i;
        if (str == null) {
            return new C21542c(null, objArr, th);
        }
        if (objArr == null) {
            return new C21542c(str);
        }
        StringBuilder sb = new StringBuilder(str.length() + 50);
        int i2 = 0;
        int i3 = 0;
        while (i2 < objArr.length) {
            int indexOf = str.indexOf(f66734c, i3);
            if (indexOf != -1) {
                if (!m1061a(str, indexOf)) {
                    sb.append((CharSequence) str, i3, indexOf);
                    m1055a(sb, objArr[i2], new HashMap());
                } else if (!m1044b(str, indexOf)) {
                    i2--;
                    sb.append((CharSequence) str, i3, indexOf - 1);
                    sb.append(f66732a);
                    i = indexOf + 1;
                    i3 = i;
                    i2++;
                } else {
                    sb.append((CharSequence) str, i3, indexOf - 1);
                    m1055a(sb, objArr[i2], new HashMap());
                }
                i = indexOf + 2;
                i3 = i;
                i2++;
            } else if (i3 == 0) {
                return new C21542c(str, objArr, th);
            } else {
                sb.append((CharSequence) str, i3, str.length());
                return new C21542c(sb.toString(), objArr, th);
            }
        }
        sb.append((CharSequence) str, i3, str.length());
        return new C21542c(sb.toString(), objArr, th);
    }

    /* renamed from: a */
    static final boolean m1061a(String str, int i) {
        return i != 0 && str.charAt(i - 1) == '\\';
    }

    /* renamed from: b */
    static final boolean m1044b(String str, int i) {
        return i >= 2 && str.charAt(i - 2) == '\\';
    }

    /* renamed from: a */
    private static void m1055a(StringBuilder sb, Object obj, Map<Object[], Object> map) {
        if (obj == null) {
            sb.append(Constants.f8361n);
        } else if (!obj.getClass().isArray()) {
            m1056a(sb, obj);
        } else if (obj instanceof boolean[]) {
            m1046a(sb, (boolean[]) obj);
        } else if (obj instanceof byte[]) {
            m1054a(sb, (byte[]) obj);
        } else if (obj instanceof char[]) {
            m1053a(sb, (char[]) obj);
        } else if (obj instanceof short[]) {
            m1047a(sb, (short[]) obj);
        } else if (obj instanceof int[]) {
            m1050a(sb, (int[]) obj);
        } else if (obj instanceof long[]) {
            m1049a(sb, (long[]) obj);
        } else if (obj instanceof float[]) {
            m1051a(sb, (float[]) obj);
        } else if (obj instanceof double[]) {
            m1052a(sb, (double[]) obj);
        } else {
            m1048a(sb, (Object[]) obj, map);
        }
    }

    /* renamed from: a */
    private static void m1056a(StringBuilder sb, Object obj) {
        try {
            sb.append(obj.toString());
        } catch (Throwable th) {
            C21548i.m1022a("SLF4J: Failed toString() invocation on an object of type [" + obj.getClass().getName() + "]", th);
            sb.append("[FAILED toString()]");
        }
    }

    /* renamed from: a */
    private static void m1048a(StringBuilder sb, Object[] objArr, Map<Object[], Object> map) {
        sb.append('[');
        if (!map.containsKey(objArr)) {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                m1055a(sb, objArr[i], map);
                if (i != length - 1) {
                    sb.append(", ");
                }
            }
            map.remove(objArr);
        } else {
            sb.append("...");
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1046a(StringBuilder sb, boolean[] zArr) {
        sb.append('[');
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(zArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1054a(StringBuilder sb, byte[] bArr) {
        sb.append('[');
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            sb.append((int) bArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1053a(StringBuilder sb, char[] cArr) {
        sb.append('[');
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(cArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1047a(StringBuilder sb, short[] sArr) {
        sb.append('[');
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            sb.append((int) sArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1050a(StringBuilder sb, int[] iArr) {
        sb.append('[');
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(iArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1049a(StringBuilder sb, long[] jArr) {
        sb.append('[');
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(jArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1051a(StringBuilder sb, float[] fArr) {
        sb.append('[');
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(fArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* renamed from: a */
    private static void m1052a(StringBuilder sb, double[] dArr) {
        sb.append('[');
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(dArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }
}
