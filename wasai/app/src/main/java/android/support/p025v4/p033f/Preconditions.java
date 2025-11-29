package android.support.p025v4.p033f;

/* renamed from: android.support.v4.f.l */
/* loaded from: classes.dex */
public class Preconditions {
    /* renamed from: a */
    public static <T> T m24265a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    public static <T> T m24264a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: a */
    public static int m24266a(int i) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException();
    }
}
