package p067e.p068a.p097w;

import java.nio.charset.Charset;
import java.util.Locale;

/* renamed from: e.a.w.m */
/* loaded from: classes.dex */
public class StringUtils {

    /* renamed from: a */
    public static final Charset f12095a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static String m10466a(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? "" : str.toLowerCase(Locale.ENGLISH);
    }

    /* renamed from: b */
    public static String m10465b(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? "" : str.toUpperCase(Locale.ENGLISH);
    }
}
