package com.google.zxing.pdf417.encoder;

import com.alibaba.fastjson.parser.JSONLexer;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* renamed from: com.google.zxing.pdf417.encoder.f */
/* loaded from: classes2.dex */
final class PDF417HighLevelEncoder {

    /* renamed from: a */
    private static final int f26423a = 0;

    /* renamed from: b */
    private static final int f26424b = 1;

    /* renamed from: c */
    private static final int f26425c = 2;

    /* renamed from: d */
    private static final int f26426d = 0;

    /* renamed from: e */
    private static final int f26427e = 1;

    /* renamed from: f */
    private static final int f26428f = 2;

    /* renamed from: g */
    private static final int f26429g = 3;

    /* renamed from: h */
    private static final int f26430h = 900;

    /* renamed from: i */
    private static final int f26431i = 901;

    /* renamed from: j */
    private static final int f26432j = 902;

    /* renamed from: k */
    private static final int f26433k = 913;

    /* renamed from: l */
    private static final int f26434l = 924;

    /* renamed from: m */
    private static final int f26435m = 925;

    /* renamed from: n */
    private static final int f26436n = 926;

    /* renamed from: o */
    private static final int f26437o = 927;

    /* renamed from: p */
    private static final byte[] f26438p = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* renamed from: q */
    private static final byte[] f26439q = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* renamed from: r */
    private static final byte[] f26440r = new byte[128];

    /* renamed from: s */
    private static final byte[] f26441s = new byte[128];

    /* renamed from: t */
    private static final Charset f26442t = StandardCharsets.ISO_8859_1;

    /* renamed from: a */
    private static boolean m15057a(char c) {
        return c >= '0' && c <= '9';
    }

