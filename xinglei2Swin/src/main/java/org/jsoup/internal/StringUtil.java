package org.jsoup.internal;

import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;
import org.jsoup.helper.Validate;

public final class StringUtil {
    private static final int MaxCachedBuilderSize = 8192;
    private static final int MaxIdleBuilders = 8;
    private static final Stack<StringBuilder> builders = new Stack();
    static final String[] padding = new String[]{"", ConstantUtils.PLACEHOLDER_STR_ONE, ConstantUtils.PLACEHOLDER_STR_TWO, "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    public static boolean isActuallyWhitespace(int i) {
        if (!(i == 32 || i == 9 || i == 10 || i == 12 || i == 13)) {
            if (i != ErrorCode.STARTDOWNLOAD_1) {
                return false;
            }
        }
        return true;
    }

    public static boolean isInvisibleChar(int i) {
        if (i != 8203) {
            if (i != ErrorCode.NEEDDOWNLOAD_FALSE_3) {
                return false;
            }
        }
        return true;
    }

    public static boolean isWhitespace(int i) {
        if (!(i == 32 || i == 9 || i == 10 || i == 12)) {
            if (i != 13) {
                return false;
            }
        }
        return true;
    }

    public static String join(Collection collection, String str) {
        return join(collection.iterator(), str);
    }

    public static String join(Iterator it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String obj = it.next().toString();
        if (!it.hasNext()) {
            return obj;
        }
        StringBuilder borrowBuilder = borrowBuilder();
        borrowBuilder.append(obj);
        while (it.hasNext()) {
            borrowBuilder.append(str);
            borrowBuilder.append(it.next());
        }
        return releaseBuilder(borrowBuilder);
    }

    public static String join(String[] strArr, String str) {
        return join(Arrays.asList(strArr), str);
    }

    public static String padding(int i) {
        if (i >= 0) {
            String[] strArr = padding;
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

    public static boolean isBlank(String str) {
        if (str != null) {
            if (str.length() != 0) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    if (!isWhitespace(str.codePointAt(i))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean isNumeric(String str) {
        if (str != null) {
            if (str.length() != 0) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    if (!Character.isDigit(str.codePointAt(i))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static String normaliseWhitespace(String str) {
        StringBuilder borrowBuilder = borrowBuilder();
        appendNormalisedWhitespace(borrowBuilder, str, false);
        return releaseBuilder(borrowBuilder);
    }

    public static void appendNormalisedWhitespace(StringBuilder stringBuilder, String str, boolean z) {
        int length = str.length();
        int i = 0;
        Object obj = null;
        Object obj2 = null;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (isActuallyWhitespace(codePointAt)) {
                if (!z || r3 != null) {
                    if (obj2 == null) {
                        stringBuilder.append(' ');
                        obj2 = 1;
                    }
                }
            } else if (!isInvisibleChar(codePointAt)) {
                stringBuilder.appendCodePoint(codePointAt);
                obj = 1;
                obj2 = null;
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static boolean in(String str, String... strArr) {
        for (String equals : strArr) {
            if (equals.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean inSorted(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= null ? true : null;
    }

    public static URL resolve(URL url, String str) throws MalformedURLException {
        if (str.startsWith("?")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(url.getPath());
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        if (str.indexOf(46) == 0 && url.getFile().indexOf(47) != 0) {
            String protocol = url.getProtocol();
            String host = url.getHost();
            int port = url.getPort();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("/");
            stringBuilder2.append(url.getFile());
            url = new URL(protocol, host, port, stringBuilder2.toString());
        }
        return new URL(url, str);
    }

    public static java.lang.String resolve(java.lang.String r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.net.URL;	 Catch:{ MalformedURLException -> 0x000e }
        r0.<init>(r1);	 Catch:{ MalformedURLException -> 0x000e }
        r1 = resolve(r0, r2);	 Catch:{ MalformedURLException -> 0x0018 }
        r1 = r1.toExternalForm();	 Catch:{ MalformedURLException -> 0x0018 }
        return r1;	 Catch:{ MalformedURLException -> 0x0018 }
    L_0x000e:
        r1 = new java.net.URL;	 Catch:{ MalformedURLException -> 0x0018 }
        r1.<init>(r2);	 Catch:{ MalformedURLException -> 0x0018 }
        r1 = r1.toExternalForm();	 Catch:{ MalformedURLException -> 0x0018 }
        return r1;
    L_0x0018:
        r1 = "";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.internal.StringUtil.resolve(java.lang.String, java.lang.String):java.lang.String");
    }

    public static StringBuilder borrowBuilder() {
        StringBuilder stringBuilder;
        synchronized (builders) {
            if (builders.empty()) {
                stringBuilder = new StringBuilder(8192);
            } else {
                stringBuilder = (StringBuilder) builders.pop();
            }
        }
        return stringBuilder;
    }

    public static String releaseBuilder(StringBuilder stringBuilder) {
        Validate.notNull(stringBuilder);
        String stringBuilder2 = stringBuilder.toString();
        if (stringBuilder.length() > 8192) {
            stringBuilder = new StringBuilder(8192);
        } else {
            stringBuilder.delete(0, stringBuilder.length());
        }
        synchronized (builders) {
            builders.push(stringBuilder);
            while (builders.size() > 8) {
                builders.pop();
            }
        }
        return stringBuilder2;
    }
}
