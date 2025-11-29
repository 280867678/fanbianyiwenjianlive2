package p067e.p170j.p222b.p244u.p245c;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p067e.p170j.p222b.p226o.BitSource;
import p067e.p170j.p222b.p226o.C4673k;
import p067e.p170j.p222b.p226o.DecoderResult;

/* compiled from: DecodedBitStreamParser.java */
/* renamed from: e.j.b.u.c.c */
/* loaded from: classes.dex */
public final class C4687c {

    /* renamed from: a */
    public static final char[] f16983a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* compiled from: DecodedBitStreamParser.java */
    /* renamed from: e.j.b.u.c.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4688a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16984a = new int[Mode.values().length];

        static {
            try {
                f16984a[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16984a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16984a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16984a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16984a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16984a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16984a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16984a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16984a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f16984a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static DecoderResult m5255a(byte[] bArr, C4690g gVar, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        Mode forBits;
        Mode mode;
        BitSource cVar = new BitSource(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i = 1;
        ArrayList arrayList = new ArrayList(1);
        CharacterSetECI characterSetECI = null;
        boolean z = false;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            try {
                if (cVar.m5808a() < 4) {
                    forBits = Mode.TERMINATOR;
                } else {
                    forBits = Mode.forBits(cVar.m5807a(4));
                }
                switch (C4688a.f16984a[forBits.ordinal()]) {
                    case 5:
                        mode = forBits;
                        break;
                    case 6:
                    case 7:
                        mode = forBits;
                        z = true;
                        break;
                    case 8:
                        if (cVar.m5808a() >= 16) {
                            int a = cVar.m5807a(8);
                            i3 = cVar.m5807a(8);
                            i2 = a;
                            mode = forBits;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case 9:
                        characterSetECI = CharacterSetECI.getCharacterSetECIByValue(m5259a(cVar));
                        if (characterSetECI == null) {
                            throw FormatException.getFormatInstance();
                        }
                        mode = forBits;
                        break;
                    case 10:
                        int a2 = cVar.m5807a(4);
                        int a3 = cVar.m5807a(forBits.getCharacterCountBits(gVar));
                        if (a2 == i) {
                            m5258a(cVar, sb, a3);
                        }
                        mode = forBits;
                        break;
                    default:
                        int a4 = cVar.m5807a(forBits.getCharacterCountBits(gVar));
                        int i4 = C4688a.f16984a[forBits.ordinal()];
                        if (i4 != i) {
                            if (i4 != 2) {
                                if (i4 == 3) {
                                    mode = forBits;
                                    m5257a(cVar, sb, a4, characterSetECI, arrayList, map);
                                    break;
                                } else if (i4 == 4) {
                                    m5254b(cVar, sb, a4);
                                    mode = forBits;
                                    break;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            } else {
                                mode = forBits;
                                m5256a(cVar, sb, a4, z);
                                break;
                            }
                        } else {
                            mode = forBits;
                            m5253c(cVar, sb, a4);
                            break;
                        }
                }
                if (mode == Mode.TERMINATOR) {
                    return new DecoderResult(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, errorCorrectionLevel == null ? null : errorCorrectionLevel.toString(), i2, i3);
                }
                i = 1;
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* renamed from: b */
    public static void m5254b(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m5808a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m5807a(13);
                int i3 = (a % Opcodes.CHECKCAST) | ((a / Opcodes.CHECKCAST) << 8);
                int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "SJIS"));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: c */
    public static void m5253c(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (cVar.m5808a() >= 10) {
                int a = cVar.m5807a(10);
                if (a < 1000) {
                    sb.append(m5260a(a / 100));
                    sb.append(m5260a((a / 10) % 10));
                    sb.append(m5260a(a % 10));
                    i -= 3;
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 2) {
            if (cVar.m5808a() >= 7) {
                int a2 = cVar.m5807a(7);
                if (a2 < 100) {
                    sb.append(m5260a(a2 / 10));
                    sb.append(m5260a(a2 % 10));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        } else if (i != 1) {
        } else {
            if (cVar.m5808a() >= 4) {
                int a3 = cVar.m5807a(4);
                if (a3 < 10) {
                    sb.append(m5260a(a3));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    public static void m5258a(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m5808a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m5807a(13);
                int i3 = (a % 96) | ((a / 96) << 8);
                int i4 = i3 + (i3 < 959 ? 41377 : 42657);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "GB2312"));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    public static void m5257a(BitSource cVar, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        String str;
        if ((i << 3) <= cVar.m5808a()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) cVar.m5807a(8);
            }
            if (characterSetECI == null) {
                str = C4673k.m5771a(bArr, map);
            } else {
                str = characterSetECI.name();
            }
            try {
                sb.append(new String(bArr, str));
                collection.add(bArr);
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    public static char m5260a(int i) throws FormatException {
        char[] cArr = f16983a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    public static void m5256a(BitSource cVar, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (cVar.m5808a() >= 11) {
                int a = cVar.m5807a(11);
                sb.append(m5260a(a / 45));
                sb.append(m5260a(a % 45));
                i -= 2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 1) {
            if (cVar.m5808a() >= 6) {
                sb.append(m5260a(cVar.m5807a(6)));
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* renamed from: a */
    public static int m5259a(BitSource cVar) throws FormatException {
        int a = cVar.m5807a(8);
        if ((a & 128) == 0) {
            return a & 127;
        }
        if ((a & Opcodes.CHECKCAST) == 128) {
            return cVar.m5807a(8) | ((a & 63) << 8);
        }
        if ((a & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) == 192) {
            return cVar.m5807a(16) | ((a & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }
}
