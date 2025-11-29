package com.google.zxing.datamatrix.p237a;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import kotlin.text.Typography;

/* compiled from: DecodedBitStreamParser.java */
/* renamed from: com.google.zxing.datamatrix.a.c */
/* loaded from: classes.dex */
final class C4272c {

    /* renamed from: a */
    private static final char[] f24147a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: b */
    private static final char[] f24148b = {'!', Typography.quote, '#', Typography.dollar, '%', Typography.amp, '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', Typography.less, '=', Typography.greater, '?', '@', '[', '\\', ']', '^', '_'};

    /* renamed from: c */
    private static final char[] f24149c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* renamed from: d */
    private static final char[] f24150d = f24148b;

    /* renamed from: e */
    private static final char[] f24151e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodedBitStreamParser.java */
    /* renamed from: com.google.zxing.datamatrix.a.c$a */
    /* loaded from: classes.dex */
    public enum EnumC4274a {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    private C4272c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.zxing.common.DecoderResult m12811a(byte[] r6) throws com.google.zxing.FormatException {
        /*
            com.google.zxing.common.c r0 = new com.google.zxing.common.c
            r0.<init>(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 100
            r1.<init>(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 0
            r2.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 1
            r3.<init>(r4)
            com.google.zxing.datamatrix.a.c$a r4 = com.google.zxing.datamatrix.p237a.C4272c.EnumC4274a.ASCII_ENCODE
        L_0x001a:
            com.google.zxing.datamatrix.a.c$a r5 = com.google.zxing.datamatrix.p237a.C4272c.EnumC4274a.ASCII_ENCODE
            if (r4 != r5) goto L_0x0023
            com.google.zxing.datamatrix.a.c$a r4 = m12813a(r0, r1, r2)
            goto L_0x0048
        L_0x0023:
            int[] r5 = com.google.zxing.datamatrix.p237a.C4272c.C42731.f24152a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            switch(r4) {
                case 1: goto L_0x0043;
                case 2: goto L_0x003f;
                case 3: goto L_0x003b;
                case 4: goto L_0x0037;
                case 5: goto L_0x0033;
                default: goto L_0x002e;
            }
        L_0x002e:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L_0x0033:
            m12812a(r0, r1, r3)
            goto L_0x0046
        L_0x0037:
            m12808d(r0, r1)
            goto L_0x0046
        L_0x003b:
            m12809c(r0, r1)
            goto L_0x0046
        L_0x003f:
            m12810b(r0, r1)
            goto L_0x0046
        L_0x0043:
            m12814a(r0, r1)
        L_0x0046:
            com.google.zxing.datamatrix.a.c$a r4 = com.google.zxing.datamatrix.p237a.C4272c.EnumC4274a.ASCII_ENCODE
        L_0x0048:
            com.google.zxing.datamatrix.a.c$a r5 = com.google.zxing.datamatrix.p237a.C4272c.EnumC4274a.PAD_ENCODE
            if (r4 == r5) goto L_0x0052
            int r5 = r0.m13080c()
            if (r5 > 0) goto L_0x001a
        L_0x0052:
            int r0 = r2.length()
            if (r0 <= 0) goto L_0x005b
            r1.append(r2)
        L_0x005b:
            com.google.zxing.common.d r0 = new com.google.zxing.common.d
            java.lang.String r1 = r1.toString()
            boolean r2 = r3.isEmpty()
            r4 = 0
            if (r2 == 0) goto L_0x0069
            r3 = r4
        L_0x0069:
            r0.<init>(r6, r1, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.p237a.C4272c.m12811a(byte[]):com.google.zxing.common.d");
    }

    /* renamed from: a */
    private static EnumC4274a m12813a(BitSource cVar, StringBuilder sb, StringBuilder sb2) throws FormatException {
        boolean z = false;
        do {
            int a = cVar.m13082a(8);
            if (a != 0) {
                if (a > 128) {
                    if (a != 129) {
                        if (a > 229) {
                            switch (a) {
                                case 230:
                                    return EnumC4274a.C40_ENCODE;
                                case 231:
                                    return EnumC4274a.BASE256_ENCODE;
                                case 232:
                                    sb.append((char) 29);
                                    break;
                                case 233:
                                case 234:
                                case 241:
                                    break;
                                case 235:
                                    z = true;
                                    break;
                                case 236:
                                    sb.append("[)>\u001e05\u001d");
                                    sb2.insert(0, "\u001e\u0004");
                                    break;
                                case 237:
                                    sb.append("[)>\u001e06\u001d");
                                    sb2.insert(0, "\u001e\u0004");
                                    break;
                                case 238:
                                    return EnumC4274a.ANSIX12_ENCODE;
                                case 239:
                                    return EnumC4274a.TEXT_ENCODE;
                                case PsExtractor.f15103i /* 240 */:
                                    return EnumC4274a.EDIFACT_ENCODE;
                                default:
                                    if (!(a == 254 && cVar.m13080c() == 0)) {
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
                        return EnumC4274a.PAD_ENCODE;
                    }
                } else {
                    if (z) {
                        a += 128;
                    }
                    sb.append((char) (a - 1));
                    return EnumC4274a.ASCII_ENCODE;
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        } while (cVar.m13080c() > 0);
        return EnumC4274a.ASCII_ENCODE;
    }

    /* renamed from: a */
    private static void m12814a(BitSource cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.m13080c() != 8 && (a = cVar.m13082a(8)) != 254) {
            m12815a(a, cVar.m13082a(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                switch (i) {
                    case 0:
                        if (i3 < 3) {
                            i = i3 + 1;
                            break;
                        } else {
                            char[] cArr = f24147a;
                            if (i3 < cArr.length) {
                                char c = cArr[i3];
                                if (z) {
                                    sb.append((char) (c + 128));
                                    z = false;
                                    break;
                                } else {
                                    sb.append(c);
                                    break;
                                }
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                        }
                    case 1:
                        if (z) {
                            sb.append((char) (i3 + 128));
                            z = false;
                        } else {
                            sb.append((char) i3);
                        }
                        i = 0;
                        break;
                    case 2:
                        char[] cArr2 = f24148b;
                        if (i3 < cArr2.length) {
                            char c2 = cArr2[i3];
                            if (z) {
                                sb.append((char) (c2 + 128));
                                z = false;
                                i = 0;
                                break;
                            } else {
                                sb.append(c2);
                                z = z;
                                i = 0;
                            }
                        } else if (i3 == 27) {
                            sb.append((char) 29);
                            z = z;
                            i = 0;
                        } else if (i3 == 30) {
                            z = true;
                            i = 0;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case 3:
                        if (z) {
                            sb.append((char) (i3 + 224));
                            z = false;
                        } else {
                            sb.append((char) (i3 + 96));
                        }
                        i = 0;
                        break;
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
            if (cVar.m13080c() > 0) {
                z = z;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private static void m12810b(BitSource cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.m13080c() != 8 && (a = cVar.m13082a(8)) != 254) {
            m12815a(a, cVar.m13082a(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                switch (i) {
                    case 0:
                        if (i3 < 3) {
                            i = i3 + 1;
                            break;
                        } else {
                            char[] cArr = f24149c;
                            if (i3 < cArr.length) {
                                char c = cArr[i3];
                                if (z) {
                                    sb.append((char) (c + 128));
                                    z = false;
                                    break;
                                } else {
                                    sb.append(c);
                                    break;
                                }
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                        }
                    case 1:
                        if (z) {
                            sb.append((char) (i3 + 128));
                            z = false;
                        } else {
                            sb.append((char) i3);
                        }
                        i = 0;
                        break;
                    case 2:
                        char[] cArr2 = f24150d;
                        if (i3 < cArr2.length) {
                            char c2 = cArr2[i3];
                            if (z) {
                                sb.append((char) (c2 + 128));
                                z = false;
                                i = 0;
                                break;
                            } else {
                                sb.append(c2);
                                z = z;
                                i = 0;
                            }
                        } else if (i3 == 27) {
                            sb.append((char) 29);
                            z = z;
                            i = 0;
                        } else if (i3 == 30) {
                            z = true;
                            i = 0;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case 3:
                        char[] cArr3 = f24151e;
                        if (i3 < cArr3.length) {
                            char c3 = cArr3[i3];
                            if (z) {
                                sb.append((char) (c3 + 128));
                                z = false;
                            } else {
                                sb.append(c3);
                            }
                            i = 0;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
            if (cVar.m13080c() > 0) {
                z = z;
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    private static void m12809c(BitSource cVar, StringBuilder sb) throws FormatException {
        int a;
        int[] iArr = new int[3];
        while (cVar.m13080c() != 8 && (a = cVar.m13082a(8)) != 254) {
            m12815a(a, cVar.m13082a(8), iArr);
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                switch (i2) {
                    case 0:
                        sb.append('\r');
                        break;
                    case 1:
                        sb.append('*');
                        break;
                    case 2:
                        sb.append(Typography.greater);
                        break;
                    case 3:
                        sb.append(' ');
                        break;
                    default:
                        if (i2 < 14) {
                            sb.append((char) (i2 + 44));
                            break;
                        } else if (i2 < 40) {
                            sb.append((char) (i2 + 51));
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                }
            }
            if (cVar.m13080c() <= 0) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static void m12815a(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    /* renamed from: d */
    private static void m12808d(BitSource cVar, StringBuilder sb) {
        while (cVar.m13080c() > 16) {
            for (int i = 0; i < 4; i++) {
                int a = cVar.m13082a(6);
                if (a == 31) {
                    int a2 = 8 - cVar.m13083a();
                    if (a2 != 8) {
                        cVar.m13082a(a2);
                        return;
                    }
                    return;
                }
                if ((a & 32) == 0) {
                    a |= 64;
                }
                sb.append((char) a);
            }
            if (cVar.m13080c() <= 0) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static void m12812a(BitSource cVar, StringBuilder sb, Collection<byte[]> collection) throws FormatException {
        int b = cVar.m13081b() + 1;
        int i = b + 1;
        int a = m12816a(cVar.m13082a(8), b);
        if (a == 0) {
            a = cVar.m13080c() / 8;
        } else if (a >= 250) {
            i++;
            a = ((a - 249) * ItemTouchHelper.AbstractC0891a.f6705b) + m12816a(cVar.m13082a(8), i);
        }
        if (a >= 0) {
            byte[] bArr = new byte[a];
            for (int i2 = 0; i2 < a; i2++) {
                if (cVar.m13080c() >= 8) {
                    i++;
                    bArr[i2] = (byte) m12816a(cVar.m13082a(8), i);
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
    private static int m12816a(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + 256;
    }
}
