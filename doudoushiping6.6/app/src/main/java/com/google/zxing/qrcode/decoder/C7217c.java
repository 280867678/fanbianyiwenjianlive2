package com.google.zxing.qrcode.decoder;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.C7062c;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.C7070k;
import com.google.zxing.common.CharacterSetECI;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.decoder.c */
/* loaded from: classes4.dex */
final class C7217c {

    /* renamed from: a */
    private static final char[] f23810a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: b */
    private static final int f23811b = 1;

    private C7217c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C7063d m46054a(byte[] bArr, C7222g gVar, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        Mode forBits;
        Mode mode;
        C7062c cVar = new C7062c(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i = 1;
        ArrayList arrayList = new ArrayList(1);
        CharacterSetECI characterSetECI = null;
        boolean z = false;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            try {
                if (cVar.m46769c() < 4) {
                    forBits = Mode.TERMINATOR;
                } else {
                    forBits = Mode.forBits(cVar.m46771a(4));
                }
                Mode mode2 = forBits;
                switch (mode2) {
                    case TERMINATOR:
                        mode = mode2;
                        break;
                    case FNC1_FIRST_POSITION:
                    case FNC1_SECOND_POSITION:
                        mode = mode2;
                        z = true;
                        break;
                    case STRUCTURED_APPEND:
                        if (cVar.m46769c() >= 16) {
                            int a = cVar.m46771a(8);
                            i3 = cVar.m46771a(8);
                            i2 = a;
                            mode = mode2;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case ECI:
                        characterSetECI = CharacterSetECI.getCharacterSetECIByValue(m46058a(cVar));
                        if (characterSetECI == null) {
                            throw FormatException.getFormatInstance();
                        }
                        mode = mode2;
                        break;
                    case HANZI:
                        int a2 = cVar.m46771a(4);
                        int a3 = cVar.m46771a(mode2.getCharacterCountBits(gVar));
                        if (a2 == i) {
                            m46057a(cVar, sb, a3);
                        }
                        mode = mode2;
                        break;
                    default:
                        int a4 = cVar.m46771a(mode2.getCharacterCountBits(gVar));
                        int i4 = C72181.f23812a[mode2.ordinal()];
                        if (i4 != i) {
                            if (i4 != 2) {
                                if (i4 == 3) {
                                    mode = mode2;
                                    m46056a(cVar, sb, a4, characterSetECI, arrayList, map);
                                    break;
                                } else if (i4 == 4) {
                                    m46053b(cVar, sb, a4);
                                    mode = mode2;
                                    break;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            } else {
                                mode = mode2;
                                m46055a(cVar, sb, a4, z);
                                break;
                            }
                        } else {
                            mode = mode2;
                            m46052c(cVar, sb, a4);
                            break;
                        }
                }
                if (mode == Mode.TERMINATOR) {
                    return new C7063d(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, errorCorrectionLevel == null ? null : errorCorrectionLevel.toString(), i2, i3);
                }
                i = 1;
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* renamed from: a */
    private static void m46057a(C7062c cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m46769c()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m46771a(13);
                int i3 = (a % 96) | ((a / 96) << 8);
                int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, C7070k.f23263b));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: b */
    private static void m46053b(C7062c cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 <= cVar.m46769c()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a = cVar.m46771a(13);
                int i3 = (a % 192) | ((a / 192) << 8);
                int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, C7070k.f23262a));
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private static void m46056a(C7062c cVar, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        String str;
        if ((i << 3) <= cVar.m46769c()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) cVar.m46771a(8);
            }
            if (characterSetECI == null) {
                str = C7070k.m46730a(bArr, map);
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
    private static char m46059a(int i) throws FormatException {
        char[] cArr = f23810a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static void m46055a(C7062c cVar, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (cVar.m46769c() >= 11) {
                int a = cVar.m46771a(11);
                sb.append(m46059a(a / 45));
                sb.append(m46059a(a % 45));
                i -= 2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 1) {
            if (cVar.m46769c() >= 6) {
                sb.append(m46059a(cVar.m46771a(6)));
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
    private static void m46052c(C7062c cVar, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (cVar.m46769c() >= 10) {
                int a = cVar.m46771a(10);
                if (a < 1000) {
                    sb.append(m46059a(a / 100));
                    sb.append(m46059a((a / 10) % 10));
                    sb.append(m46059a(a % 10));
                    i -= 3;
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 2) {
            if (cVar.m46769c() >= 7) {
                int a2 = cVar.m46771a(7);
                if (a2 < 100) {
                    sb.append(m46059a(a2 / 10));
                    sb.append(m46059a(a2 % 10));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        } else if (i != 1) {
        } else {
            if (cVar.m46769c() >= 4) {
                int a3 = cVar.m46771a(4);
                if (a3 < 10) {
                    sb.append(m46059a(a3));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private static int m46058a(C7062c cVar) throws FormatException {
        int a = cVar.m46771a(8);
        if ((a & 128) == 0) {
            return a & 127;
        }
        if ((a & 192) == 128) {
            return cVar.m46771a(8) | ((a & 63) << 8);
        }
        if ((a & 224) == 192) {
            return cVar.m46771a(16) | ((a & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }
}
