package android.support.p025v4.p032e;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* renamed from: android.support.v4.e.e */
/* loaded from: classes.dex */
public final class TextUtilsCompat {

    /* renamed from: a */
    private static final Locale f2031a = new Locale("", "");

    /* renamed from: a */
    public static int m24330a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
        if (locale == null || locale.equals(f2031a)) {
            return 0;
        }
        String a = ICUCompat.m24348a(locale);
        if (a == null) {
            return m24329b(locale);
        }
        return (a.equalsIgnoreCase("Arab") || a.equalsIgnoreCase("Hebr")) ? 1 : 0;
    }

    /* renamed from: b */
    private static int m24329b(Locale locale) {
        switch (Character.getDirectionality(locale.getDisplayName(locale).charAt(0))) {
            case 1:
            case 2:
                return 1;
            default:
                return 0;
        }
    }
}
