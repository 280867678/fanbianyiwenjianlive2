package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.zw */
/* loaded from: classes5.dex */
public class C2126zw {
    public static Object OooO00o(Object obj, int i) {
        if (obj == null || OooO0OO(obj, i)) {
            return obj;
        }
        OooO0o(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static int OooO0O0(Object obj) {
        if (obj instanceof AbstractC1764pw) {
            return ((AbstractC1764pw) obj).getArity();
        }
        if (obj instanceof AbstractC1618lv) {
            return 0;
        }
        if (obj instanceof AbstractC2015wv) {
            return 1;
        }
        if (obj instanceof AbstractC1227aw) {
            return 2;
        }
        if (obj instanceof AbstractC1264bw) {
            return 3;
        }
        if (obj instanceof AbstractC1301cw) {
            return 4;
        }
        if (obj instanceof AbstractC1337dw) {
            return 5;
        }
        if (obj instanceof AbstractC1374ew) {
            return 6;
        }
        if (obj instanceof AbstractC1409fw) {
            return 7;
        }
        if (obj instanceof AbstractC1444gw) {
            return 8;
        }
        if (obj instanceof AbstractC1478hw) {
            return 9;
        }
        if (obj instanceof AbstractC1654mv) {
            return 10;
        }
        if (obj instanceof AbstractC1690nv) {
            return 11;
        }
        if (obj instanceof AbstractC1727ov) {
            return 12;
        }
        if (obj instanceof AbstractC1763pv) {
            return 13;
        }
        if (obj instanceof AbstractC1798qv) {
            return 14;
        }
        if (obj instanceof AbstractC1834rv) {
            return 15;
        }
        if (obj instanceof AbstractC1871sv) {
            return 16;
        }
        if (obj instanceof AbstractC1906tv) {
            return 17;
        }
        if (obj instanceof AbstractC1942uv) {
            return 18;
        }
        if (obj instanceof AbstractC1979vv) {
            return 19;
        }
        if (obj instanceof AbstractC2052xv) {
            return 20;
        }
        if (obj instanceof AbstractC2089yv) {
            return 21;
        }
        return obj instanceof AbstractC2125zv ? 22 : -1;
    }

    public static boolean OooO0OO(Object obj, int i) {
        return (obj instanceof AbstractC1545js) && OooO0O0(obj) == i;
    }

    public static <T extends Throwable> T OooO0Oo(T t) {
        C1907tw.OooOO0O(t, C2126zw.class.getName());
        return t;
    }

    public static void OooO0o(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        OooO0oO(name + " cannot be cast to " + str);
        throw null;
    }

    public static ClassCastException OooO0o0(ClassCastException classCastException) {
        OooO0Oo(classCastException);
        throw classCastException;
    }

    public static void OooO0oO(String str) {
        OooO0o0(new ClassCastException(str));
        throw null;
    }
}