    /* renamed from: b */
    private static boolean m15049b(char c) {
        if (c != ' ') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m15047c(char c) {
        if (c != ' ') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* renamed from: f */
    private static boolean m15044f(char c) {
        if (c == '\t' || c == '\n' || c == '\r') {
            return true;
        }
        return c >= ' ' && c <= '~';
    }

    static {
        Arrays.fill(f26440r, (byte) -1);
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = f26438p;
            if (i2 >= bArr.length) {
                break;
            }
            byte b = bArr[i2];
            if (b > 0) {
                f26440r[b] = (byte) i2;
            }
            i2++;
        }
        Arrays.fill(f26441s, (byte) -1);
        while (true) {
            byte[] bArr2 = f26439q;
            if (i < bArr2.length) {
                byte b2 = bArr2[i];
                if (b2 > 0) {
                    f26441s[b2] = (byte) i;
                }
                i++;
            } else {
                return;
            }
        }
    }

    private PDF417HighLevelEncoder() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m15051a(String str, Compaction compaction, Charset charset) throws WriterException {
        CharacterSetECI characterSetECIByName;
        StringBuilder sb = new StringBuilder(str.length());
        if (charset == null) {
            charset = f26442t;
        } else if (!f26442t.equals(charset) && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(charset.name())) != null) {
            m15056a(characterSetECIByName.getValue(), sb);
        }
        int length = str.length();
        switch (compaction) {
            case TEXT:
                m15054a(str, 0, length, sb, 0);
                break;
            case BYTE:
                byte[] bytes = str.getBytes(charset);
                m15050a(bytes, 0, bytes.length, 1, sb);
                break;
            case NUMERIC:
                sb.append((char) 902);
                m15053a(str, 0, length, sb);
                break;
            default:
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (i < length) {
                    int a = m15055a(str, i);
                    if (a >= 13) {
                        sb.append((char) 902);
                        i3 = 2;
                        m15053a(str, i, a, sb);
                        i += a;
                        i2 = 0;
                    } else {
                        int b = m15048b(str, i);
                        if (b >= 5 || a == length) {
                            if (i3 != 0) {
                                sb.append((char) 900);
                                i2 = 0;
                                i3 = 0;
                            }
                            i2 = m15054a(str, i, b, sb, i2);
                            i += b;
                        } else {
                            int a2 = m15052a(str, i, charset);
                            if (a2 == 0) {
                                a2 = 1;
                            }
                            int i4 = a2 + i;
                            byte[] bytes2 = str.substring(i, i4).getBytes(charset);
                            if (bytes2.length == 1 && i3 == 0) {
                                m15050a(bytes2, 0, 1, 0, sb);
                            } else {
                                m15050a(bytes2, 0, bytes2.length, i3, sb);
                                i2 = 0;
                                i3 = 1;
                            }
                            i = i4;
                        }
                    }
                }
                break;
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static int m15054a(CharSequence charSequence, int i, int i2, StringBuilder sb, int i3) {
        StringBuilder sb2 = new StringBuilder(i2);
        int i4 = i3;
        int i5 = 0;
        while (true) {
            int i6 = i + i5;
            char charAt = charSequence.charAt(i6);
            switch (i4) {
                case 0:
                    if (m15049b(charAt)) {
                        if (charAt == ' ') {
                            sb2.append(JSONLexer.f10722a);
                            break;
                        } else {
                            sb2.append((char) (charAt - 'A'));
                            break;
                        }
                    } else if (m15047c(charAt)) {
                        sb2.append((char) 27);
                        i4 = 1;
                        continue;
                    } else if (!m15046d(charAt)) {
                        sb2.append((char) 29);
                        sb2.append((char) f26441s[charAt]);
                        break;
                    } else {
                        sb2.append((char) 28);
                        i4 = 2;
                    }
                case 1:
                    if (m15047c(charAt)) {
                        if (charAt == ' ') {
                            sb2.append(JSONLexer.f10722a);
                            break;
                        } else {
                            sb2.append((char) (charAt - 'a'));
                            break;
                        }
                    } else if (m15049b(charAt)) {
                        sb2.append((char) 27);
                        sb2.append((char) (charAt - 'A'));
                        break;
                    } else if (!m15046d(charAt)) {
                        sb2.append((char) 29);
                        sb2.append((char) f26441s[charAt]);
                        break;
                    } else {
                        sb2.append((char) 28);
                        i4 = 2;
                        continue;
                    }
                case 2:
                    if (m15046d(charAt)) {
                        sb2.append((char) f26440r[charAt]);
                        break;
                    } else if (m15049b(charAt)) {
                        sb2.append((char) 28);
                        i4 = 0;
                        continue;
                    } else if (m15047c(charAt)) {
                        sb2.append((char) 27);
                        i4 = 1;
                    } else {
                        int i7 = i6 + 1;
                        if (i7 >= i2 || !m15045e(charSequence.charAt(i7))) {
                            sb2.append((char) 29);
                            sb2.append((char) f26441s[charAt]);
                            break;
                        } else {
                            i4 = 3;
                            sb2.append((char) 25);
                        }
                    }
                    break;
                default:
                    if (m15045e(charAt)) {
                        sb2.append((char) f26441s[charAt]);
                        break;
                    } else {
                        sb2.append((char) 29);
                        i4 = 0;
                        continue;
                    }
            }
            i5++;
            if (i5 >= i2) {
                int length = sb2.length();
                char c = 0;
                for (int i8 = 0; i8 < length; i8++) {
                    if (i8 % 2 != 0) {
                        c = (char) ((c * 30) + sb2.charAt(i8));
                        sb.append(c);
                    } else {
                        c = sb2.charAt(i8);
                    }
                }
                if (length % 2 != 0) {
                    sb.append((char) ((c * 30) + 29));
                }
                return i4;
            }
        }
    }

    /* renamed from: a */
    private static void m15050a(byte[] bArr, int i, int i2, int i3, StringBuilder sb) {
        int i4;
        if (i2 == 1 && i3 == 0) {
            sb.append((char) 913);
        } else if (i2 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        if (i2 >= 6) {
            char[] cArr = new char[5];
            i4 = i;
            while ((i + i2) - i4 >= 6) {
                long j = 0;
                for (int i5 = 0; i5 < 6; i5++) {
                    j = (j << 8) + (bArr[i4 + i5] & 255);
                }
                for (int i6 = 0; i6 < 5; i6++) {
                    cArr[i6] = (char) (j % 900);
                    j /= 900;
                }
                for (int i7 = 4; i7 >= 0; i7--) {
                    sb.append(cArr[i7]);
                }
                i4 += 6;
            }
        } else {
            i4 = i;
        }
        while (i4 < i + i2) {
            sb.append((char) (bArr[i4] & 255));
            i4++;
        }
    }

    /* renamed from: a */
    private static void m15053a(String str, int i, int i2, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i2 / 3) + 1);
        BigInteger valueOf = BigInteger.valueOf(900L);
        BigInteger valueOf2 = BigInteger.valueOf(0L);
        int i3 = 0;
        while (i3 < i2) {
            sb2.setLength(0);
            int min = Math.min(44, i2 - i3);
            StringBuilder sb3 = new StringBuilder("1");
            int i4 = i + i3;
            sb3.append(str.substring(i4, i4 + min));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(valueOf).intValue());
                bigInteger = bigInteger.divide(valueOf);
            } while (!bigInteger.equals(valueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i3 += min;
        }
    }

    /* renamed from: d */
    private static boolean m15046d(char c) {
        return f26440r[c] != -1;
    }

    /* renamed from: e */
    private static boolean m15045e(char c) {
        return f26441s[c] != -1;
    }

    /* renamed from: a */
    private static int m15055a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char charAt = charSequence.charAt(i);
            while (m15057a(charAt) && i < length) {
                i2++;
                i++;
                if (i < length) {
                    charAt = charSequence.charAt(i);
                }
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        return (r1 - r7) - r3;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m15048b(java.lang.CharSequence r6, int r7) {
        /*
            int r0 = r6.length()
            r1 = r7
        L_0x0005:
            if (r1 >= r0) goto L_0x0037
            char r2 = r6.charAt(r1)
            r3 = 0
        L_0x000c:
            r4 = 13
            if (r3 >= r4) goto L_0x0023
            boolean r5 = m15057a(r2)
            if (r5 == 0) goto L_0x0023
            if (r1 >= r0) goto L_0x0023
            int r3 = r3 + 1
            int r1 = r1 + 1
            if (r1 >= r0) goto L_0x000c
            char r2 = r6.charAt(r1)
            goto L_0x000c
        L_0x0023:
            if (r3 < r4) goto L_0x0028
            int r1 = r1 - r7
            int r1 = r1 - r3
            return r1
        L_0x0028:
            if (r3 > 0) goto L_0x0005
            char r2 = r6.charAt(r1)
            boolean r2 = m15044f(r2)
            if (r2 == 0) goto L_0x0037
            int r1 = r1 + 1
            goto L_0x0005
        L_0x0037:
            int r1 = r1 - r7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.m15048b(java.lang.CharSequence, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        return r1 - r6;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m15052a(java.lang.String r5, int r6, java.nio.charset.Charset r7) throws com.google.zxing.WriterException {
        /*
            java.nio.charset.CharsetEncoder r7 = r7.newEncoder()
            int r0 = r5.length()
            r1 = r6
        L_0x0009:
            if (r1 >= r0) goto L_0x0057
            char r2 = r5.charAt(r1)
            r3 = 0
        L_0x0010:
            r4 = 13
            if (r3 >= r4) goto L_0x0025
            boolean r2 = m15057a(r2)
            if (r2 == 0) goto L_0x0025
            int r3 = r3 + 1
            int r2 = r1 + r3
            if (r2 >= r0) goto L_0x0025
            char r2 = r5.charAt(r2)
            goto L_0x0010
        L_0x0025:
            if (r3 < r4) goto L_0x0029
            int r1 = r1 - r6
            return r1
        L_0x0029:
            char r2 = r5.charAt(r1)
            boolean r3 = r7.canEncode(r2)
            if (r3 == 0) goto L_0x0036
            int r1 = r1 + 1
            goto L_0x0009
        L_0x0036:
            com.google.zxing.WriterException r5 = new com.google.zxing.WriterException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Non-encodable character detected: "
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r7 = " (Unicode: "
            r6.append(r7)
            r6.append(r2)
            r7 = 41
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L_0x0057:
            int r1 = r1 - r6
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.m15052a(java.lang.String, int, java.nio.charset.Charset):int");
    }

    /* renamed from: a */
    private static void m15056a(int i, StringBuilder sb) throws WriterException {
        if (i >= 0 && i < 900) {
            sb.append((char) 927);
            sb.append((char) i);
        } else if (i < 810900) {
            sb.append((char) 926);
            sb.append((char) ((i / 900) - 1));
            sb.append((char) (i % 900));
        } else if (i < 811800) {
            sb.append((char) 925);
            sb.append((char) (810900 - i));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(i)));
        }
    }
}
