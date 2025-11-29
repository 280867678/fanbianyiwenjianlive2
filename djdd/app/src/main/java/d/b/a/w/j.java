package d.b.a.w;

import a.b.a.g0;
import a.b.a.h0;
import android.text.TextUtils;
import java.util.Collection;

/* compiled from: Preconditions.java */
/* loaded from: classes.dex */
public final class j {
    private j() {
    }

    public static void a(boolean z, @g0 String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    @g0
    public static <T> T a(@h0 T t) {
        return (T) a(t, "Argument must not be null");
    }

    @g0
    public static <T> T a(@h0 T t, @g0 String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    @g0
    public static String a(@h0 String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @g0
    public static <T extends Collection<Y>, Y> T a(@g0 T t) {
        if (!t.isEmpty()) {
            return t;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }
}
