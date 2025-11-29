package org.eclipse.jetty.util;

import com.fasterxml.jackson.core.C4781d;
import java.io.UnsupportedEncodingException;

/* renamed from: org.eclipse.jetty.util.w */
/* loaded from: classes.dex */
public class C20977w implements Cloneable {

    /* renamed from: a */
    public static final String f65409a = "/";

    /* renamed from: b */
    public static final String f65410b = "http";

    /* renamed from: c */
    public static final String f65411c = "http:";

    /* renamed from: d */
    public static final String f65412d = "https";

    /* renamed from: e */
    public static final String f65413e = "https:";

    /* renamed from: f */
    public static final String f65414f = System.getProperty("org.eclipse.jetty.util.URI.charset", "UTF-8");

    private C20977w() {
    }

    /* renamed from: a */
    public static String m2929a(String str) {
        StringBuilder a;
        return (str == null || str.length() == 0 || (a = m2927a((StringBuilder) null, str)) == null) ? str : a.toString();
    }

    /* renamed from: a */
    public static StringBuilder m2927a(StringBuilder sb, String str) {
        StringBuilder sb2;
        byte[] bArr;
        byte[] bArr2 = null;
        int i = 0;
        if (sb == null) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (charAt == ' ' || charAt == '%' || charAt == '\'' || charAt == '\"' || charAt == '#' || charAt == ';' || charAt == '<' || charAt == '>' || charAt == '?') {
                    sb2 = new StringBuilder(str.length() * 2);
                    break;
                } else if (charAt > 127) {
                    try {
                        bArr = str.getBytes(f65414f);
                        sb2 = new StringBuilder(str.length() * 2);
                        break;
                    } catch (UnsupportedEncodingException e) {
                        throw new IllegalStateException(e);
                    }
                }
            }
            sb2 = sb;
            bArr = null;
            if (sb2 == null) {
                return null;
            }
            bArr2 = bArr;
        } else {
            sb2 = sb;
        }
        synchronized (sb2) {
            if (bArr2 != null) {
                while (i < bArr2.length) {
                    byte b = bArr2[i];
                    if (b == 32) {
                        sb2.append("%20");
                    } else if (b == 37) {
                        sb2.append("%25");
                    } else if (b == 39) {
                        sb2.append("%27");
                    } else if (b == 34) {
                        sb2.append("%22");
                    } else if (b == 35) {
                        sb2.append("%23");
                    } else if (b == 59) {
                        sb2.append("%3B");
                    } else if (b == 60) {
                        sb2.append("%3C");
                    } else if (b == 62) {
                        sb2.append("%3E");
                    } else if (b == 63) {
                        sb2.append("%3F");
                    } else if (b < 0) {
                        sb2.append('%');
                        C20976v.m2951a(b, (Appendable) sb2);
                    } else {
                        sb2.append((char) b);
                    }
                    i++;
                }
            } else {
                while (i < str.length()) {
                    char charAt2 = str.charAt(i);
                    if (charAt2 == ' ') {
                        sb2.append("%20");
                    } else if (charAt2 == '%') {
                        sb2.append("%25");
                    } else if (charAt2 == '\'') {
                        sb2.append("%27");
                    } else if (charAt2 == '\"') {
                        sb2.append("%22");
                    } else if (charAt2 == '#') {
                        sb2.append("%23");
                    } else if (charAt2 == ';') {
                        sb2.append("%3B");
                    } else if (charAt2 == '<') {
                        sb2.append("%3C");
                    } else if (charAt2 == '>') {
                        sb2.append("%3E");
                    } else if (charAt2 != '?') {
                        sb2.append(charAt2);
                    } else {
                        sb2.append("%3F");
                    }
                    i++;
                }
            }
        }
        return sb2;
    }

    /* renamed from: a */
    public static StringBuilder m2926a(StringBuilder sb, String str, String str2) {
        if (sb == null) {
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt == '%' || str2.indexOf(charAt) >= 0) {
                    sb = new StringBuilder(str.length() << 1);
                    break;
                }
            }
            if (sb == null) {
                return null;
            }
        }
        synchronized (sb) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt2 = str.charAt(i2);
                if (charAt2 != '%' && str2.indexOf(charAt2) < 0) {
                    sb.append(charAt2);
                }
                sb.append('%');
                C20975u.m2968a(sb, (byte) (charAt2 & 255), 16);
            }
        }
        return sb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        r0 = r6;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m2924b(java.lang.String r11) {
        /*
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            int r1 = r11.length()
            r2 = 0
            r3 = r0
            r4 = r3
            r0 = 0
            r5 = 0
            r6 = 0
        Le:
            if (r0 >= r1) goto L6d
            char r7 = r11.charAt(r0)
            r8 = 37
            if (r7 != r8) goto L38
            int r8 = r0 + 2
            if (r8 >= r1) goto L38
            if (r3 != 0) goto L25
            char[] r3 = new char[r1]
            byte[] r4 = new byte[r1]
            r11.getChars(r2, r0, r3, r2)
        L25:
            int r7 = r5 + 1
            int r0 = r0 + 1
            r9 = 16
            r10 = 2
            int r0 = org.eclipse.jetty.util.C20976v.m2940a(r11, r0, r10, r9)
            r0 = r0 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r4[r5] = r0
            r5 = r7
            r0 = r8
            goto L6a
        L38:
            r8 = 59
            if (r7 != r8) goto L44
            if (r3 != 0) goto L6d
            char[] r3 = new char[r1]
            r11.getChars(r2, r0, r3, r2)
            goto L6e
        L44:
            if (r4 != 0) goto L49
            int r6 = r6 + 1
            goto L6a
        L49:
            if (r5 <= 0) goto L65
            java.lang.String r8 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L53
            java.lang.String r9 = org.eclipse.jetty.util.C20977w.f65414f     // Catch: java.io.UnsupportedEncodingException -> L53
            r8.<init>(r4, r2, r5, r9)     // Catch: java.io.UnsupportedEncodingException -> L53
            goto L58
        L53:
            java.lang.String r8 = new java.lang.String
            r8.<init>(r4, r2, r5)
        L58:
            int r5 = r8.length()
            r8.getChars(r2, r5, r3, r6)
            int r5 = r8.length()
            int r6 = r6 + r5
            r5 = 0
        L65:
            int r8 = r6 + 1
            r3[r6] = r7
            r6 = r8
        L6a:
            int r0 = r0 + 1
            goto Le
        L6d:
            r0 = r6
        L6e:
            if (r3 != 0) goto L71
            return r11
        L71:
            if (r5 <= 0) goto L8c
            java.lang.String r11 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L7b
            java.lang.String r1 = org.eclipse.jetty.util.C20977w.f65414f     // Catch: java.io.UnsupportedEncodingException -> L7b
            r11.<init>(r4, r2, r5, r1)     // Catch: java.io.UnsupportedEncodingException -> L7b
            goto L80
        L7b:
            java.lang.String r11 = new java.lang.String
            r11.<init>(r4, r2, r5)
        L80:
            int r1 = r11.length()
            r11.getChars(r2, r1, r3, r0)
            int r11 = r11.length()
            int r0 = r0 + r11
        L8c:
            java.lang.String r11 = new java.lang.String
            r11.<init>(r3, r2, r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.C20977w.m2924b(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static String m2925a(byte[] bArr, int i, int i2) {
        int i3;
        byte[] bArr2 = null;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= i2) {
                break;
            }
            int i6 = i4 + i;
            byte b = bArr[i6];
            if (b == 37 && (i3 = i4 + 2) < i2) {
                b = (byte) (C20976v.m2935a(bArr, i6 + 1, 2, 16) & 255);
                i4 = i3;
            } else if (b == 59) {
                i2 = i4;
                break;
            } else if (bArr2 == null) {
                i5++;
                i4++;
            }
            if (bArr2 == null) {
                bArr2 = new byte[i2];
                for (int i7 = 0; i7 < i5; i7++) {
                    bArr2[i7] = bArr[i7 + i];
                }
            }
            i5++;
            bArr2[i5] = b;
            i4++;
        }
        if (bArr2 == null) {
            return C20975u.m2963a(bArr, i, i2, f65414f);
        }
        return C20975u.m2963a(bArr2, 0, i5, f65414f);
    }

    /* renamed from: a */
    public static String m2928a(String str, String str2) {
        if (str == null || str.length() == 0) {
            return (str == null || str2 != null) ? str2 : str;
        }
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        int indexOf = str.indexOf(59);
        if (indexOf < 0) {
            indexOf = str.indexOf(63);
        }
        if (indexOf == 0) {
            return str2 + str;
        }
        if (indexOf < 0) {
            indexOf = str.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length() + 2);
        sb.append(str);
        int i = indexOf - 1;
        if (sb.charAt(i) == '/') {
            if (str2.startsWith("/")) {
                sb.deleteCharAt(i);
                sb.insert(i, str2);
            } else {
                sb.insert(indexOf, str2);
            }
        } else if (str2.startsWith("/")) {
            sb.insert(indexOf, str2);
        } else {
            sb.insert(indexOf, C4781d.f14060a);
            sb.insert(indexOf + 1, str2);
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static String m2923c(String str) {
        int lastIndexOf;
        if (str == null || "/".equals(str) || (lastIndexOf = str.lastIndexOf(47, str.length() - 2)) < 0) {
            return null;
        }
        return str.substring(0, lastIndexOf + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0071, code lost:
        if (r6.charAt(r9 - 1) == '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b7, code lost:
        if (r6.charAt(r9 - 1) == '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00db, code lost:
        if (r6.charAt(r9 - 1) == '.') goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m2922d(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.C20977w.m2922d(java.lang.String):java.lang.String");
    }

    /* renamed from: e */
    public static String m2921e(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt == '/') {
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
        stringBuffer.append((CharSequence) str, 0, i);
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt2 = str.charAt(i);
            if (charAt2 != '/') {
                if (charAt2 == '?') {
                    stringBuffer.append((CharSequence) str, i, length);
                    break;
                }
                stringBuffer.append(charAt2);
                i2 = 0;
            } else {
                i2++;
                if (i2 == 0) {
                    stringBuffer.append(charAt2);
                }
            }
            i++;
        }
        return stringBuffer.toString();
    }

    /* renamed from: f */
    public static boolean m2920f(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == ':') {
                return true;
            }
            if ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && (i <= 0 || !((charAt >= '0' && charAt <= '9') || charAt == '.' || charAt == '+' || charAt == '-')))) {
                break;
            }
        }
        return false;
    }
}
