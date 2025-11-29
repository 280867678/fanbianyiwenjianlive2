package com.google.zxing.qrcode.decoder;

import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.C4267k;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlinx.coroutines.scheduling.C6359n;

/* compiled from: DecodedBitStreamParser.java */
/* renamed from: com.google.zxing.qrcode.decoder.d */
/* loaded from: classes.dex */
final class C4309d {

    /* renamed from: a */
    private static final char[] f24493a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: b */
    private static final int f24494b = 1;

    private C4309d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static DecoderResult m12314a(byte[] bArr, C4312h hVar, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        Mode mode;
        Mode mode2;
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
                if (cVar.m13080c() < 4) {
                    mode = Mode.TERMINATOR;
                } else {
                    mode = Mode.forBits(cVar.m13082a(4));
                }
                switch (mode) {
                    case TERMINATOR:
                        mode2 = mode;
                        break;
                    case FNC1_FIRST_POSITION:
                    case FNC1_SECOND_POSITION:
                        mode2 = mode;
                        z = true;
                        break;
                    case STRUCTURED_APPEND:
                        if (cVar.m13080c() >= 16) {
                            int a = cVar.m13082a(8);
                            i3 = cVar.m13082a(8);
                            i2 = a;
                            mode2 = mode;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case ECI:
                        characterSetECI = CharacterSetECI.getCharacterSetECIByValue(m12318a(cVar));
                        if (characterSetECI != null) {
                            mode2 = mode;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case HANZI:
                        int a2 = cVar.m13082a(4);
                        int a3 = cVar.m13082a(mode.getCharacterCountBits(hVar));
                        if (a2 != i) {
                            mode2 = mode;
                            break;
                        } else {
                            m12317a(cVar, sb, a3);
                            mode2 = mode;
                            break;
                        }
                    default:
                        int a4 = cVar.m13082a(mode.getCharacterCountBits(hVar));
                        switch (mode) {
                            case NUMERIC:
                                mode2 = mode;
                                m12312c(cVar, sb, a4);
                                break;
                            case ALPHANUMERIC:
                                mode2 = mode;
                                m12315a(cVar, sb, a4, z);
                                break;
                            case BYTE:
                                mode2 = mode;
                                m12316a(cVar, sb, a4, characterSetECI, arrayList, map);
                                break;
                            case KANJI:
                                m12313b(cVar, sb, a4);
                                mode2 = mode;
                                break;
                            default:
                                throw FormatException.getFormatInstance();
                        }
                }
                if (mode2 == Mode.TERMINATOR) {
                    return new DecoderResult(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, errorCorrectionLevel == null ? null : errorCorrectionLevel.toString(), i2, i3);
                }
                i = 1;
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* renamed from: a */
    private static void m12317a(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m13080c()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m13082a(13);
                int i3 = (a % 96) | ((a / 96) << 8);
                int i4 = i3 + (i3 < 959 ? 41377 : 42657);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, C4267k.f23909b));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: b */
    private static void m12313b(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m13080c()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m13082a(13);
                int i3 = (a % PsExtractor.f15100f) | ((a / PsExtractor.f15100f) << 8);
                int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, C4267k.f23908a));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private static void m12316a(BitSource cVar, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        String str;
        if ((i << 3) <= cVar.m13080c()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) cVar.m13082a(8);
            }
            if (characterSetECI == null) {
                str = C4267k.m13041a(bArr, map);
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
    private static char m12319a(int i) throws FormatException {
        char[] cArr = f24493a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static void m12315a(BitSource cVar, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (cVar.m13080c() >= 11) {
                int a = cVar.m13082a(11);
                sb.append(m12319a(a / 45));
                sb.append(m12319a(a % 45));
                i -= 2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 1) {
            if (cVar.m13080c() >= 6) {
                sb.append(m12319a(cVar.m13082a(6)));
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

    /* renamed from: c */
    private static void m12312c(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (cVar.m13080c() >= 10) {
                int a = cVar.m13082a(10);
                if (a < 1000) {
                    sb.append(m12319a(a / 100));
                    sb.append(m12319a((a / 10) % 10));
                    sb.append(m12319a(a % 10));
                    i -= 3;
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 2) {
            if (cVar.m13080c() >= 7) {
                int a2 = cVar.m13082a(7);
                if (a2 < 100) {
                    sb.append(m12319a(a2 / 10));
                    sb.append(m12319a(a2 % 10));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        } else if (i != 1) {
        } else {
            if (cVar.m13080c() >= 4) {
                int a3 = cVar.m13082a(4);
                if (a3 < 10) {
                    sb.append(m12319a(a3));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private static int m12318a(BitSource cVar) throws FormatException {
        int a = cVar.m13082a(8);
        if ((a & 128) == 0) {
            return a & C6359n.f32699c;
        }
        if ((a & PsExtractor.f15100f) == 128) {
            return cVar.m13082a(8) | ((a & 63) << 8);
        }
        if ((a & 224) == 192) {
            return cVar.m13082a(16) | ((a & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }
}
