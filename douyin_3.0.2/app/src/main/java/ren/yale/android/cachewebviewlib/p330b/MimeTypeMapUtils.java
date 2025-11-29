package ren.yale.android.cachewebviewlib.p330b;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;

/* renamed from: ren.yale.android.cachewebviewlib.b.d */
/* loaded from: classes2.dex */
public class MimeTypeMapUtils {
    /* renamed from: a */
    public static String m558a(String str) {
        int lastIndexOf;
        String lowerCase = str.toLowerCase();
        if (TextUtils.isEmpty(lowerCase)) {
            return "";
        }
        int lastIndexOf2 = lowerCase.lastIndexOf(35);
        if (lastIndexOf2 > 0) {
            lowerCase = lowerCase.substring(0, lastIndexOf2);
        }
        int lastIndexOf3 = lowerCase.lastIndexOf(63);
        if (lastIndexOf3 > 0) {
            lowerCase = lowerCase.substring(0, lastIndexOf3);
        }
        int lastIndexOf4 = lowerCase.lastIndexOf(47);
        if (lastIndexOf4 >= 0) {
            lowerCase = lowerCase.substring(lastIndexOf4 + 1);
        }
        return (lowerCase.isEmpty() || (lastIndexOf = lowerCase.lastIndexOf(46)) < 0) ? "" : lowerCase.substring(lastIndexOf + 1);
    }

    /* renamed from: b */
    public static String m557b(String str) {
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(m558a(str));
    }

    /* renamed from: c */
    public static String m556c(String str) {
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
    }
}
