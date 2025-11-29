package androidx.core.p030os;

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
    public static LocaleListCompat m35525a(@NonNull Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? LocaleListCompat.m35518a(configuration.getLocales()) : LocaleListCompat.m35513a(configuration.locale);
    }
}
