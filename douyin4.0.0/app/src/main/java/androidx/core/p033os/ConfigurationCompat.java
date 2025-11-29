package androidx.core.p033os;

import android.content.res.Configuration;
import android.os.Build;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.os.c */
/* loaded from: classes.dex */
public final class ConfigurationCompat {
    private ConfigurationCompat() {
    }

    @NonNull
    /* renamed from: a */
    public static LocaleListCompat m39297a(@NonNull Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? LocaleListCompat.m39290a(configuration.getLocales()) : LocaleListCompat.m39285a(configuration.locale);
    }
}
