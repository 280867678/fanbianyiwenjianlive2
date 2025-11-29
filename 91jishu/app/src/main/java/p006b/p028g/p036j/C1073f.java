package p006b.p028g.p036j;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* renamed from: b.g.j.f */
/* loaded from: classes.dex */
public final class C1073f {

    /* renamed from: a */
    private static final Locale f5637a = new Locale("", "");

    /* renamed from: a */
    private static int m21860a(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return (directionality == 1 || directionality == 2) ? 1 : 0;
    }

    /* renamed from: b */
    public static int m21859b(Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
        if (locale == null || locale.equals(f5637a)) {
            return 0;
        }
        String m21878c = C1061b.m21878c(locale);
        return m21878c == null ? m21860a(locale) : (m21878c.equalsIgnoreCase("Arab") || m21878c.equalsIgnoreCase("Hebr")) ? 1 : 0;
    }
}
