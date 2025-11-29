package org.eclipse.jetty.util;

import com.fasterxml.jackson.core.C4781d;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.text.C19749ac;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.u */
/* loaded from: classes.dex */
public class C20975u {

    /* renamed from: a */
    public static final String f65392a = "0.0.0.0";

    /* renamed from: b */
    public static final String f65393b = "\r\n";

    /* renamed from: e */
    public static final String f65396e = "UTF-8";

    /* renamed from: f */
    public static final String f65397f = "UTF8";

    /* renamed from: g */
    public static final String f65398g = "UTF-16";

    /* renamed from: j */
    private static final AbstractC20904e f65401j = C20902d.m3444a(C20975u.class);

    /* renamed from: c */
    public static final String f65394c = System.getProperty("line.separator", "\n");

    /* renamed from: h */
    public static final Charset f65399h = Charset.forName("UTF-8");

    /* renamed from: d */
    public static final String f65395d = "ISO-8859-1";

    /* renamed from: i */
    public static final Charset f65400i = Charset.forName(f65395d);

    /* renamed from: k */
    private static char[] f65402k = {0, 1, 2, 3, 4, 5, 6, 7, '\b', '\t', '\n', 11, '\f', '\r', 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, ' ', '!', C19749ac.f60351a, '#', C19749ac.f60352b, '%', C19749ac.f60353c, '\'', '(', ')', '*', '+', ',', '-', '.', C4781d.f14060a, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', C19749ac.f60354d, '=', C19749ac.f60355e, '?', '@', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '[', '\\', ']', '^', '_', '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~', 127};

    /* renamed from: c */
    public static String m2959c(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static String m2973a(String str) {
        int i;
        char[] cArr;
        char c;
        int length = str.length();
        while (true) {
            i = length - 1;
            if (length <= 0) {
                cArr = null;
                break;
            }
            char charAt = str.charAt(i);
            if (charAt <= 127 && charAt != (c = f65402k[charAt])) {
                cArr = str.toCharArray();
                cArr[i] = c;
                break;
            }
            length = i;
        }
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            if (cArr[i2] <= 127) {
                cArr[i2] = f65402k[cArr[i2]];
            }
            i = i2;
        }
        return cArr == null ? str : new String(cArr);
    }

    /* renamed from: a */
    public static boolean m2972a(String str, String str2) {
        if (str2 == null) {
            return true;
        }
        if (str == null || str.length() < str2.length()) {
            return false;
        }
        for (int i = 0; i < str2.length(); i++) {
            char charAt = str.charAt(i);
            char charAt2 = str2.charAt(i);
            if (charAt != charAt2) {
                if (charAt <= 127) {
                    charAt = f65402k[charAt];
                }
                if (charAt2 <= 127) {
                    charAt2 = f65402k[charAt2];
                }
                if (charAt != charAt2) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m2961b(String str, String str2) {
        int length;
        if (str2 == null) {
            return true;
        }
        if (str == null || (r2 = str.length()) < (length = str2.length())) {
            return false;
        }
        while (true) {
            int i = length - 1;
            if (length <= 0) {
                return true;
            }
            int length2 = length2 - 1;
            char charAt = str.charAt(length2);
            char charAt2 = str2.charAt(i);
            if (charAt != charAt2) {
                if (charAt <= 127) {
                    charAt = f65402k[charAt];
                }
                if (charAt2 <= 127) {
                    charAt2 = f65402k[charAt2];
                }
                if (charAt != charAt2) {
                    return false;
                }
            }
            length = i;
        }
    }

    /* renamed from: c */
    public static int m2958c(String str, String str2) {
        for (int i = 0; i < str.length(); i++) {
            if (str2.indexOf(str.charAt(i)) >= 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String m2971a(String str, String str2, String str3) {
        int i = 0;
        int indexOf = str.indexOf(str2, 0);
        if (indexOf == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() + str3.length());
        do {
            sb.append(str.substring(i, indexOf));
            sb.append(str3);
            i = str2.length() + indexOf;
            indexOf = str.indexOf(str2, i);
        } while (indexOf != -1);
        if (i < str.length()) {
            sb.append(str.substring(i, str.length()));
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m2962b(String str) {
        return C20966r.m3007c(str);
    }

    /* renamed from: a */
    public static void m2966a(StringBuilder sb, String str, int i, int i2) {
        synchronized (sb) {
            int i3 = i2 + i;
            while (i < i3) {
                if (i >= str.length()) {
                    break;
                }
                sb.append(str.charAt(i));
                i++;
            }
        }
    }

    /* renamed from: a */
    public static void m2968a(StringBuilder sb, byte b, int i) {
        int i2 = b & 255;
        int i3 = ((i2 / i) % i) + 48;
        if (i3 > 57) {
            i3 = ((i3 - 48) - 10) + 97;
        }
        sb.append((char) i3);
        int i4 = (i2 % i) + 48;
        if (i4 > 57) {
            i4 = ((i4 - 48) - 10) + 97;
        }
        sb.append((char) i4);
    }

    /* renamed from: a */
    public static void m2969a(StringBuffer stringBuffer, int i) {
        if (i < 100) {
            stringBuffer.append((char) ((i / 10) + 48));
            stringBuffer.append((char) ((i % 10) + 48));
        }
    }

    /* renamed from: a */
    public static void m2967a(StringBuilder sb, int i) {
        if (i < 100) {
            sb.append((char) ((i / 10) + 48));
            sb.append((char) ((i % 10) + 48));
        }
    }

    /* renamed from: a */
    public static boolean m2970a(String str, char[] cArr, int i, int i2) {
        if (str.length() != i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (cArr[i + i3] != str.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static String m2964a(byte[] bArr, int i, int i2) {
        try {
            return new String(bArr, i, i2, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public static String m2963a(byte[] bArr, int i, int i2, String str) {
        try {
            return new String(bArr, i, i2, str);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: d */
    public static boolean m2957d(String str) {
        return "UTF-8".equalsIgnoreCase(str) || "UTF8".equalsIgnoreCase(str);
    }

    /* renamed from: e */
    public static String m2955e(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isISOControl(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m2965a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            char c = (char) bArr[i];
            if (Character.isWhitespace(c) || (c > ' ' && c < 127)) {
                sb.append(c);
            } else {
                sb.append("0x");
                C20976v.m2951a(bArr[i], (Appendable) sb);
            }
        }
        return sb.toString();
    }

    /* renamed from: f */
    public static byte[] m2954f(String str) {
        try {
            return str.getBytes(f65395d);
        } catch (Exception e) {
            f65401j.mo3407a(e);
            return str.getBytes();
        }
    }

    /* renamed from: d */
    public static byte[] m2956d(String str, String str2) {
        try {
            return str.getBytes(str2);
        } catch (Exception e) {
            f65401j.mo3407a(e);
            return str.getBytes();
        }
    }

    /* renamed from: b */
    public static String m2960b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("S-");
        sb.append(Byte.toString(bArr[0]));
        sb.append('-');
        StringBuilder sb2 = new StringBuilder();
        for (int i = 2; i <= 7; i++) {
            sb2.append(Integer.toHexString(bArr[i] & 255));
        }
        sb.append(Long.parseLong(sb2.toString(), 16));
        byte b = bArr[1];
        for (int i2 = 0; i2 < b; i2++) {
            int i3 = i2 * 4;
            sb2.setLength(0);
            sb2.append(String.format("%02X%02X%02X%02X", Integer.valueOf(bArr[i3 + 11] & 255), Integer.valueOf(bArr[i3 + 10] & 255), Integer.valueOf(bArr[i3 + 9] & 255), Integer.valueOf(bArr[i3 + 8] & 255)));
            sb.append('-');
            sb.append(Long.parseLong(sb2.toString(), 16));
        }
        return sb.toString();
    }

    /* renamed from: g */
    public static byte[] m2953g(String str) {
        String[] split = str.split(C16737c.f52603s);
        int length = split.length - 3;
        byte[] bArr = new byte[(length * 4) + 8];
        int i = 0;
        bArr[0] = (byte) Integer.parseInt(split[1]);
        bArr[1] = (byte) length;
        int i2 = 2;
        String hexString = Long.toHexString(Long.parseLong(split[2]));
        while (hexString.length() < 12) {
            hexString = "0" + hexString;
        }
        while (i < hexString.length()) {
            i2++;
            int i3 = i + 2;
            bArr[i2] = (byte) Integer.parseInt(hexString.substring(i, i3), 16);
            i = i3;
        }
        for (int i4 = 3; i4 < split.length; i4++) {
            String hexString2 = Long.toHexString(Long.parseLong(split[i4]));
            while (hexString2.length() < 8) {
                hexString2 = "0" + hexString2;
            }
            int length2 = hexString2.length();
            while (length2 > 0) {
                i2++;
                int i5 = length2 - 2;
                bArr[i2] = (byte) Integer.parseInt(hexString2.substring(i5, length2), 16);
                length2 = i5;
            }
        }
        return bArr;
    }
}
