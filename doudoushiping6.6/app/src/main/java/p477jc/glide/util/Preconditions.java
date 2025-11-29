package p477jc.glide.util;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import java.util.Collection;

/* renamed from: jc.glide.util.Preconditions */
/* loaded from: classes.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static void checkArgument(boolean z, @AbstractC0208af String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    @AbstractC0208af
    public static <T> T checkNotNull(@AbstractC0209ag T t) {
        return (T) checkNotNull(t, "Argument must not be null");
    }

    @AbstractC0208af
    public static <T> T checkNotNull(@AbstractC0209ag T t, @AbstractC0208af String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    @AbstractC0208af
    public static String checkNotEmpty(@AbstractC0209ag String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @AbstractC0208af
    public static <T extends Collection<Y>, Y> T checkNotEmpty(@AbstractC0208af T t) {
        if (!t.isEmpty()) {
            return t;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }
}
