package org.eclipse.jetty.util;

import com.seven.movie.common.utils.IOUtils;
import java.nio.charset.Charset;
import kotlin.text.Typography;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class StringUtil {
    public static final String ALL_INTERFACES = "0.0.0.0";
    public static final String CRLF = "\r\n";
    private static final Logger LOG = Log.getLogger(StringUtil.class);
    public static final String __ISO_8859_1 = "ISO-8859-1";
    public static final Charset __ISO_8859_1_CHARSET = Charset.forName("ISO-8859-1");
    public static final String __LINE_SEPARATOR = System.getProperty("line.separator", IOUtils.LINE_SEPARATOR_UNIX);
    public static final String __UTF16 = "UTF-16";
    public static final String __UTF8 = "UTF-8";
    public static final String __UTF8Alt = "UTF8";
    public static final Charset __UTF8_CHARSET = Charset.forName("UTF-8");
    private static char[] lowercases = new char[]{'\u0000', '\u0001', '\u0002', '\u0003', '\u0004', '\u0005', '\u0006', '\u0007', '\b', '\t', '\n', '\u000b', '\f', '\r', '\u000e', '\u000f', '\u0010', '\u0011', '\u0012', '\u0013', '\u0014', '\u0015', '\u0016', '\u0017', '\u0018', '\u0019', '\u001a', '\u001b', '\u001c', '\u001d', '\u001e', '\u001f', ' ', '!', Typography.quote, '#', Typography.dollar, '%', Typography.amp, '\'', '(', ')', '*', '+', ',', '-', '.', IOUtils.DIR_SEPARATOR_UNIX, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', Typography.less, '=', Typography.greater, '?', '@', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '[', IOUtils.DIR_SEPARATOR_WINDOWS, ']', '^', '_', '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~', ''};

    public static String nonNull(String str) {
        return str == null ? "" : str;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String asciiToLowerCase(java.lang.String r5) {
        /*
        r0 = r5.length();
    L_0x0004:
        r1 = r0 + -1;
        r2 = 127; // 0x7f float:1.78E-43 double:6.27E-322;
        if (r0 <= 0) goto L_0x001f;
    L_0x000a:
        r0 = r5.charAt(r1);
        if (r0 > r2) goto L_0x001d;
    L_0x0010:
        r3 = lowercases;
        r3 = r3[r0];
        if (r0 == r3) goto L_0x001d;
    L_0x0016:
        r0 = r5.toCharArray();
        r0[r1] = r3;
        goto L_0x0020;
    L_0x001d:
        r0 = r1;
        goto L_0x0004;
    L_0x001f:
        r0 = 0;
    L_0x0020:
        r3 = r1 + -1;
        if (r1 <= 0) goto L_0x0032;
    L_0x0024:
        r1 = r0[r3];
        if (r1 > r2) goto L_0x0030;
    L_0x0028:
        r1 = lowercases;
        r4 = r0[r3];
        r1 = r1[r4];
        r0[r3] = r1;
    L_0x0030:
        r1 = r3;
        goto L_0x0020;
    L_0x0032:
        if (r0 != 0) goto L_0x0035;
    L_0x0034:
        goto L_0x003a;
    L_0x0035:
        r5 = new java.lang.String;
        r5.<init>(r0);
    L_0x003a:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.StringUtil.asciiToLowerCase(java.lang.String):java.lang.String");
    }

    public static boolean startsWithIgnoreCase(String str, String str2) {
        if (str2 == null) {
            return true;
        }
        if (str != null) {
            if (str.length() >= str2.length()) {
                for (int i = 0; i < str2.length(); i++) {
                    char charAt = str.charAt(i);
                    char charAt2 = str2.charAt(i);
                    if (charAt != charAt2) {
                        if (charAt <= '') {
                            charAt = lowercases[charAt];
                        }
                        if (charAt2 <= '') {
                            charAt2 = lowercases[charAt2];
                        }
                        if (charAt != charAt2) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean endsWithIgnoreCase(String str, String str2) {
        if (str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        int length = str.length();
        int length2 = str2.length();
        if (length < length2) {
            return false;
        }
        while (true) {
            int i = length2 - 1;
            if (length2 <= 0) {
                return true;
            }
            length--;
            char charAt = str.charAt(length);
            char charAt2 = str2.charAt(i);
            if (charAt != charAt2) {
                if (charAt <= '') {
                    charAt = lowercases[charAt];
                }
                if (charAt2 <= '') {
                    charAt2 = lowercases[charAt2];
                }
                if (charAt != charAt2) {
                    return false;
                }
            }
            length2 = i;
        }
    }

    public static int indexFrom(String str, String str2) {
        for (int i = 0; i < str.length(); i++) {
            if (str2.indexOf(str.charAt(i)) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static String replace(String str, String str2, String str3) {
        int i = 0;
        int indexOf = str.indexOf(str2, 0);
        if (indexOf == -1) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder(str.length() + str3.length());
        do {
            stringBuilder.append(str.substring(i, indexOf));
            stringBuilder.append(str3);
            i = str2.length() + indexOf;
            indexOf = str.indexOf(str2, i);
        } while (indexOf != -1);
        if (i < str.length()) {
            stringBuilder.append(str.substring(i, str.length()));
        }
        return stringBuilder.toString();
    }

    public static String unquote(String str) {
        return QuotedStringTokenizer.unquote(str);
    }

    public static void append(StringBuilder stringBuilder, String str, int i, int i2) {
        synchronized (stringBuilder) {
            i2 += i;
            while (i < i2) {
                if (i >= str.length()) {
                    break;
                }
                stringBuilder.append(str.charAt(i));
                i++;
            }
        }
    }

    public static void append(StringBuilder stringBuilder, byte b, int i) {
        b &= 255;
        int i2 = ((b / i) % i) + 48;
        if (i2 > 57) {
            i2 = ((i2 - 48) - 10) + 97;
        }
        stringBuilder.append((char) i2);
        b = (b % i) + 48;
        if (b > (byte) 57) {
            b = ((b - 48) - 10) + 97;
        }
        stringBuilder.append((char) b);
    }

    public static void append2digits(StringBuffer stringBuffer, int i) {
        if (i < 100) {
            stringBuffer.append((char) ((i / 10) + 48));
            stringBuffer.append((char) ((i % 10) + 48));
        }
    }

    public static void append2digits(StringBuilder stringBuilder, int i) {
        if (i < 100) {
            stringBuilder.append((char) ((i / 10) + 48));
            stringBuilder.append((char) ((i % 10) + 48));
        }
    }

    public static boolean equals(String str, char[] cArr, int i, int i2) {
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

    public static String toUTF8String(byte[] bArr, int i, int i2) {
        try {
            return new String(bArr, i, i2, "UTF-8");
        } catch (byte[] bArr2) {
            throw new IllegalArgumentException(bArr2);
        }
    }

    public static String toString(byte[] bArr, int i, int i2, String str) {
        try {
            return new String(bArr, i, i2, str);
        } catch (byte[] bArr2) {
            throw new IllegalArgumentException(bArr2);
        }
    }

    public static boolean isUTF8(String str) {
        if (!"UTF-8".equalsIgnoreCase(str)) {
            if (__UTF8Alt.equalsIgnoreCase(str) == null) {
                return null;
            }
        }
        return true;
    }

    public static String printable(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isISOControl(charAt)) {
                stringBuilder.append(charAt);
            }
        }
        return stringBuilder.toString();
    }

    public static String printable(byte[] bArr) {
        Appendable stringBuilder = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            char c = (char) bArr[i];
            if (!Character.isWhitespace(c)) {
                if (c <= ' ' || c >= '') {
                    stringBuilder.append("0x");
                    TypeUtil.toHex(bArr[i], stringBuilder);
                }
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    public static byte[] getBytes(String str) {
        try {
            str = str.getBytes("ISO-8859-1");
            return str;
        } catch (Throwable e) {
            LOG.warn(e);
            return str.getBytes();
        }
    }

    public static byte[] getBytes(String str, String str2) {
        try {
            str = str.getBytes(str2);
            return str;
        } catch (String str22) {
            LOG.warn(str22);
            return str.getBytes();
        }
    }

    public static String sidBytesToString(byte[] bArr) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("S-");
        stringBuilder.append(Byte.toString(bArr[0]));
        stringBuilder.append('-');
        StringBuilder stringBuilder2 = new StringBuilder();
        for (int i = 2; i <= 7; i++) {
            stringBuilder2.append(Integer.toHexString(bArr[i] & 255));
        }
        stringBuilder.append(Long.parseLong(stringBuilder2.toString(), 16));
        byte b = bArr[1];
        for (byte b2 = (byte) 0; b2 < b; b2++) {
            int i2 = b2 * 4;
            stringBuilder2.setLength(0);
            stringBuilder2.append(String.format("%02X%02X%02X%02X", new Object[]{Integer.valueOf(bArr[i2 + 11] & 255), Integer.valueOf(bArr[i2 + 10] & 255), Integer.valueOf(bArr[i2 + 9] & 255), Integer.valueOf(bArr[i2 + 8] & 255)}));
            stringBuilder.append('-');
            stringBuilder.append(Long.parseLong(stringBuilder2.toString(), 16));
        }
        return stringBuilder.toString();
    }

    public static byte[] sidStringToBytes(String str) {
        str = str.split(HelpFormatter.DEFAULT_OPT_PREFIX);
        int i = 3;
        int length = str.length - 3;
        byte[] bArr = new byte[((length * 4) + 8)];
        int i2 = 0;
        bArr[0] = (byte) Integer.parseInt(str[1]);
        bArr[1] = (byte) length;
        length = 2;
        String toHexString = Long.toHexString(Long.parseLong(str[2]));
        while (true) {
            String str2 = "0";
            if (toHexString.length() >= 12) {
                break;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(toHexString);
            toHexString = stringBuilder.toString();
        }
        while (i2 < toHexString.length()) {
            int i3 = length + 1;
            int i4 = i2 + 2;
            bArr[length] = (byte) Integer.parseInt(toHexString.substring(i2, i4), 16);
            length = i3;
            i2 = i4;
        }
        while (i < str.length) {
            toHexString = Long.toHexString(Long.parseLong(str[i]));
            while (toHexString.length() < 8) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(toHexString);
                toHexString = stringBuilder.toString();
            }
            i3 = toHexString.length();
            while (i3 > 0) {
                i2 = length + 1;
                i4 = i3 - 2;
                bArr[length] = (byte) Integer.parseInt(toHexString.substring(i4, i3), 16);
                length = i2;
                i3 = i4;
            }
            i++;
        }
        return bArr;
    }
}
