package p067e.p119e.p120a.p121a.p122c;

import android.text.TextUtils;

/* renamed from: e.e.a.a.c.b */
/* loaded from: classes.dex */
public final class C4264b {
    /* renamed from: a */
    public static String m9331a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    /* renamed from: a */
    public static <T> T m9332a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: a */
    public static void m9330a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
