package org.jsoup.p588a;

import com.one.cucumber.widget.component.VideoTagView;
import com.tomatolive.library.utils.ConstantUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;
import org.jsoup.helper.C21220c;

/* renamed from: org.jsoup.a.c */
/* loaded from: classes.dex */
public final class C21201c {

    /* renamed from: a */
    static final String[] f65806a = {"", ConstantUtils.PLACEHOLDER_STR_ONE, ConstantUtils.PLACEHOLDER_STR_TWO, "   ", "    ", "     ", "      ", "       ", "        ", "         ", VideoTagView.f37751a, VideoTagView.f37752b, "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* renamed from: b */
    private static final Stack<StringBuilder> f65807b = new Stack<>();

    /* renamed from: c */
    private static final int f65808c = 8192;

    /* renamed from: d */
    private static final int f65809d = 8;

    /* renamed from: b */
    public static boolean m2517b(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13;
    }

    /* renamed from: c */
    public static boolean m2514c(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13 || i == 160;
    }

    /* renamed from: d */
    public static boolean m2512d(int i) {
        return i == 8203 || i == 173;
    }

    /* renamed from: a */
    public static String m2520a(Collection collection, String str) {
        return m2519a(collection.iterator(), str);
    }

    /* renamed from: a */
    public static String m2519a(Iterator it2, String str) {
        if (!it2.hasNext()) {
            return "";
        }
        String obj = it2.next().toString();
        if (!it2.hasNext()) {
            return obj;
        }
        StringBuilder a = m2528a();
        a.append(obj);
        while (it2.hasNext()) {
            a.append(str);
            a.append(it2.next());
        }
        return m2523a(a);
    }

    /* renamed from: a */
    public static String m2518a(String[] strArr, String str) {
        return m2520a(Arrays.asList(strArr), str);
    }

    /* renamed from: a */
    public static String m2527a(int i) {
        if (i >= 0) {
            String[] strArr = f65806a;
            if (i < strArr.length) {
                return strArr[i];
            }
            char[] cArr = new char[i];
            for (int i2 = 0; i2 < i; i2++) {
                cArr[i2] = ' ';
            }
            return String.valueOf(cArr);
        }
        throw new IllegalArgumentException("width must be > 0");
    }

    /* renamed from: a */
    public static boolean m2526a(String str) {
        if (!(str == null || str.length() == 0)) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!m2517b(str.codePointAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m2516b(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isDigit(str.codePointAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static String m2513c(String str) {
        StringBuilder a = m2528a();
        m2522a(a, str, false);
        return m2523a(a);
    }

    /* renamed from: a */
    public static void m2522a(StringBuilder sb, String str, boolean z) {
        int length = str.length();
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (m2514c(codePointAt)) {
                if ((!z || z2) && !z3) {
                    sb.append(' ');
                    z3 = true;
                }
            } else if (!m2512d(codePointAt)) {
                sb.appendCodePoint(codePointAt);
                z2 = true;
                z3 = false;
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    public static boolean m2524a(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m2515b(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    /* renamed from: a */
    public static URL m2521a(URL url, String str) throws MalformedURLException {
        if (str.startsWith("?")) {
            str = url.getPath() + str;
        }
        if (str.indexOf(46) == 0 && url.getFile().indexOf(47) != 0) {
            url = new URL(url.getProtocol(), url.getHost(), url.getPort(), "/" + url.getFile());
        }
        return new URL(url, str);
    }

    /* renamed from: a */
    public static String m2525a(String str, String str2) {
        try {
            try {
                return m2521a(new URL(str), str2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(str2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return "";
        }
    }

    /* renamed from: a */
    public static StringBuilder m2528a() {
        StringBuilder sb;
        synchronized (f65807b) {
            if (f65807b.empty()) {
                sb = new StringBuilder(8192);
            } else {
                sb = f65807b.pop();
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static String m2523a(StringBuilder sb) {
        C21220c.m2337a(sb);
        String sb2 = sb.toString();
        if (sb.length() > 8192) {
            sb = new StringBuilder(8192);
        } else {
            sb.delete(0, sb.length());
        }
        synchronized (f65807b) {
            f65807b.push(sb);
            while (f65807b.size() > 8) {
                f65807b.pop();
            }
        }
        return sb2;
    }
}
