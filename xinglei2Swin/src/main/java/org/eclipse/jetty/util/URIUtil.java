package org.eclipse.jetty.util;

import com.seven.movie.common.utils.IOUtils;
import kotlin.text.Typography;
import okio.Utf8;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.eclipse.jetty.http.HttpTokens;

public class URIUtil implements Cloneable {
    public static final String HTTP = "http";
    public static final String HTTPS = "https";
    public static final String HTTPS_COLON = "https:";
    public static final String HTTP_COLON = "http:";
    public static final String SLASH = "/";
    public static final String __CHARSET = System.getProperty("org.eclipse.jetty.util.URI.charset", "UTF-8");

    private URIUtil() {
    }

    public static String encodePath(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() == 0) {
            return str;
        }
        StringBuilder encodePath = encodePath(null, str);
        return encodePath == null ? str : encodePath.toString();
    }

    public static StringBuilder encodePath(StringBuilder stringBuilder, String str) {
        Appendable stringBuilder2;
        String str2 = str;
        StringBuilder stringBuilder3 = null;
        int i = 0;
        if (stringBuilder == null) {
            byte[] bArr;
            int i2 = 0;
            while (i2 < str.length()) {
                char charAt = str2.charAt(i2);
                if (charAt == ' ' || charAt == '%' || charAt == '\'' || charAt == Typography.quote || charAt == '#' || charAt == ';' || charAt == Typography.less || charAt == Typography.greater || charAt == '?') {
                    stringBuilder2 = new StringBuilder(str.length() * 2);
                    break;
                } else if (charAt > '') {
                    try {
                        byte[] bytes = str2.getBytes(__CHARSET);
                        Appendable stringBuilder4 = new StringBuilder(str.length() * 2);
                        bArr = bytes;
                        stringBuilder2 = stringBuilder4;
                        break;
                    } catch (Throwable e) {
                        throw new IllegalStateException(e);
                    }
                } else {
                    i2++;
                }
            }
            stringBuilder2 = stringBuilder;
            bArr = null;
            if (stringBuilder2 == null) {
                return null;
            }
            stringBuilder3 = bArr;
        } else {
            stringBuilder2 = stringBuilder;
        }
        synchronized (stringBuilder2) {
            if (stringBuilder3 != null) {
                while (i < stringBuilder3.length) {
                    byte b = stringBuilder3[i];
                    if (b == HttpTokens.SPACE) {
                        stringBuilder2.append("%20");
                    } else if (b == (byte) 37) {
                        stringBuilder2.append("%25");
                    } else if (b == (byte) 39) {
                        stringBuilder2.append("%27");
                    } else if (b == (byte) 34) {
                        stringBuilder2.append("%22");
                    } else if (b == (byte) 35) {
                        stringBuilder2.append("%23");
                    } else if (b == HttpTokens.SEMI_COLON) {
                        stringBuilder2.append("%3B");
                    } else if (b == (byte) 60) {
                        stringBuilder2.append("%3C");
                    } else if (b == (byte) 62) {
                        stringBuilder2.append("%3E");
                    } else if (b == Utf8.REPLACEMENT_BYTE) {
                        stringBuilder2.append("%3F");
                    } else if (b < (byte) 0) {
                        stringBuilder2.append('%');
                        TypeUtil.toHex(b, stringBuilder2);
                    } else {
                        stringBuilder2.append((char) b);
                    }
                    i++;
                }
            } else {
                while (i < str.length()) {
                    char charAt2 = str2.charAt(i);
                    if (charAt2 == ' ') {
                        stringBuilder2.append("%20");
                    } else if (charAt2 == '%') {
                        stringBuilder2.append("%25");
                    } else if (charAt2 == '\'') {
                        stringBuilder2.append("%27");
                    } else if (charAt2 == Typography.quote) {
                        stringBuilder2.append("%22");
                    } else if (charAt2 == '#') {
                        stringBuilder2.append("%23");
                    } else if (charAt2 == ';') {
                        stringBuilder2.append("%3B");
                    } else if (charAt2 == Typography.less) {
                        stringBuilder2.append("%3C");
                    } else if (charAt2 == Typography.greater) {
                        stringBuilder2.append("%3E");
                    } else if (charAt2 != '?') {
                        stringBuilder2.append(charAt2);
                    } else {
                        stringBuilder2.append("%3F");
                    }
                    i++;
                }
            }
        }
        return stringBuilder2;
    }

    public static StringBuilder encodeString(StringBuilder stringBuilder, String str, String str2) {
        if (stringBuilder == null) {
            int i = 0;
            while (i < str.length()) {
                char charAt = str.charAt(i);
                if (charAt != '%') {
                    if (str2.indexOf(charAt) < 0) {
                        i++;
                    }
                }
                stringBuilder = new StringBuilder(str.length() << 1);
            }
            if (stringBuilder == null) {
                return null;
            }
        }
        synchronized (stringBuilder) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt2 = str.charAt(i2);
                if (charAt2 != '%') {
                    if (str2.indexOf(charAt2) < 0) {
                        stringBuilder.append(charAt2);
                    }
                }
                stringBuilder.append('%');
                StringUtil.append(stringBuilder, (byte) (charAt2 & 255), 16);
            }
        }
        return stringBuilder;
    }

    public static java.lang.String decodePath(java.lang.String r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r11 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r11.length();
        r2 = 0;
        r3 = r0;
        r4 = r3;
        r0 = 0;
        r5 = 0;
        r6 = 0;
    L_0x000e:
        if (r0 >= r1) goto L_0x006d;
    L_0x0010:
        r7 = r11.charAt(r0);
        r8 = 37;
        if (r7 != r8) goto L_0x0038;
    L_0x0018:
        r8 = r0 + 2;
        if (r8 >= r1) goto L_0x0038;
    L_0x001c:
        if (r3 != 0) goto L_0x0025;
    L_0x001e:
        r3 = new char[r1];
        r4 = new byte[r1];
        r11.getChars(r2, r0, r3, r2);
    L_0x0025:
        r7 = r5 + 1;
        r0 = r0 + 1;
        r9 = 16;
        r10 = 2;
        r0 = org.eclipse.jetty.util.TypeUtil.parseInt(r11, r0, r10, r9);
        r0 = r0 & 255;
        r0 = (byte) r0;
        r4[r5] = r0;
        r5 = r7;
        r0 = r8;
        goto L_0x006a;
    L_0x0038:
        r8 = 59;
        if (r7 != r8) goto L_0x0044;
    L_0x003c:
        if (r3 != 0) goto L_0x006d;
    L_0x003e:
        r3 = new char[r1];
        r11.getChars(r2, r0, r3, r2);
        goto L_0x006e;
    L_0x0044:
        if (r4 != 0) goto L_0x0049;
    L_0x0046:
        r6 = r6 + 1;
        goto L_0x006a;
    L_0x0049:
        if (r5 <= 0) goto L_0x0065;
    L_0x004b:
        r8 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x0053 }
        r9 = __CHARSET;	 Catch:{ UnsupportedEncodingException -> 0x0053 }
        r8.<init>(r4, r2, r5, r9);	 Catch:{ UnsupportedEncodingException -> 0x0053 }
        goto L_0x0058;
    L_0x0053:
        r8 = new java.lang.String;
        r8.<init>(r4, r2, r5);
    L_0x0058:
        r5 = r8.length();
        r8.getChars(r2, r5, r3, r6);
        r5 = r8.length();
        r6 = r6 + r5;
        r5 = 0;
    L_0x0065:
        r8 = r6 + 1;
        r3[r6] = r7;
        r6 = r8;
    L_0x006a:
        r0 = r0 + 1;
        goto L_0x000e;
    L_0x006d:
        r0 = r6;
    L_0x006e:
        if (r3 != 0) goto L_0x0071;
    L_0x0070:
        return r11;
    L_0x0071:
        if (r5 <= 0) goto L_0x008c;
    L_0x0073:
        r11 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x007b }
        r1 = __CHARSET;	 Catch:{ UnsupportedEncodingException -> 0x007b }
        r11.<init>(r4, r2, r5, r1);	 Catch:{ UnsupportedEncodingException -> 0x007b }
        goto L_0x0080;
    L_0x007b:
        r11 = new java.lang.String;
        r11.<init>(r4, r2, r5);
    L_0x0080:
        r1 = r11.length();
        r11.getChars(r2, r1, r3, r0);
        r11 = r11.length();
        r0 = r0 + r11;
    L_0x008c:
        r11 = new java.lang.String;
        r11.<init>(r3, r2, r0);
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.URIUtil.decodePath(java.lang.String):java.lang.String");
    }

    public static String decodePath(byte[] bArr, int i, int i2) {
        byte[] bArr2 = null;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i3 + i;
            byte b = bArr[i5];
            if (b == (byte) 37) {
                int i6 = i3 + 2;
                if (i6 < i2) {
                    b = (byte) (TypeUtil.parseInt(bArr, i5 + 1, 2, 16) & 255);
                    i3 = i6;
                    if (bArr2 == null) {
                        bArr2 = new byte[i2];
                        for (i5 = 0; i5 < i4; i5++) {
                            bArr2[i5] = bArr[i5 + i];
                        }
                    }
                    i5 = i4 + 1;
                    bArr2[i4] = b;
                    i4 = i5;
                    i3++;
                }
            }
            if (b == HttpTokens.SEMI_COLON) {
                i2 = i3;
                break;
            }
            if (bArr2 == null) {
                i4++;
                i3++;
            }
            if (bArr2 == null) {
                bArr2 = new byte[i2];
                for (i5 = 0; i5 < i4; i5++) {
                    bArr2[i5] = bArr[i5 + i];
                }
            }
            i5 = i4 + 1;
            bArr2[i4] = b;
            i4 = i5;
            i3++;
        }
        if (bArr2 == null) {
            return StringUtil.toString(bArr, i, i2, __CHARSET);
        }
        return StringUtil.toString(bArr2, 0, i4, __CHARSET);
    }

    public static String addPaths(String str, String str2) {
        if (str != null) {
            if (str.length() != 0) {
                if (str2 != null) {
                    if (str2.length() != 0) {
                        int indexOf = str.indexOf(59);
                        if (indexOf < 0) {
                            indexOf = str.indexOf(63);
                        }
                        if (indexOf == 0) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(str2);
                            stringBuilder.append(str);
                            return stringBuilder.toString();
                        }
                        if (indexOf < 0) {
                            indexOf = str.length();
                        }
                        StringBuilder stringBuilder2 = new StringBuilder((str.length() + str2.length()) + 2);
                        stringBuilder2.append(str);
                        str = indexOf - 1;
                        String str3 = "/";
                        if (stringBuilder2.charAt(str) == IOUtils.DIR_SEPARATOR_UNIX) {
                            if (str2.startsWith(str3)) {
                                stringBuilder2.deleteCharAt(str);
                                stringBuilder2.insert(str, str2);
                            } else {
                                stringBuilder2.insert(indexOf, str2);
                            }
                        } else if (str2.startsWith(str3) != null) {
                            stringBuilder2.insert(indexOf, str2);
                        } else {
                            stringBuilder2.insert(indexOf, IOUtils.DIR_SEPARATOR_UNIX);
                            stringBuilder2.insert(indexOf + 1, str2);
                        }
                        str = stringBuilder2.toString();
                    }
                }
                return str;
            }
        }
        return (str == null || str2 != null) ? str2 : str;
    }

    public static String parentPath(String str) {
        if (str != null) {
            if (!"/".equals(str)) {
                int lastIndexOf = str.lastIndexOf(47, str.length() - 2);
                if (lastIndexOf >= 0) {
                    return str.substring(0, lastIndexOf + 1);
                }
            }
        }
        return null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String canonicalPath(java.lang.String r14) {
        /*
        if (r14 == 0) goto L_0x0155;
    L_0x0002:
        r0 = r14.length();
        if (r0 != 0) goto L_0x000a;
    L_0x0008:
        goto L_0x0155;
    L_0x000a:
        r0 = r14.length();
        r1 = 47;
        r2 = r14.lastIndexOf(r1, r0);
    L_0x0014:
        r3 = 3;
        r4 = 2;
        r5 = 46;
        if (r0 <= 0) goto L_0x0044;
    L_0x001a:
        r6 = r0 - r2;
        if (r6 == r4) goto L_0x0032;
    L_0x001e:
        if (r6 == r3) goto L_0x0021;
    L_0x0020:
        goto L_0x003a;
    L_0x0021:
        r6 = r2 + 1;
        r6 = r14.charAt(r6);
        if (r6 != r5) goto L_0x003a;
    L_0x0029:
        r6 = r2 + 2;
        r6 = r14.charAt(r6);
        if (r6 == r5) goto L_0x0044;
    L_0x0031:
        goto L_0x003a;
    L_0x0032:
        r6 = r2 + 1;
        r6 = r14.charAt(r6);
        if (r6 == r5) goto L_0x0044;
    L_0x003a:
        r0 = r2 + -1;
        r0 = r14.lastIndexOf(r1, r0);
        r13 = r2;
        r2 = r0;
        r0 = r13;
        goto L_0x0014;
    L_0x0044:
        if (r2 < r0) goto L_0x0047;
    L_0x0046:
        return r14;
    L_0x0047:
        r6 = new java.lang.StringBuilder;
        r6.<init>(r14);
        r14 = 0;
        r7 = -1;
        r8 = r2;
        r2 = 0;
        r9 = -1;
        r10 = -1;
    L_0x0052:
        if (r0 <= 0) goto L_0x0148;
    L_0x0054:
        r11 = r0 - r8;
        if (r11 == r4) goto L_0x00ba;
    L_0x0058:
        if (r11 == r3) goto L_0x0077;
    L_0x005a:
        if (r2 <= 0) goto L_0x0127;
    L_0x005c:
        r2 = r2 + -1;
        if (r2 != 0) goto L_0x0127;
    L_0x0060:
        if (r8 < 0) goto L_0x0064;
    L_0x0062:
        r10 = r8;
        goto L_0x0065;
    L_0x0064:
        r10 = 0;
    L_0x0065:
        r11 = r6.length();
        if (r9 != r11) goto L_0x0127;
    L_0x006b:
        r11 = r9 + -1;
        r11 = r6.charAt(r11);
        if (r11 != r5) goto L_0x0127;
    L_0x0073:
        r10 = r10 + 1;
        goto L_0x0127;
    L_0x0077:
        r11 = r8 + 1;
        r11 = r6.charAt(r11);
        if (r11 != r5) goto L_0x009e;
    L_0x007f:
        r11 = r8 + 2;
        r11 = r6.charAt(r11);
        if (r11 == r5) goto L_0x0088;
    L_0x0087:
        goto L_0x009e;
    L_0x0088:
        if (r9 >= 0) goto L_0x008b;
    L_0x008a:
        r9 = r0;
    L_0x008b:
        r2 = r2 + 1;
        r0 = r8 + -1;
    L_0x008f:
        if (r0 < 0) goto L_0x009a;
    L_0x0091:
        r10 = r6.charAt(r0);
        if (r10 == r1) goto L_0x009a;
    L_0x0097:
        r0 = r0 + -1;
        goto L_0x008f;
    L_0x009a:
        r10 = r8;
        r8 = r0;
        r0 = r10;
        goto L_0x0052;
    L_0x009e:
        if (r2 <= 0) goto L_0x0127;
    L_0x00a0:
        r2 = r2 + -1;
        if (r2 != 0) goto L_0x0127;
    L_0x00a4:
        if (r8 < 0) goto L_0x00a8;
    L_0x00a6:
        r10 = r8;
        goto L_0x00a9;
    L_0x00a8:
        r10 = 0;
    L_0x00a9:
        if (r10 <= 0) goto L_0x0127;
    L_0x00ab:
        r11 = r6.length();
        if (r9 != r11) goto L_0x0127;
    L_0x00b1:
        r11 = r9 + -1;
        r11 = r6.charAt(r11);
        if (r11 != r5) goto L_0x0127;
    L_0x00b9:
        goto L_0x0073;
    L_0x00ba:
        r11 = r8 + 1;
        r12 = r6.charAt(r11);
        if (r12 == r5) goto L_0x00de;
    L_0x00c2:
        if (r2 <= 0) goto L_0x0127;
    L_0x00c4:
        r2 = r2 + -1;
        if (r2 != 0) goto L_0x0127;
    L_0x00c8:
        if (r8 < 0) goto L_0x00cc;
    L_0x00ca:
        r10 = r8;
        goto L_0x00cd;
    L_0x00cc:
        r10 = 0;
    L_0x00cd:
        if (r10 <= 0) goto L_0x0127;
    L_0x00cf:
        r11 = r6.length();
        if (r9 != r11) goto L_0x0127;
    L_0x00d5:
        r11 = r9 + -1;
        r11 = r6.charAt(r11);
        if (r11 != r5) goto L_0x0127;
    L_0x00dd:
        goto L_0x0073;
    L_0x00de:
        if (r8 >= 0) goto L_0x00f4;
    L_0x00e0:
        r12 = r6.length();
        if (r12 <= r4) goto L_0x00f4;
    L_0x00e6:
        r12 = 1;
        r12 = r6.charAt(r12);
        if (r12 != r1) goto L_0x00f4;
    L_0x00ed:
        r12 = r6.charAt(r4);
        if (r12 != r1) goto L_0x00f4;
    L_0x00f3:
        goto L_0x0127;
    L_0x00f4:
        if (r9 >= 0) goto L_0x00f7;
    L_0x00f6:
        r9 = r0;
    L_0x00f7:
        if (r8 < 0) goto L_0x0118;
    L_0x00f9:
        if (r8 != 0) goto L_0x0102;
    L_0x00fb:
        r10 = r6.charAt(r8);
        if (r10 != r1) goto L_0x0102;
    L_0x0101:
        goto L_0x0118;
    L_0x0102:
        r10 = r6.length();
        if (r0 != r10) goto L_0x010a;
    L_0x0108:
        r10 = r11;
        goto L_0x010b;
    L_0x010a:
        r10 = r8;
    L_0x010b:
        r0 = r8 + -1;
    L_0x010d:
        if (r0 < 0) goto L_0x0143;
    L_0x010f:
        r11 = r6.charAt(r0);
        if (r11 == r1) goto L_0x0143;
    L_0x0115:
        r0 = r0 + -1;
        goto L_0x010d;
    L_0x0118:
        r10 = r6.length();
        if (r9 >= r10) goto L_0x0126;
    L_0x011e:
        r10 = r6.charAt(r9);
        if (r10 != r1) goto L_0x0126;
    L_0x0124:
        r9 = r9 + 1;
    L_0x0126:
        r10 = r11;
    L_0x0127:
        if (r2 > 0) goto L_0x0136;
    L_0x0129:
        if (r10 < 0) goto L_0x0136;
    L_0x012b:
        if (r9 < r10) goto L_0x0136;
    L_0x012d:
        r6.delete(r10, r9);
        if (r2 <= 0) goto L_0x0134;
    L_0x0132:
        r9 = r0;
        goto L_0x0135;
    L_0x0134:
        r9 = -1;
    L_0x0135:
        r10 = -1;
    L_0x0136:
        r0 = r8 + -1;
    L_0x0138:
        if (r0 < 0) goto L_0x0143;
    L_0x013a:
        r11 = r6.charAt(r0);
        if (r11 == r1) goto L_0x0143;
    L_0x0140:
        r0 = r0 + -1;
        goto L_0x0138;
    L_0x0143:
        r13 = r8;
        r8 = r0;
        r0 = r13;
        goto L_0x0052;
    L_0x0148:
        if (r2 <= 0) goto L_0x014c;
    L_0x014a:
        r14 = 0;
        return r14;
    L_0x014c:
        if (r9 < 0) goto L_0x0151;
    L_0x014e:
        r6.delete(r10, r9);
    L_0x0151:
        r14 = r6.toString();
    L_0x0155:
        return r14;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.URIUtil.canonicalPath(java.lang.String):java.lang.String");
    }

    public static String compactPath(String str) {
        if (str != null) {
            if (str.length() != 0) {
                char charAt;
                int length = str.length();
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    charAt = str.charAt(i);
                    if (charAt == IOUtils.DIR_SEPARATOR_UNIX) {
                        i2++;
                        if (i2 == 2) {
                            break;
                        }
                    } else if (charAt == '?') {
                        return str;
                    } else {
                        i2 = 0;
                    }
                    i++;
                }
                if (i2 < 2) {
                    return str;
                }
                StringBuffer stringBuffer = new StringBuffer(str.length());
                stringBuffer.append(str, 0, i);
                while (i < length) {
                    charAt = str.charAt(i);
                    if (charAt != IOUtils.DIR_SEPARATOR_UNIX) {
                        if (charAt == '?') {
                            stringBuffer.append(str, i, length);
                            break;
                        }
                        stringBuffer.append(charAt);
                        i2 = 0;
                    } else {
                        int i3 = i2 + 1;
                        if (i2 == 0) {
                            stringBuffer.append(charAt);
                        }
                        i2 = i3;
                    }
                    i++;
                }
                str = stringBuffer.toString();
            }
        }
        return str;
    }

    public static boolean hasScheme(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == ':') {
                return true;
            }
            if ((charAt < 'a' || charAt > 'z') && (charAt < 'A' || charAt > Matrix.MATRIX_TYPE_ZERO)) {
                if (i > 0) {
                    if (!((charAt >= '0' && charAt <= '9') || charAt == '.' || charAt == '+' || charAt == '-')) {
                        break;
                    }
                }
                break;
            }
        }
        return false;
    }
}
