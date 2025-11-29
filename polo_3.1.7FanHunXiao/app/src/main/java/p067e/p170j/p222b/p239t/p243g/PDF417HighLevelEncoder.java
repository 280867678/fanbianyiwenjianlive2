package p067e.p170j.p222b.p239t.p243g;

import com.flurry.android.Constants;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.pdf417.encoder.Compaction;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.cos.xml.p039s3.Base64Codec;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: e.j.b.t.g.f */
/* loaded from: classes.dex */
public final class PDF417HighLevelEncoder {

    /* renamed from: a */
    public static final byte[] f16969a = {48, 49, 50, 51, 52, 53, 54, 55, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, Base64Codec.PAD, 94, 0, 32, 0, 0, 0};

    /* renamed from: b */
    public static final byte[] f16970b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, PublicSuffixDatabase.EXCEPTION_MARKER, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, MaterialProgressDrawable.CIRCLE_DIAMETER, 41, 63, 123, 125, 39, 0};

    /* renamed from: c */
    public static final byte[] f16971c = new byte[128];

    /* renamed from: d */
    public static final byte[] f16972d = new byte[128];

    /* renamed from: e */
    public static final Charset f16973e = StandardCharsets.ISO_8859_1;

    /* compiled from: PDF417HighLevelEncoder.java */
    /* renamed from: e.j.b.t.g.f$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4684a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16974a = new int[Compaction.values().length];

        static {
            try {
                f16974a[Compaction.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16974a[Compaction.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16974a[Compaction.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        Arrays.fill(f16971c, (byte) -1);
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = f16969a;
            if (i2 >= bArr.length) {
                break;
            }
            byte b = bArr[i2];
            if (b > 0) {
                f16971c[b] = (byte) i2;
            }
            i2++;
        }
        Arrays.fill(f16972d, (byte) -1);
        while (true) {
            byte[] bArr2 = f16970b;
            if (i < bArr2.length) {
                byte b2 = bArr2[i];
                if (b2 > 0) {
                    f16972d[b2] = (byte) i;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static String m5283a(String str, Compaction compaction, Charset charset) throws WriterException {
        CharacterSetECI characterSetECIByName;
        StringBuilder sb = new StringBuilder(str.length());
        if (charset == null) {
            charset = f16973e;
        } else if (!f16973e.equals(charset) && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(charset.name())) != null) {
            m5288a(characterSetECIByName.getValue(), sb);
        }
        int length = str.length();
        int i = C4684a.f16974a[compaction.ordinal()];
        if (i == 1) {
            m5286a(str, 0, length, sb, 0);
        } else if (i == 2) {
            byte[] bytes = str.getBytes(charset);
            m5282a(bytes, 0, bytes.length, 1, sb);
        } else if (i != 3) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < length) {
                int a = m5287a(str, i2);
                if (a >= 13) {
                    sb.append((char) 902);
                    m5285a(str, i2, a, sb);
                    i2 += a;
                    i3 = 0;
                    i4 = 2;
                } else {
                    int b = m5280b(str, i2);
                    if (b >= 5 || a == length) {
                        if (i4 != 0) {
                            sb.append((char) 900);
                            i3 = 0;
                            i4 = 0;
                        }
                        i3 = m5286a(str, i2, b, sb, i3);
                        i2 += b;
                    } else {
                        int a2 = m5284a(str, i2, charset);
                        if (a2 == 0) {
                            a2 = 1;
                        }
                        int i5 = a2 + i2;
                        byte[] bytes2 = str.substring(i2, i5).getBytes(charset);
                        if (bytes2.length == 1 && i4 == 0) {
                            m5282a(bytes2, 0, 1, 0, sb);
                        } else {
                            m5282a(bytes2, 0, bytes2.length, i4, sb);
                            i3 = 0;
                            i4 = 1;
                        }
                        i2 = i5;
                    }
                }
            }
        } else {
            sb.append((char) 902);
            m5285a(str, 0, length, sb);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m5289a(char c) {
        if (c != ' ') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        return (r1 - r7) - r3;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m5280b(java.lang.CharSequence r6, int r7) {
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
            boolean r5 = m5279c(r2)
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
            boolean r2 = m5276f(r2)
            if (r2 == 0) goto L_0x0037
            int r1 = r1 + 1
            goto L_0x0005
        L_0x0037:
            int r1 = r1 - r7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p239t.p243g.PDF417HighLevelEncoder.m5280b(java.lang.CharSequence, int):int");
    }

    /* renamed from: b */
    public static boolean m5281b(char c) {
        if (c != ' ') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m5279c(char c) {
        return c >= '0' && c <= '9';
    }

    /* renamed from: d */
    public static boolean m5278d(char c) {
        return f16971c[c] != -1;
    }

    /* renamed from: e */
    public static boolean m5277e(char c) {
        return f16972d[c] != -1;
    }

    /* renamed from: f */
    public static boolean m5276f(char c) {
        if (c == '\t' || c == '\n' || c == '\r') {
            return true;
        }
        return c >= ' ' && c <= '~';
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00f6 A[EDGE_INSN: B:92:0x00f6->B:55:0x00f6 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0011 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m5286a(java.lang.CharSequence r16, int r17, int r18, java.lang.StringBuilder r19, int r20) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p239t.p243g.PDF417HighLevelEncoder.m5286a(java.lang.CharSequence, int, int, java.lang.StringBuilder, int):int");
    }

    /* renamed from: a */
    public static void m5282a(byte[] bArr, int i, int i2, int i3, StringBuilder sb) {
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
                    j = (j << 8) + (bArr[i4 + i5] & Constants.UNKNOWN);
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
            sb.append((char) (bArr[i4] & Constants.UNKNOWN));
            i4++;
        }
    }

    /* renamed from: a */
    public static void m5285a(String str, int i, int i2, StringBuilder sb) {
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

    /* renamed from: a */
    public static int m5287a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char charAt = charSequence.charAt(i);
            while (m5279c(charAt) && i < length) {
                i2++;
                i++;
                if (i < length) {
                    charAt = charSequence.charAt(i);
                }
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        return r1 - r6;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m5284a(java.lang.String r5, int r6, java.nio.charset.Charset r7) throws com.google.zxing.WriterException {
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
            boolean r2 = m5279c(r2)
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p239t.p243g.PDF417HighLevelEncoder.m5284a(java.lang.String, int, java.nio.charset.Charset):int");
    }

    /* renamed from: a */
    public static void m5288a(int i, StringBuilder sb) throws WriterException {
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
