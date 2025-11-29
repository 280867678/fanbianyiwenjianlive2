package i.c.i;

import java.util.HashMap;
import java.util.Map;

/* compiled from: MessageFormatter.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    static final char f12751a = '{';

    /* renamed from: b  reason: collision with root package name */
    static final char f12752b = '}';

    /* renamed from: c  reason: collision with root package name */
    static final String f12753c = "{}";

    /* renamed from: d  reason: collision with root package name */
    private static final char f12754d = '\\';

    public static final d a(String str, Object obj) {
        return a(str, new Object[]{obj});
    }

    private static Object[] b(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        return objArr2;
    }

    public static final d a(String str, Object obj, Object obj2) {
        return a(str, new Object[]{obj, obj2});
    }

    static final Throwable a(Object[] objArr) {
        if (!(objArr == null || objArr.length == 0)) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    static final boolean b(String str, int i2) {
        return i2 != 0 && str.charAt(i2 - 1) == '\\';
    }

    public static final d a(String str, Object[] objArr) {
        Throwable a2 = a(objArr);
        if (a2 != null) {
            objArr = b(objArr);
        }
        return a(str, objArr, a2);
    }

    public static final d a(String str, Object[] objArr, Throwable th) {
        if (str == null) {
            return new d(null, objArr, th);
        }
        if (objArr == null) {
            return new d(str);
        }
        StringBuilder sb = new StringBuilder(str.length() + 50);
        int i2 = 0;
        int i3 = 0;
        while (i2 < objArr.length) {
            int indexOf = str.indexOf(f12753c, i3);
            if (indexOf != -1) {
                if (!b(str, indexOf)) {
                    sb.append((CharSequence) str, i3, indexOf);
                    a(sb, objArr[i2], new HashMap());
                } else if (!a(str, indexOf)) {
                    i2--;
                    sb.append((CharSequence) str, i3, indexOf - 1);
                    sb.append(f12751a);
                    i3 = indexOf + 1;
                    i2++;
                } else {
                    sb.append((CharSequence) str, i3, indexOf - 1);
                    a(sb, objArr[i2], new HashMap());
                }
                i3 = indexOf + 2;
                i2++;
            } else if (i3 == 0) {
                return new d(str, objArr, th);
            } else {
                sb.append((CharSequence) str, i3, str.length());
                return new d(sb.toString(), objArr, th);
            }
        }
        sb.append((CharSequence) str, i3, str.length());
        return new d(sb.toString(), objArr, th);
    }

    static final boolean a(String str, int i2) {
        return i2 >= 2 && str.charAt(i2 - 2) == '\\';
    }

    private static void a(StringBuilder sb, Object obj, Map<Object[], Object> map) {
        if (obj == null) {
            sb.append("null");
        } else if (!obj.getClass().isArray()) {
            a(sb, obj);
        } else if (obj instanceof boolean[]) {
            a(sb, (boolean[]) obj);
        } else if (obj instanceof byte[]) {
            a(sb, (byte[]) obj);
        } else if (obj instanceof char[]) {
            a(sb, (char[]) obj);
        } else if (obj instanceof short[]) {
            a(sb, (short[]) obj);
        } else if (obj instanceof int[]) {
            a(sb, (int[]) obj);
        } else if (obj instanceof long[]) {
            a(sb, (long[]) obj);
        } else if (obj instanceof float[]) {
            a(sb, (float[]) obj);
        } else if (obj instanceof double[]) {
            a(sb, (double[]) obj);
        } else {
            a(sb, (Object[]) obj, map);
        }
    }

    private static void a(StringBuilder sb, Object obj) {
        try {
            sb.append(obj.toString());
        } catch (Throwable th) {
            m.a("SLF4J: Failed toString() invocation on an object of type [" + obj.getClass().getName() + "]", th);
            sb.append("[FAILED toString()]");
        }
    }

    private static void a(StringBuilder sb, Object[] objArr, Map<Object[], Object> map) {
        sb.append('[');
        if (!map.containsKey(objArr)) {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                a(sb, objArr[i2], map);
                if (i2 != length - 1) {
                    sb.append(", ");
                }
            }
            map.remove(objArr);
        } else {
            sb.append("...");
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, boolean[] zArr) {
        sb.append('[');
        int length = zArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(zArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, byte[] bArr) {
        sb.append('[');
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append((int) bArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, char[] cArr) {
        sb.append('[');
        int length = cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(cArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, short[] sArr) {
        sb.append('[');
        int length = sArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append((int) sArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, int[] iArr) {
        sb.append('[');
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(iArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, long[] jArr) {
        sb.append('[');
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(jArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, float[] fArr) {
        sb.append('[');
        int length = fArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(fArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void a(StringBuilder sb, double[] dArr) {
        sb.append('[');
        int length = dArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(dArr[i2]);
            if (i2 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }
}
