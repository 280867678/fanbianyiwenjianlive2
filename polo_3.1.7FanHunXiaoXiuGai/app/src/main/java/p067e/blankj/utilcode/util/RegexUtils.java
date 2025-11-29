package p067e.blankj.utilcode.util;

import android.support.p001v4.util.SimpleArrayMap;
import java.util.regex.Pattern;

/* renamed from: e.b.a.b.l */
/* loaded from: classes.dex */
public final class RegexUtils {
    static {
        new SimpleArrayMap();
    }

    /* renamed from: a */
    public static boolean m10254a(CharSequence charSequence) {
        return m10253a("[a-zA-z]+://[^\\s]*", charSequence);
    }

    /* renamed from: a */
    public static boolean m10253a(String str, CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0 && Pattern.matches(str, charSequence);
    }
}
