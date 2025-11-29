package f.b.c;

import java.util.Locale;

/* compiled from: StringUtils.java */
/* loaded from: classes.dex */
public class d {
    public static boolean a(String str) {
        int length;
        if (!(str == null || (length = str.length()) == 0)) {
            for (int i2 = 0; i2 < length; i2++) {
                if (!Character.isWhitespace(str.charAt(i2))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean b(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean c(String str) {
        return !a(str);
    }

    public static String b(String str, String str2) {
        if (a(str) || a(str2)) {
            return null;
        }
        return (str.trim() + "$" + str2.trim()).toLowerCase(Locale.US);
    }

    public static String[] c(String str, String str2) {
        if (str == null) {
            return null;
        }
        return a(str2) ? new String[]{str2} : str.split(str2);
    }

    public static String a(String str, String str2) {
        if (a(str) || a(str2)) {
            return null;
        }
        return str.trim() + "$" + str2.trim();
    }

    public static String a(String str, String... strArr) {
        if (a(str) || strArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.trim());
        if (strArr.length > 0) {
            for (String str2 : strArr) {
                if (c(str2)) {
                    sb.append("$");
                    sb.append(str2.trim());
                }
            }
        }
        return sb.toString().toLowerCase(Locale.US);
    }
}
