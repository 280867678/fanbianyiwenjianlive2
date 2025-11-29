package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: ConfigurationCompat.java */
/* loaded from: classes.dex */
public final class c {
    private c() {
    }

    @NonNull
    public static f a(@NonNull Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? f.a(configuration.getLocales()) : f.a(configuration.locale);
    }
}
