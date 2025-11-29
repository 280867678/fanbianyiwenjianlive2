package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import java.util.Arrays;

/* compiled from: HighLevelEncoder.java */
/* renamed from: com.google.zxing.datamatrix.encoder.j */
/* loaded from: classes2.dex */
public final class C4647j {

    /* renamed from: a */
    static final char f26224a = 230;

    /* renamed from: b */
    static final char f26225b = 231;

    /* renamed from: c */
    static final char f26226c = 235;

    /* renamed from: d */
    static final char f26227d = 238;

    /* renamed from: e */
    static final char f26228e = 239;

    /* renamed from: f */
    static final char f26229f = 240;

    /* renamed from: g */
    static final char f26230g = 254;

    /* renamed from: h */
    static final char f26231h = 254;

    /* renamed from: i */
    static final int f26232i = 0;

    /* renamed from: j */
    static final int f26233j = 1;

    /* renamed from: k */
    static final int f26234k = 2;

    /* renamed from: l */
    static final int f26235l = 3;

    /* renamed from: m */
    static final int f26236m = 4;

    /* renamed from: n */
    static final int f26237n = 5;

    /* renamed from: o */
    private static final char f26238o = 129;

    /* renamed from: p */
    private static final char f26239p = 236;

    /* renamed from: q */
    private static final char f26240q = 237;

    /* renamed from: r */
    private static final String f26241r = "[)>\u001e05\u001d";

    /* renamed from: s */
    private static final String f26242s = "[)>\u001e06\u001d";

    /* renamed from: t */
    private static final String f26243t = "\u001e\u0004";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15318a(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m15310b(char c) {
        return c >= 128 && c <= 255;
    }

    /* renamed from: d */
    private static boolean m15308d(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: e */
    private static boolean m15307e(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m15305g(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    /* renamed from: h */
    private static boolean m15304h(char c) {
        return c >= ' ' && c <= '^';
    }

    /* renamed from: i */
    private static boolean m15303i(char c) {
        return false;
    }

    private C4647j() {
    }

    /* renamed from: a */
    private static char m15317a(char c, int i) {
        int i2 = c + ((i * 149) % 253) + 1;
        if (i2 > 254) {
            i2 -= 254;
        }
        return (char) i2;
    }

    /* renamed from: a */
    public static String m15314a(String str) {
        return m15313a(str, SymbolShapeHint.FORCE_NONE, (Dimension) null, (Dimension) null);
    }

    /* renamed from: a */
    public static String m15313a(String str, SymbolShapeHint symbolShapeHint, Dimension cVar, Dimension cVar2) {
        int i = 0;
        AbstractC4646g[] gVarArr = {new ASCIIEncoder(), new C40Encoder(), new TextEncoder(), new X12Encoder(), new EdifactEncoder(), new Base256Encoder()};
        EncoderContext hVar = new EncoderContext(str);
        hVar.m15337a(symbolShapeHint);
        hVar.m15338a(cVar, cVar2);
        if (str.startsWith(f26241r) && str.endsWith(f26243t)) {
            hVar.m15340a(f26239p);
            hVar.m15339a(2);
            hVar.f26210a += 7;
        } else if (str.startsWith(f26242s) && str.endsWith(f26243t)) {
            hVar.m15340a(f26240q);
            hVar.m15339a(2);
            hVar.f26210a += 7;
        }
        while (hVar.m15327h()) {
            gVarArr[i].mo15282a(hVar);
            if (hVar.m15329f() >= 0) {
                i = hVar.m15329f();
                hVar.m15328g();
            }
        }
        int e = hVar.m15330e();
        hVar.m15324k();
        int g = hVar.m15325j().m15288g();
        if (!(e >= g || i == 0 || i == 5 || i == 4)) {
            hVar.m15340a((char) 254);
        }
        StringBuilder d = hVar.m15331d();
        if (d.length() < g) {
            d.append(f26238o);
        }
        while (d.length() < g) {
            d.append(m15317a((char) f26238o, d.length() + 1));
        }
        return hVar.m15331d().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m15315a(CharSequence charSequence, int i, int i2) {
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
                int a = m15311a(fArr, iArr, Integer.MAX_VALUE, bArr);
                int a2 = m15312a(bArr);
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
            if (m15318a(charAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (m15310b(charAt)) {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 2.0f;
            } else {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 1.0f;
            }
            if (m15308d(charAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m15310b(charAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m15307e(charAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (m15310b(charAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (m15306f(charAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m15310b(charAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m15304h(charAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m15310b(charAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m15303i(charAt)) {
                c = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                c = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i3 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                m15311a(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int a3 = m15312a(bArr2);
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
                            if (m15305g(charAt2)) {
                                return 3;
                            }
                            if (!m15306f(charAt2)) {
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
    private static int m15311a(float[] fArr, int[] iArr, int i, byte[] bArr) {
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
    private static int m15312a(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    /* renamed from: f */
    private static boolean m15306f(char c) {
        if (m15305g(c) || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: a */
    public static int m15316a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char charAt = charSequence.charAt(i);
            while (m15318a(charAt) && i < length) {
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
    public static void m15309c(char c) {
        String hexString;
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + Integer.toHexString(c)) + ')');
    }
}
