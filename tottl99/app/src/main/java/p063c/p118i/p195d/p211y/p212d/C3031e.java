package p063c.p118i.p195d.p211y.p212d;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.EnumC2942d;
import p063c.p118i.p195d.p211y.C3026c;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: c.i.d.y.d.e */
/* loaded from: classes.dex */
final class C3031e {

    /* renamed from: a */
    private static final char[] f12747a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: b */
    private static final char[] f12748b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: c */
    private static final BigInteger[] f12749c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.y.d.e$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3032a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12750a;

        static {
            int[] iArr = new int[EnumC3033b.values().length];
            f12750a = iArr;
            try {
                iArr[EnumC3033b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12750a[EnumC3033b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12750a[EnumC3033b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12750a[EnumC3033b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12750a[EnumC3033b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12750a[EnumC3033b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.y.d.e$b */
    /* loaded from: classes.dex */
    public enum EnumC3033b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f12749c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = valueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f12749c;
            if (i < bigIntegerArr2.length) {
                bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(valueOf);
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0021 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m14443a(int i, int[] iArr, Charset charset, int i2, StringBuilder sb) {
        int i3;
        int i4;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        long j = 900;
        int i5 = 6;
        if (i == 901) {
            int[] iArr2 = new int[6];
            int i6 = i2 + 1;
            int i7 = iArr[i2];
            boolean z = false;
            while (true) {
                i3 = 0;
                long j2 = 0;
                while (i6 < iArr[0] && !z) {
                    int i8 = i3 + 1;
                    iArr2[i3] = i7;
                    j2 = (j2 * j) + i7;
                    int i9 = i6 + 1;
                    i7 = iArr[i6];
                    if (i7 != 928) {
                        switch (i7) {
                            case IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR /* 900 */:
                            case IMediaPlayer.f31222x55083938 /* 901 */:
                            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                                break;
                            default:
                                switch (i7) {
                                    case 922:
                                    case 923:
                                    case 924:
                                        break;
                                    default:
                                        if (i8 % 5 != 0 || i8 <= 0) {
                                            i7 = i7;
                                            i6 = i9;
                                            i3 = i8;
                                            j = 900;
                                            i5 = 6;
                                        } else {
                                            int i10 = 0;
                                            while (i10 < i5) {
                                                byteArrayOutputStream.write((byte) (j2 >> ((5 - i10) * 8)));
                                                i10++;
                                                i7 = i7;
                                                i5 = 6;
                                            }
                                            i6 = i9;
                                            j = 900;
                                        }
                                }
                        }
                    }
                    i6 = i9 - 1;
                    i7 = i7;
                    i3 = i8;
                    j = 900;
                    i5 = 6;
                    z = true;
                }
            }
            if (i6 == iArr[0] && i7 < 900) {
                iArr2[i3] = i7;
                i3++;
            }
            for (int i11 = 0; i11 < i3; i11++) {
                byteArrayOutputStream.write((byte) iArr2[i11]);
            }
            i4 = i6;
        } else if (i != 924) {
            i4 = i2;
        } else {
            i4 = i2;
            boolean z2 = false;
            while (true) {
                int i12 = 0;
                long j3 = 0;
                while (i4 < iArr[0] && !z2) {
                    int i13 = i4 + 1;
                    int i14 = iArr[i4];
                    if (i14 < 900) {
                        i12++;
                        j3 = (j3 * 900) + i14;
                    } else {
                        if (i14 != 928) {
                            switch (i14) {
                                default:
                                    switch (i14) {
                                    }
                                case IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR /* 900 */:
                                case IMediaPlayer.f31222x55083938 /* 901 */:
                                case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                                    i4 = i13 - 1;
                                    z2 = true;
                                    break;
                            }
                            if (i12 % 5 == 0 && i12 > 0) {
                                for (int i15 = 0; i15 < 6; i15++) {
                                    byteArrayOutputStream.write((byte) (j3 >> ((5 - i15) * 8)));
                                }
                            }
                        }
                        i4 = i13 - 1;
                        z2 = true;
                        if (i12 % 5 == 0) {
                        }
                    }
                    i4 = i13;
                    if (i12 % 5 == 0) {
                    }
                }
            }
        }
        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2943e m14444b(int[] iArr, String str) {
        int i;
        StringBuilder sb = new StringBuilder(iArr.length << 1);
        Charset charset = StandardCharsets.ISO_8859_1;
        int i2 = iArr[1];
        C3026c c3026c = new C3026c();
        int i3 = 2;
        while (i3 < iArr[0]) {
            if (i2 != 913) {
                switch (i2) {
                    case IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR /* 900 */:
                        i = m14449g(iArr, i3, sb);
                        break;
                    case IMediaPlayer.f31222x55083938 /* 901 */:
                        i = m14443a(i2, iArr, charset, i3, sb);
                        break;
                    case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                        i = m14448f(iArr, i3, sb);
                        break;
                    default:
                        switch (i2) {
                            case 922:
                            case 923:
                                throw C2919g.m13951a();
                            case 924:
                                break;
                            case 925:
                                i = i3 + 1;
                                break;
                            case 926:
                                i = i3 + 2;
                                break;
                            case 927:
                                i = i3 + 1;
                                charset = Charset.forName(EnumC2942d.getCharacterSetECIByValue(iArr[i3]).name());
                                break;
                            case 928:
                                i = m14446d(iArr, i3, c3026c);
                                break;
                            default:
                                i3--;
                                i = m14449g(iArr, i3, sb);
                                break;
                        }
                }
            } else {
                i = i3 + 1;
                sb.append((char) iArr[i3]);
            }
            if (i >= iArr.length) {
                throw C2919g.m13951a();
            }
            i3 = i + 1;
            i2 = iArr[i];
        }
        if (sb.length() != 0) {
            C2943e c2943e = new C2943e(null, sb.toString(), null, str);
            c2943e.mo10221m(c3026c);
            return c2943e;
        }
        throw C2919g.m13951a();
    }

    /* renamed from: c */
    private static String m14445c(int[] iArr, int i) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigInteger = bigInteger.add(f12749c[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw C2919g.m13951a();
    }

    /* renamed from: d */
    static int m14446d(int[] iArr, int i, C3026c c3026c) {
        if (i + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            int i2 = 0;
            while (i2 < 2) {
                iArr2[i2] = iArr[i];
                i2++;
                i++;
            }
            c3026c.mo10364j(Integer.parseInt(m14445c(iArr2, 2)));
            StringBuilder sb = new StringBuilder();
            int m14449g = m14449g(iArr, i, sb);
            c3026c.mo10358d(sb.toString());
            int i3 = iArr[m14449g] == 923 ? m14449g + 1 : -1;
            while (m14449g < iArr[0]) {
                int i4 = iArr[m14449g];
                if (i4 == 922) {
                    m14449g++;
                    c3026c.mo10361g(true);
                } else if (i4 != 923) {
                    throw C2919g.m13951a();
                } else {
                    int i5 = m14449g + 1;
                    switch (iArr[i5]) {
                        case 0:
                            StringBuilder sb2 = new StringBuilder();
                            m14449g = m14449g(iArr, i5 + 1, sb2);
                            c3026c.mo10359e(sb2.toString());
                            continue;
                        case 1:
                            StringBuilder sb3 = new StringBuilder();
                            m14449g = m14448f(iArr, i5 + 1, sb3);
                            c3026c.mo10363i(Integer.parseInt(sb3.toString()));
                            continue;
                        case 2:
                            StringBuilder sb4 = new StringBuilder();
                            m14449g = m14448f(iArr, i5 + 1, sb4);
                            c3026c.mo10366l(Long.parseLong(sb4.toString()));
                            continue;
                        case 3:
                            StringBuilder sb5 = new StringBuilder();
                            m14449g = m14449g(iArr, i5 + 1, sb5);
                            c3026c.mo10365k(sb5.toString());
                            continue;
                        case 4:
                            StringBuilder sb6 = new StringBuilder();
                            m14449g = m14449g(iArr, i5 + 1, sb6);
                            c3026c.mo10356b(sb6.toString());
                            continue;
                        case 5:
                            StringBuilder sb7 = new StringBuilder();
                            m14449g = m14448f(iArr, i5 + 1, sb7);
                            c3026c.mo10360f(Long.parseLong(sb7.toString()));
                            continue;
                        case 6:
                            StringBuilder sb8 = new StringBuilder();
                            m14449g = m14448f(iArr, i5 + 1, sb8);
                            c3026c.mo10357c(Integer.parseInt(sb8.toString()));
                            continue;
                        default:
                            throw C2919g.m13951a();
                    }
                }
            }
            if (i3 != -1) {
                int i6 = m14449g - i3;
                if (c3026c.mo10355a()) {
                    i6--;
                }
                c3026c.mo10362h(Arrays.copyOfRange(iArr, i3, i6 + i3));
            }
            return m14449g;
        }
        throw C2919g.m13951a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
        if (r4 != 900) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5 A[PHI: r0 
      PHI: (r0v2 c.i.d.y.d.e$b) = (r0v1 c.i.d.y.d.e$b), (r0v1 c.i.d.y.d.e$b), (r0v3 c.i.d.y.d.e$b), (r0v1 c.i.d.y.d.e$b), (r0v4 c.i.d.y.d.e$b), (r0v1 c.i.d.y.d.e$b), (r0v6 c.i.d.y.d.e$b), (r0v1 c.i.d.y.d.e$b), (r0v1 c.i.d.y.d.e$b), (r0v7 c.i.d.y.d.e$b), (r0v8 c.i.d.y.d.e$b) binds: [B:4:0x001b, B:54:0x008e, B:48:0x0099, B:46:0x007a, B:39:0x009c, B:35:0x0064, B:36:0x006b, B:29:0x00a1, B:27:0x0050, B:18:0x0068, B:17:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m14447e(int[] iArr, int[] iArr2, int i, StringBuilder sb) {
        int i2;
        int i3;
        EnumC3033b enumC3033b;
        EnumC3033b enumC3033b2 = EnumC3033b.ALPHA;
        EnumC3033b enumC3033b3 = enumC3033b2;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = iArr[i4];
            char c = ' ';
            switch (C3032a.f12750a[enumC3033b2.ordinal()]) {
                case 1:
                    if (i5 < 26) {
                        i3 = i5 + 65;
                        c = (char) i3;
                        break;
                    } else {
                        if (i5 != 900) {
                            if (i5 != 913) {
                                switch (i5) {
                                    case 26:
                                        break;
                                    case 27:
                                        enumC3033b2 = EnumC3033b.LOWER;
                                        c = 0;
                                        break;
                                    case 28:
                                        enumC3033b2 = EnumC3033b.MIXED;
                                        c = 0;
                                        break;
                                    case 29:
                                        enumC3033b = EnumC3033b.PUNCT_SHIFT;
                                        c = 0;
                                        EnumC3033b enumC3033b4 = enumC3033b;
                                        enumC3033b3 = enumC3033b2;
                                        enumC3033b2 = enumC3033b4;
                                        break;
                                    default:
                                        c = 0;
                                        break;
                                }
                            } else {
                                i2 = iArr2[i4];
                                sb.append((char) i2);
                                c = 0;
                            }
                        }
                        enumC3033b2 = EnumC3033b.ALPHA;
                        c = 0;
                    }
                    break;
                case 2:
                    if (i5 < 26) {
                        i3 = i5 + 97;
                        c = (char) i3;
                        break;
                    } else {
                        if (i5 != 900) {
                            if (i5 != 913) {
                                switch (i5) {
                                    case 27:
                                        enumC3033b = EnumC3033b.ALPHA_SHIFT;
                                        c = 0;
                                        EnumC3033b enumC3033b42 = enumC3033b;
                                        enumC3033b3 = enumC3033b2;
                                        enumC3033b2 = enumC3033b42;
                                        break;
                                }
                            } else {
                                i2 = iArr2[i4];
                                sb.append((char) i2);
                                c = 0;
                                break;
                            }
                        }
                        enumC3033b2 = EnumC3033b.ALPHA;
                        c = 0;
                    }
                    break;
                case 3:
                    if (i5 < 25) {
                        c = f12748b[i5];
                        break;
                    } else {
                        if (i5 != 900) {
                            if (i5 != 913) {
                                switch (i5) {
                                    case 25:
                                        enumC3033b2 = EnumC3033b.PUNCT;
                                        c = 0;
                                        break;
                                }
                            } else {
                                i2 = iArr2[i4];
                                sb.append((char) i2);
                                c = 0;
                            }
                        }
                        enumC3033b2 = EnumC3033b.ALPHA;
                        c = 0;
                    }
                    break;
                case 4:
                    if (i5 < 29) {
                        c = f12747a[i5];
                        break;
                    } else {
                        if (i5 != 29 && i5 != 900) {
                            if (i5 == 913) {
                                i2 = iArr2[i4];
                                sb.append((char) i2);
                            }
                            c = 0;
                            break;
                        }
                        enumC3033b2 = EnumC3033b.ALPHA;
                        c = 0;
                    }
                case 5:
                    if (i5 < 26) {
                        c = (char) (i5 + 65);
                    } else if (i5 != 26) {
                    }
                    enumC3033b2 = enumC3033b3;
                    break;
                case 6:
                    if (i5 < 29) {
                        c = f12747a[i5];
                        enumC3033b2 = enumC3033b3;
                        break;
                    } else {
                        if (i5 != 29 && i5 != 900) {
                            if (i5 == 913) {
                                sb.append((char) iArr2[i4]);
                            }
                            enumC3033b2 = enumC3033b3;
                            c = 0;
                            break;
                        }
                        enumC3033b2 = EnumC3033b.ALPHA;
                        c = 0;
                    }
            }
            if (c != 0) {
                sb.append(c);
            }
        }
    }

    /* renamed from: f */
    private static int m14448f(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i3 == iArr[0]) {
                z = true;
            }
            if (i4 < 900) {
                iArr2[i2] = i4;
                i2++;
            } else {
                if (i4 != 900 && i4 != 901 && i4 != 928) {
                    switch (i4) {
                    }
                }
                i3--;
                z = true;
            }
            if ((i2 % 15 == 0 || i4 == 902 || z) && i2 > 0) {
                sb.append(m14445c(iArr2, i2));
                i2 = 0;
            }
            i = i3;
        }
        return i;
    }

    /* renamed from: g */
    private static int m14449g(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[(iArr[0] - i) << 1];
        int[] iArr3 = new int[(iArr[0] - i) << 1];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i4 < 900) {
                iArr2[i2] = i4 / 30;
                iArr2[i2 + 1] = i4 % 30;
                i2 += 2;
            } else if (i4 != 913) {
                if (i4 != 928) {
                    switch (i4) {
                        case IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR /* 900 */:
                            iArr2[i2] = 900;
                            i2++;
                            break;
                        case IMediaPlayer.f31222x55083938 /* 901 */:
                        case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                            break;
                        default:
                            switch (i4) {
                            }
                    }
                }
                i = i3 - 1;
                z = true;
            } else {
                iArr2[i2] = 913;
                i = i3 + 1;
                iArr3[i2] = iArr[i3];
                i2++;
            }
            i = i3;
        }
        m14447e(iArr2, iArr3, i2, sb);
        return i;
    }
}
