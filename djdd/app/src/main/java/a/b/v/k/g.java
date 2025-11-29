package a.b.v.k;

import a.b.a.g0;
import a.b.a.h0;
import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* compiled from: TextUtilsCompat.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Locale f554a = new Locale("", "");

    /* renamed from: b  reason: collision with root package name */
    private static final String f555b = "Arab";

    /* renamed from: c  reason: collision with root package name */
    private static final String f556c = "Hebr";

    private g() {
    }

    @g0
    public static String a(@g0 String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.htmlEncode(str);
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\"') {
                sb.append("&quot;");
            } else if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else if (charAt != '\'') {
                sb.append(charAt);
            } else {
                sb.append("&#39;");
            }
        }
        return sb.toString();
    }

    public static int b(@h0 Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
        if (locale == null || locale.equals(f554a)) {
            return 0;
        }
        String b2 = c.b(locale);
        if (b2 == null) {
            return a(locale);
        }
        return (b2.equalsIgnoreCase(f555b) || b2.equalsIgnoreCase(f556c)) ? 1 : 0;
    }

    private static int a(@g0 Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return (directionality == 1 || directionality == 2) ? 1 : 0;
    }
}
