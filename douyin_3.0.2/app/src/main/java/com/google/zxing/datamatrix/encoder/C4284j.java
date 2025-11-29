package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import java.util.Arrays;

/* compiled from: HighLevelEncoder.java */
/* renamed from: com.google.zxing.datamatrix.encoder.j */
/* loaded from: classes.dex */
public final class C4284j {

    /* renamed from: a */
    static final char f24198a = 230;

    /* renamed from: b */
    static final char f24199b = 231;

    /* renamed from: c */
    static final char f24200c = 235;

    /* renamed from: d */
    static final char f24201d = 238;

    /* renamed from: e */
    static final char f24202e = 239;

    /* renamed from: f */
    static final char f24203f = 240;

    /* renamed from: g */
    static final char f24204g = 254;

    /* renamed from: h */
    static final char f24205h = 254;

    /* renamed from: i */
    static final int f24206i = 0;

    /* renamed from: j */
    static final int f24207j = 1;

    /* renamed from: k */
    static final int f24208k = 2;

    /* renamed from: l */
    static final int f24209l = 3;

    /* renamed from: m */
    static final int f24210m = 4;

    /* renamed from: n */
    static final int f24211n = 5;

    /* renamed from: o */
    private static final char f24212o = 129;

    /* renamed from: p */
    private static final char f24213p = 236;

    /* renamed from: q */
    private static final char f24214q = 237;

    /* renamed from: r */
    private static final String f24215r = "[)>\u001e05\u001d";

    /* renamed from: s */
    private static final String f24216s = "[)>\u001e06\u001d";

    /* renamed from: t */
    private static final String f24217t = "\u001e\u0004";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12733a(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m12725b(char c) {
        return c >= 128 && c <= 255;
    }

    /* renamed from: d */
    private static boolean m12723d(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: e */
    private static boolean m12722e(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m12720g(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    /* renamed from: h */
    private static boolean m12719h(char c) {
        return c >= ' ' && c <= '^';
    }

    /* renamed from: i */
    private static boolean m12718i(char c) {
        return false;
    }

    private C4284j() {
    }

    /* renamed from: a */
    private static char m12732a(char c, int i) {
        int i2 = c + ((i * 149) % 253) + 1;
        if (i2 > 254) {
            i2 -= 254;
        }
        return (char) i2;
    }

    /* renamed from: a */
    public static String m12729a(String str) {
        return m12728a(str, SymbolShapeHint.FORCE_NONE, (Dimension) null, (Dimension) null);
    }

    /* renamed from: a */
    public static String m12728a(String str, SymbolShapeHint symbolShapeHint, Dimension cVar, Dimension cVar2) {
        int i = 0;
        AbstractC4283g[] gVarArr = {new ASCIIEncoder(), new C40Encoder(), new TextEncoder(), new X12Encoder(), new EdifactEncoder(), new Base256Encoder()};
        EncoderContext hVar = new EncoderContext(str);
        hVar.m12752a(symbolShapeHint);
        hVar.m12753a(cVar, cVar2);
        if (str.startsWith(f24215r) && str.endsWith(f24217t)) {
            hVar.m12755a(f24213p);
            hVar.m12754a(2);
            hVar.f24184a += 7;
        } else if (str.startsWith(f24216s) && str.endsWith(f24217t)) {
            hVar.m12755a(f24214q);
            hVar.m12754a(2);
            hVar.f24184a += 7;
        }
        while (hVar.m12742h()) {
            gVarArr[i].mo12697a(hVar);
            if (hVar.m12744f() >= 0) {
                i = hVar.m12744f();
                hVar.m12743g();
            }
        }
        int e = hVar.m12745e();
        hVar.m12739k();
        int g = hVar.m12740j().m12703g();
        if (!(e >= g || i == 0 || i == 5 || i == 4)) {
            hVar.m12755a((char) 254);
        }
        StringBuilder d = hVar.m12746d();
        if (d.length() < g) {
            d.append(f24212o);
        }
        while (d.length() < g) {
            d.append(m12732a((char) f24212o, d.length() + 1));
        }
        return hVar.m12746d().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12730a(CharSequence charSequence, int i, int i2) {
        float[] fArr;
        char c;
        if (i >= charSequence.length()) {
            return i2;
        }
        if (i2 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[]{1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            fArr[i2] = 0.0f;
        }
        int i3 = 0;
        while (true) {
            int i4 = i + i3;
            if (i4 == charSequence.length()) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int a = m12726a(fArr, iArr, Integer.MAX_VALUE, bArr);
                int a2 = m12727a(bArr);
                if (iArr[0] == a) {
                    return 0;
                }
                if (a2 == 1 && bArr[5] > 0) {
                    return 5;
                }
                if (a2 == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (a2 != 1 || bArr[2] <= 0) {
                    return (a2 != 1 || bArr[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char charAt = charSequence.charAt(i4);
            i3++;
            if (m12733a(charAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (m12725b(charAt)) {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 2.0f;
            } else {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 1.0f;
            }
            if (m12723d(charAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m12725b(charAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m12722e(charAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (m12725b(charAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (m12721f(charAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m12725b(charAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m12719h(charAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m12725b(charAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m12718i(charAt)) {
                c = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                c = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i3 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                m12726a(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int a3 = m12727a(bArr2);
                if (iArr2[0] < iArr2[c] && iArr2[0] < iArr2[1] && iArr2[0] < iArr2[2] && iArr2[0] < iArr2[3] && iArr2[0] < iArr2[4]) {
                    return 0;
                }
                if (iArr2[5] < iArr2[0] || bArr2[1] + bArr2[2] + bArr2[3] + bArr2[4] == 0) {
                    return 5;
                }
                if (a3 == 1 && bArr2[4] > 0) {
                    return 4;
                }
                if (a3 == 1 && bArr2[2] > 0) {
                    return 2;
                }
                if (a3 == 1 && bArr2[3] > 0) {
                    return 3;
                }
                if (iArr2[1] + 1 < iArr2[0] && iArr2[1] + 1 < iArr2[5] && iArr2[1] + 1 < iArr2[4] && iArr2[1] + 1 < iArr2[2]) {
                    if (iArr2[1] < iArr2[3]) {
                        return 1;
                    }
                    if (iArr2[1] == iArr2[3]) {
                        for (int i5 = i + i3 + 1; i5 < charSequence.length(); i5++) {
                            char charAt2 = charSequence.charAt(i5);
                            if (m12720g(charAt2)) {
                                return 3;
                            }
                            if (!m12721f(charAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static int m12726a(float[] fArr, int[] iArr, int i, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i2 = i;
        for (int i3 = 0; i3 < 6; i3++) {
            iArr[i3] = (int) Math.ceil(fArr[i3]);
            int i4 = iArr[i3];
            if (i2 > i4) {
                Arrays.fill(bArr, (byte) 0);
                i2 = i4;
            }
            if (i2 == i4) {
                bArr[i3] = (byte) (bArr[i3] + 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static int m12727a(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    /* renamed from: f */
    private static boolean m12721f(char c) {
        if (m12720g(c) || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: a */
    public static int m12731a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char charAt = charSequence.charAt(i);
            while (m12733a(charAt) && i < length) {
                i2++;
                i++;
                if (i < length) {
                    charAt = charSequence.charAt(i);
                }
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m12724c(char c) {
        String hexString;
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + Integer.toHexString(c)) + ')');
    }
}
