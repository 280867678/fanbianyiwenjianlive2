package com.google.zxing.qrcode.decoder;

import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.C4630k;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlinx.coroutines.scheduling.C7427n;

/* compiled from: DecodedBitStreamParser.java */
/* renamed from: com.google.zxing.qrcode.decoder.d */
/* loaded from: classes2.dex */
final class C4672d {

    /* renamed from: a */
    private static final char[] f26519a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: b */
    private static final int f26520b = 1;

    private C4672d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static DecoderResult m14899a(byte[] bArr, C4675h hVar, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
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
                if (cVar.m15665c() < 4) {
                    mode = Mode.TERMINATOR;
                } else {
                    mode = Mode.forBits(cVar.m15667a(4));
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
                        if (cVar.m15665c() >= 16) {
                            int a = cVar.m15667a(8);
                            i3 = cVar.m15667a(8);
                            i2 = a;
                            mode2 = mode;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case ECI:
                        characterSetECI = CharacterSetECI.getCharacterSetECIByValue(m14903a(cVar));
                        if (characterSetECI != null) {
                            mode2 = mode;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case HANZI:
                        int a2 = cVar.m15667a(4);
                        int a3 = cVar.m15667a(mode.getCharacterCountBits(hVar));
                        if (a2 != i) {
                            mode2 = mode;
                            break;
                        } else {
                            m14902a(cVar, sb, a3);
                            mode2 = mode;
                            break;
                        }
                    default:
                        int a4 = cVar.m15667a(mode.getCharacterCountBits(hVar));
                        switch (mode) {
                            case NUMERIC:
                                mode2 = mode;
                                m14897c(cVar, sb, a4);
                                break;
                            case ALPHANUMERIC:
                                mode2 = mode;
                                m14900a(cVar, sb, a4, z);
                                break;
                            case BYTE:
                                mode2 = mode;
                                m14901a(cVar, sb, a4, characterSetECI, arrayList, map);
                                break;
                            case KANJI:
                                m14898b(cVar, sb, a4);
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
    private static void m14902a(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m15665c()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m15667a(13);
                int i3 = (a % 96) | ((a / 96) << 8);
                int i4 = i3 + (i3 < 959 ? 41377 : 42657);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, C4630k.f25935b));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: b */
    private static void m14898b(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m15665c()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m15667a(13);
                int i3 = (a % PsExtractor.f17126f) | ((a / PsExtractor.f17126f) << 8);
                int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, C4630k.f25934a));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private static void m14901a(BitSource cVar, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        String str;
        if ((i << 3) <= cVar.m15665c()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) cVar.m15667a(8);
            }
            if (characterSetECI == null) {
                str = C4630k.m15626a(bArr, map);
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
    private static char m14904a(int i) throws FormatException {
        char[] cArr = f26519a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static void m14900a(BitSource cVar, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (cVar.m15665c() >= 11) {
                int a = cVar.m15667a(11);
                sb.append(m14904a(a / 45));
                sb.append(m14904a(a % 45));
                i -= 2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 1) {
            if (cVar.m15665c() >= 6) {
                sb.append(m14904a(cVar.m15667a(6)));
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
    private static void m14897c(BitSource cVar, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (cVar.m15665c() >= 10) {
                int a = cVar.m15667a(10);
                if (a < 1000) {
                    sb.append(m14904a(a / 100));
                    sb.append(m14904a((a / 10) % 10));
                    sb.append(m14904a(a % 10));
                    i -= 3;
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 2) {
            if (cVar.m15665c() >= 7) {
                int a2 = cVar.m15667a(7);
                if (a2 < 100) {
                    sb.append(m14904a(a2 / 10));
                    sb.append(m14904a(a2 % 10));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        } else if (i != 1) {
        } else {
            if (cVar.m15665c() >= 4) {
                int a3 = cVar.m15667a(4);
                if (a3 < 10) {
                    sb.append(m14904a(a3));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private static int m14903a(BitSource cVar) throws FormatException {
        int a = cVar.m15667a(8);
        if ((a & 128) == 0) {
            return a & C7427n.f36217c;
        }
        if ((a & PsExtractor.f17126f) == 128) {
            return cVar.m15667a(8) | ((a & 63) << 8);
        }
        if ((a & 224) == 192) {
            return cVar.m15667a(16) | ((a & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }
}
