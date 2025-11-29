package com.google.zxing.datamatrix.decoder;

import com.fasterxml.jackson.core.C4781d;
import com.google.zxing.FormatException;
import com.google.zxing.common.C7062c;
import com.google.zxing.common.C7063d;
import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.text.C19749ac;

/* loaded from: classes4.dex */
final class DecodedBitStreamParser {

    /* renamed from: a */
    private static final char[] f23294a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: b */
    private static final char[] f23295b = {'!', C19749ac.f60351a, '#', C19749ac.f60352b, '%', C19749ac.f60353c, '\'', '(', ')', '*', '+', ',', '-', '.', C4781d.f14060a, ':', ';', C19749ac.f60354d, '=', C19749ac.f60355e, '?', '@', '[', '\\', ']', '^', '_'};

    /* renamed from: c */
    private static final char[] f23296c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* renamed from: d */
    private static final char[] f23297d = f23295b;

    /* renamed from: e */
    private static final char[] f23298e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public enum Mode {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    private DecodedBitStreamParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7063d m46684a(byte[] bArr) throws FormatException {
        C7062c cVar = new C7062c(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        Mode mode = Mode.ASCII_ENCODE;
        do {
            if (mode == Mode.ASCII_ENCODE) {
                mode = m46686a(cVar, sb, sb2);
            } else {
                int i = C70791.f23299a[mode.ordinal()];
                if (i == 1) {
                    m46687a(cVar, sb);
                } else if (i == 2) {
                    m46683b(cVar, sb);
                } else if (i == 3) {
                    m46682c(cVar, sb);
                } else if (i == 4) {
                    m46681d(cVar, sb);
                } else if (i == 5) {
                    m46685a(cVar, sb, arrayList);
                } else {
                    throw FormatException.getFormatInstance();
                }
                mode = Mode.ASCII_ENCODE;
            }
            if (mode == Mode.PAD_ENCODE) {
                break;
            }
        } while (cVar.m46769c() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        String sb3 = sb.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new C7063d(bArr, sb3, arrayList, null);
    }

    /* renamed from: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$1 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C70791 {

        /* renamed from: a */
        static final /* synthetic */ int[] f23299a = new int[Mode.values().length];

        static {
            try {
                f23299a[Mode.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23299a[Mode.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23299a[Mode.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23299a[Mode.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23299a[Mode.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private static Mode m46686a(C7062c cVar, StringBuilder sb, StringBuilder sb2) throws FormatException {
        boolean z = false;
        do {
            int a = cVar.m46771a(8);
            if (a != 0) {
                if (a > 128) {
                    if (a != 129) {
                        if (a > 229) {
                            switch (a) {
                                case TbsListener.ErrorCode.RENAME_SUCCESS /* 230 */:
                                    return Mode.C40_ENCODE;
                                case TbsListener.ErrorCode.RENAME_FAIL /* 231 */:
                                    return Mode.BASE256_ENCODE;
                                case TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK /* 232 */:
                                    sb.append((char) 29);
                                    break;
                                case TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS /* 233 */:
                                case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS /* 234 */:
                                case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                                    break;
                                case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL /* 235 */:
                                    z = true;
                                    break;
                                case TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS /* 236 */:
                                    sb.append("[)>\u001e05\u001d");
                                    sb2.insert(0, "\u001e\u0004");
                                    break;
                                case TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS /* 237 */:
                                    sb.append("[)>\u001e06\u001d");
                                    sb2.insert(0, "\u001e\u0004");
                                    break;
                                case TbsListener.ErrorCode.TPATCH_FAIL /* 238 */:
                                    return Mode.ANSIX12_ENCODE;
                                case TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL /* 239 */:
                                    return Mode.TEXT_ENCODE;
                                case 240:
                                    return Mode.EDIFACT_ENCODE;
                                default:
                                    if (!(a == 254 && cVar.m46769c() == 0)) {
                                        throw FormatException.getFormatInstance();
                                    }
                                    break;
                            }
                        } else {
                            int i = a - 130;
                            if (i < 10) {
                                sb.append('0');
                            }
                            sb.append(i);
                        }
                    } else {
                        return Mode.PAD_ENCODE;
                    }
                } else {
                    if (z) {
                        a += 128;
                    }
                    sb.append((char) (a - 1));
                    return Mode.ASCII_ENCODE;
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        } while (cVar.m46769c() > 0);
        return Mode.ASCII_ENCODE;
    }

    /* renamed from: a */
    private static void m46687a(C7062c cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.m46769c() != 8 && (a = cVar.m46771a(8)) != 254) {
            m46688a(a, cVar.m46771a(8), iArr);
            boolean z2 = z;
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f23295b;
                            if (i3 < cArr.length) {
                                char c = cArr[i3];
                                if (z2) {
                                    sb.append((char) (c + 128));
                                    z2 = false;
                                } else {
                                    sb.append(c);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else if (i3 == 30) {
                                z2 = true;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            i = 0;
                        } else if (i != 3) {
                            throw FormatException.getFormatInstance();
                        } else if (z2) {
                            sb.append((char) (i3 + 224));
                            z2 = false;
                            i = 0;
                        } else {
                            sb.append((char) (i3 + 96));
                            i = 0;
                        }
                    } else if (z2) {
                        sb.append((char) (i3 + 128));
                        z2 = false;
                        i = 0;
                    } else {
                        sb.append((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr2 = f23294a;
                    if (i3 < cArr2.length) {
                        char c2 = cArr2[i3];
                        if (z2) {
                            sb.append((char) (c2 + 128));
                            z2 = false;
                        } else {
                            sb.append(c2);
                        }
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                }
            }
            if (cVar.m46769c() > 0) {
                z = z2;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private static void m46683b(C7062c cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.m46769c() != 8 && (a = cVar.m46771a(8)) != 254) {
            m46688a(a, cVar.m46771a(8), iArr);
            boolean z2 = z;
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f23297d;
                            if (i3 < cArr.length) {
                                char c = cArr[i3];
                                if (z2) {
                                    sb.append((char) (c + 128));
                                    z2 = false;
                                } else {
                                    sb.append(c);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else if (i3 == 30) {
                                z2 = true;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            i = 0;
                        } else if (i == 3) {
                            char[] cArr2 = f23298e;
                            if (i3 < cArr2.length) {
                                char c2 = cArr2[i3];
                                if (z2) {
                                    sb.append((char) (c2 + 128));
                                    z2 = false;
                                    i = 0;
                                } else {
                                    sb.append(c2);
                                    i = 0;
                                }
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    } else if (z2) {
                        sb.append((char) (i3 + 128));
                        z2 = false;
                        i = 0;
                    } else {
                        sb.append((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr3 = f23296c;
                    if (i3 < cArr3.length) {
                        char c3 = cArr3[i3];
                        if (z2) {
                            sb.append((char) (c3 + 128));
                            z2 = false;
                        } else {
                            sb.append(c3);
                        }
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                }
            }
            if (cVar.m46769c() > 0) {
                z = z2;
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    private static void m46682c(C7062c cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        while (cVar.m46769c() != 8 && (a = cVar.m46771a(8)) != 254) {
            m46688a(a, cVar.m46771a(8), iArr);
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (i2 == 0) {
                    sb.append('\r');
                } else if (i2 == 1) {
                    sb.append('*');
                } else if (i2 == 2) {
                    sb.append(C19749ac.f60355e);
                } else if (i2 == 3) {
                    sb.append(' ');
                } else if (i2 < 14) {
                    sb.append((char) (i2 + 44));
                } else if (i2 < 40) {
                    sb.append((char) (i2 + 51));
                } else {
                    throw FormatException.getFormatInstance();
                }
            }
            if (cVar.m46769c() <= 0) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static void m46688a(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    /* renamed from: d */
    private static void m46681d(C7062c cVar, StringBuilder sb) {
        while (cVar.m46769c() > 16) {
            for (int i = 0; i < 4; i++) {
                int a = cVar.m46771a(6);
                if (a == 31) {
                    int a2 = 8 - cVar.m46772a();
                    if (a2 != 8) {
                        cVar.m46771a(a2);
                        return;
                    }
                    return;
                }
                if ((a & 32) == 0) {
                    a |= 64;
                }
                sb.append((char) a);
            }
            if (cVar.m46769c() <= 0) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static void m46685a(C7062c cVar, StringBuilder sb, Collection<byte[]> collection) throws FormatException {
        int b = cVar.m46770b() + 1;
        int i = b + 1;
        int a = m46689a(cVar.m46771a(8), b);
        if (a == 0) {
            a = cVar.m46769c() / 8;
        } else if (a >= 250) {
            i++;
            a = ((a - 249) * 250) + m46689a(cVar.m46771a(8), i);
        }
        if (a >= 0) {
            byte[] bArr = new byte[a];
            for (int i2 = 0; i2 < a; i2++) {
                if (cVar.m46769c() >= 8) {
                    i++;
                    bArr[i2] = (byte) m46689a(cVar.m46771a(8), i);
                } else {
                    throw FormatException.getFormatInstance();
                }
            }
            collection.add(bArr);
            try {
                sb.append(new String(bArr, "ISO8859_1"));
            } catch (UnsupportedEncodingException e) {
                throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e)));
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private static int m46689a(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + 256;
    }
}
