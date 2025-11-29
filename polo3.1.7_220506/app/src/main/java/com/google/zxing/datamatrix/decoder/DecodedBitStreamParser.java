package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import p067e.p170j.p222b.p226o.BitSource;
import p067e.p170j.p222b.p226o.DecoderResult;

/* loaded from: classes.dex */
public final class DecodedBitStreamParser {

    /* renamed from: a */
    public static final char[] f3836a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: b */
    public static final char[] f3837b = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', IOUtils.DIR_SEPARATOR_UNIX, ':', ';', '<', '=', '>', '?', '@', '[', IOUtils.DIR_SEPARATOR_WINDOWS, ']', '^', '_'};

    /* renamed from: c */
    public static final char[] f3838c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* renamed from: d */
    public static final char[] f3839d = f3837b;

    /* renamed from: e */
    public static final char[] f3840e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    /* loaded from: classes.dex */
    public enum Mode {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    /* renamed from: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1611a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3841a = new int[Mode.values().length];

        static {
            try {
                f3841a[Mode.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3841a[Mode.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3841a[Mode.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3841a[Mode.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3841a[Mode.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static DecoderResult m18840a(byte[] bArr) throws FormatException {
        BitSource cVar = new BitSource(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        Mode mode = Mode.ASCII_ENCODE;
        do {
            if (mode == Mode.ASCII_ENCODE) {
                mode = m18842a(cVar, sb, sb2);
            } else {
                int i = C1611a.f3841a[mode.ordinal()];
                if (i == 1) {
                    m18839b(cVar, sb);
                } else if (i == 2) {
                    m18837d(cVar, sb);
                } else if (i == 3) {
                    m18843a(cVar, sb);
                } else if (i == 4) {
                    m18838c(cVar, sb);
                } else if (i == 5) {
                    m18841a(cVar, sb, arrayList);
                } else {
                    throw FormatException.getFormatInstance();
                }
                mode = Mode.ASCII_ENCODE;
            }
            if (mode == Mode.PAD_ENCODE) {
                break;
            }
        } while (cVar.m5808a() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        String sb3 = sb.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new DecoderResult(bArr, sb3, arrayList, null);
    }

    /* renamed from: b */
    public static void m18839b(BitSource cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.m5808a() != 8 && (a = cVar.m5807a(8)) != 254) {
            m18844a(a, cVar.m5807a(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f3837b;
                            if (i3 < cArr.length) {
                                char c = cArr[i3];
                                if (z) {
                                    sb.append((char) (c + 128));
                                    z = false;
                                } else {
                                    sb.append(c);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else if (i3 == 30) {
                                z = true;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            i = 0;
                        } else if (i != 3) {
                            throw FormatException.getFormatInstance();
                        } else if (z) {
                            sb.append((char) (i3 + TbsListener.ErrorCode.EXCEED_INCR_UPDATE));
                            z = false;
                            i = 0;
                        } else {
                            sb.append((char) (i3 + 96));
                            i = 0;
                        }
                    } else if (z) {
                        sb.append((char) (i3 + 128));
                        z = false;
                        i = 0;
                    } else {
                        sb.append((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr2 = f3836a;
                    if (i3 < cArr2.length) {
                        char c2 = cArr2[i3];
                        if (z) {
                            sb.append((char) (c2 + 128));
                            z = false;
                        } else {
                            sb.append(c2);
                        }
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                }
            }
            if (cVar.m5808a() > 0) {
                z = z;
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public static void m18838c(BitSource cVar, StringBuilder sb) {
        while (cVar.m5808a() > 16) {
            for (int i = 0; i < 4; i++) {
                int a = cVar.m5807a(6);
                if (a == 31) {
                    int b = 8 - cVar.m5806b();
                    if (b != 8) {
                        cVar.m5807a(b);
                        return;
                    }
                    return;
                }
                if ((a & 32) == 0) {
                    a |= 64;
                }
                sb.append((char) a);
            }
            if (cVar.m5808a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: d */
    public static void m18837d(BitSource cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.m5808a() != 8 && (a = cVar.m5807a(8)) != 254) {
            m18844a(a, cVar.m5807a(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f3839d;
                            if (i3 < cArr.length) {
                                char c = cArr[i3];
                                if (z) {
                                    sb.append((char) (c + 128));
                                    z = false;
                                } else {
                                    sb.append(c);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else if (i3 == 30) {
                                z = true;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            i = 0;
                        } else if (i == 3) {
                            char[] cArr2 = f3840e;
                            if (i3 < cArr2.length) {
                                char c2 = cArr2[i3];
                                if (z) {
                                    sb.append((char) (c2 + 128));
                                    z = false;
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
                    } else if (z) {
                        sb.append((char) (i3 + 128));
                        z = false;
                        i = 0;
                    } else {
                        sb.append((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr3 = f3838c;
                    if (i3 < cArr3.length) {
                        char c3 = cArr3[i3];
                        if (z) {
                            sb.append((char) (c3 + 128));
                            z = false;
                        } else {
                            sb.append(c3);
                        }
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                }
            }
            if (cVar.m5808a() > 0) {
                z = z;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static Mode m18842a(BitSource cVar, StringBuilder sb, StringBuilder sb2) throws FormatException {
        boolean z = false;
        do {
            int a = cVar.m5807a(8);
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
                                    if (!(a == 254 && cVar.m5808a() == 0)) {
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
        } while (cVar.m5808a() > 0);
        return Mode.ASCII_ENCODE;
    }

    /* renamed from: a */
    public static void m18843a(BitSource cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        while (cVar.m5808a() != 8 && (a = cVar.m5807a(8)) != 254) {
            m18844a(a, cVar.m5807a(8), iArr);
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (i2 == 0) {
                    sb.append('\r');
                } else if (i2 == 1) {
                    sb.append('*');
                } else if (i2 == 2) {
                    sb.append('>');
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
            if (cVar.m5808a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m18844a(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    /* renamed from: a */
    public static void m18841a(BitSource cVar, StringBuilder sb, Collection<byte[]> collection) throws FormatException {
        int c = cVar.m5805c() + 1;
        int i = c + 1;
        int a = m18845a(cVar.m5807a(8), c);
        if (a == 0) {
            a = cVar.m5808a() / 8;
        } else if (a >= 250) {
            i++;
            a = ((a - 249) * 250) + m18845a(cVar.m5807a(8), i);
        }
        if (a >= 0) {
            byte[] bArr = new byte[a];
            for (int i2 = 0; i2 < a; i2++) {
                if (cVar.m5808a() >= 8) {
                    i++;
                    bArr[i2] = (byte) m18845a(cVar.m5807a(8), i);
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
    public static int m18845a(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + 256;
    }
}
