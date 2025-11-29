package p006b.p028g.p036j;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* renamed from: b.g.j.f */
/* loaded from: classes.dex */
public final class C1055f {

    /* renamed from: a */
    private static final Locale f5631a = new Locale("", "");

    /* renamed from: a */
    private static int m5950a(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return (directionality == 1 || directionality == 2) ? 1 : 0;
    }

    /* renamed from: b */
    public static int m5951b(Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
        if (locale == null || locale.equals(f5631a)) {
            return 0;
        }
        String m5927c = C1043b.m5927c(locale);
        return m5927c == null ? m5950a(locale) : (m5927c.equalsIgnoreCase("Arab") || m5927c.equalsIgnoreCase("Hebr")) ? 1 : 0;
    }
}
