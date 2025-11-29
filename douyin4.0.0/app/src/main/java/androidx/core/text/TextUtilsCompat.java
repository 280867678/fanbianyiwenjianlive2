package androidx.core.text;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;

/* renamed from: androidx.core.text.g */
/* loaded from: classes.dex */
public final class TextUtilsCompat {

    /* renamed from: a */
    private static final Locale f5104a = new Locale("", "");

    /* renamed from: b */
    private static final String f5105b = "Arab";

    /* renamed from: c */
    private static final String f5106c = "Hebr";

    @NonNull
    /* renamed from: a */
    public static String m39147a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.htmlEncode(str);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                sb.append("&quot;");
            } else if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt != '>') {
                switch (charAt) {
                    case '&':
                        sb.append("&amp;");
                        continue;
                    case '\'':
                        sb.append("&#39;");
                        continue;
                    default:
                        sb.append(charAt);
                        continue;
                }
            } else {
                sb.append("&gt;");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static int m39146a(@Nullable Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
        if (locale == null || locale.equals(f5104a)) {
            return 0;
        }
        String a = ICUCompat.m39173a(locale);
        if (a == null) {
            return m39145b(locale);
        }
        return (a.equalsIgnoreCase(f5105b) || a.equalsIgnoreCase(f5106c)) ? 1 : 0;
    }

    /* renamed from: b */
    private static int m39145b(@NonNull Locale locale) {
        switch (Character.getDirectionality(locale.getDisplayName(locale).charAt(0))) {
            case 1:
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    private TextUtilsCompat() {
    }
}
