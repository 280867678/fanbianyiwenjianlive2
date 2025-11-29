package com.google.android.exoplayer2.util;

import com.bumptech.glide.load.engine.GlideException;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class y80 {
    public static final String[] OooO00o = {"", " ", GlideException.IndentedAppendable.INDENT, "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};
    public static final ThreadLocal<StringBuilder> OooO0O0 = new OooO00o();

    /* loaded from: classes6.dex */
    public class OooO00o extends ThreadLocal<StringBuilder> {
        /* renamed from: OooO00o */
        public StringBuilder initialValue() {
            return new StringBuilder(8192);
        }
    }

    public static String OooO(Iterator it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String obj = it.next().toString();
        if (!it.hasNext()) {
            return obj;
        }
        StringBuilder sb = new StringBuilder(64);
        sb.append(obj);
        while (it.hasNext()) {
            sb.append(str);
            sb.append(it.next());
        }
        return sb.toString();
    }

    public static void OooO00o(StringBuilder sb, String str, boolean z) {
        int length = str.length();
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (!OooO0Oo(codePointAt)) {
                sb.appendCodePoint(codePointAt);
                z2 = true;
                z3 = false;
            } else if ((!z || z2) && !z3) {
                sb.append(WebvttCueParser.CHAR_SPACE);
                z3 = true;
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static boolean OooO0O0(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean OooO0OO(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean OooO0Oo(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13 || i == 160;
    }

    public static boolean OooO0o(String str) {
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

    public static boolean OooO0o0(String str) {
        if (!(str == null || str.length() == 0)) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!OooO0oO(str.codePointAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean OooO0oO(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13;
    }

    public static String OooO0oo(Collection collection, String str) {
        return OooO(collection.iterator(), str);
    }

    public static String OooOO0(int i) {
        if (i >= 0) {
            String[] strArr = OooO00o;
            if (i < strArr.length) {
                return strArr[i];
            }
            char[] cArr = new char[i];
            for (int i2 = 0; i2 < i; i2++) {
                cArr[i2] = WebvttCueParser.CHAR_SPACE;
            }
            return String.valueOf(cArr);
        }
        throw new IllegalArgumentException("width must be > 0");
    }

    public static String OooOO0O(String str, String str2) {
        try {
            try {
                return OooOO0o(new URL(str), str2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(str2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return "";
        }
    }

    public static URL OooOO0o(URL url, String str) throws MalformedURLException {
        if (str.startsWith("?")) {
            str = url.getPath() + str;
        }
        if (str.indexOf(46) == 0 && url.getFile().indexOf(47) != 0) {
            url = new URL(url.getProtocol(), url.getHost(), url.getPort(), "/" + url.getFile());
        }
        return new URL(url, str);
    }

    public static StringBuilder OooOOO0() {
        StringBuilder sb = OooO0O0.get();
        if (sb.length() > 8192) {
            StringBuilder sb2 = new StringBuilder(8192);
            OooO0O0.set(sb2);
            return sb2;
        }
        sb.delete(0, sb.length());
        return sb;
    }
}
