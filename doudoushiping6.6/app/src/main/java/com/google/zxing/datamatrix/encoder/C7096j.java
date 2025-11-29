package com.google.zxing.datamatrix.encoder;

import com.google.zxing.C7020c;
import java.util.Arrays;

/* renamed from: com.google.zxing.datamatrix.encoder.j */
/* loaded from: classes4.dex */
public final class C7096j {

    /* renamed from: a */
    static final char f23338a = 230;

    /* renamed from: b */
    static final char f23339b = 231;

    /* renamed from: c */
    static final char f23340c = 235;

    /* renamed from: d */
    static final char f23341d = 238;

    /* renamed from: e */
    static final char f23342e = 239;

    /* renamed from: f */
    static final char f23343f = 240;

    /* renamed from: g */
    static final char f23344g = 254;

    /* renamed from: h */
    static final char f23345h = 254;

    /* renamed from: i */
    static final int f23346i = 0;

    /* renamed from: j */
    static final int f23347j = 1;

    /* renamed from: k */
    static final int f23348k = 2;

    /* renamed from: l */
    static final int f23349l = 3;

    /* renamed from: m */
    static final int f23350m = 4;

    /* renamed from: n */
    static final int f23351n = 5;

    /* renamed from: o */
    private static final char f23352o = 129;

    /* renamed from: p */
    private static final char f23353p = 236;

    /* renamed from: q */
    private static final char f23354q = 237;

    /* renamed from: r */
    private static final String f23355r = "[)>\u001e05\u001d";

    /* renamed from: s */
    private static final String f23356s = "[)>\u001e06\u001d";

    /* renamed from: t */
    private static final String f23357t = "\u001e\u0004";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m46607a(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m46599b(char c) {
        return c >= 128 && c <= 255;
    }

    /* renamed from: d */
    private static boolean m46597d(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: e */
    private static boolean m46596e(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m46594g(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    /* renamed from: h */
    private static boolean m46593h(char c) {
        return c >= ' ' && c <= '^';
    }

    /* renamed from: i */
    private static boolean m46592i(char c) {
        return false;
    }

    private C7096j() {
    }

    /* renamed from: a */
    private static char m46606a(char c, int i) {
        int i2 = c + ((i * 149) % 253) + 1;
        if (i2 > 254) {
            i2 -= 254;
        }
        return (char) i2;
    }

    /* renamed from: a */
    public static String m46603a(String str) {
        return m46602a(str, SymbolShapeHint.FORCE_NONE, (C7020c) null, (C7020c) null);
    }

    /* renamed from: a */
    public static String m46602a(String str, SymbolShapeHint symbolShapeHint, C7020c cVar, C7020c cVar2) {
        int i = 0;
        AbstractC7093g[] gVarArr = {new C7087a(), new C7089c(), new C7098l(), new C7099m(), new C7092f(), new C7088b()};
        C7094h hVar = new C7094h(str);
        hVar.m46626a(symbolShapeHint);
        hVar.m46627a(cVar, cVar2);
        if (str.startsWith(f23355r) && str.endsWith(f23357t)) {
            hVar.m46629a(f23353p);
            hVar.m46628a(2);
            hVar.f23324a += 7;
        } else if (str.startsWith(f23356s) && str.endsWith(f23357t)) {
            hVar.m46629a(f23354q);
            hVar.m46628a(2);
            hVar.f23324a += 7;
        }
        while (hVar.m46616h()) {
            gVarArr[i].mo46571a(hVar);
            if (hVar.m46618f() >= 0) {
                i = hVar.m46618f();
                hVar.m46617g();
            }
        }
        int e = hVar.m46619e();
        hVar.m46613k();
        int g = hVar.m46614j().m46577g();
        if (!(e >= g || i == 0 || i == 5 || i == 4)) {
            hVar.m46629a((char) 254);
        }
        StringBuilder d = hVar.m46620d();
        if (d.length() < g) {
            d.append(f23352o);
        }
        while (d.length() < g) {
            d.append(m46606a((char) f23352o, d.length() + 1));
        }
        return hVar.m46620d().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m46604a(CharSequence charSequence, int i, int i2) {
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
                int a = m46600a(fArr, iArr, Integer.MAX_VALUE, bArr);
                int a2 = m46601a(bArr);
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
            if (m46607a(charAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (m46599b(charAt)) {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 2.0f;
            } else {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 1.0f;
            }
            if (m46597d(charAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m46599b(charAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m46596e(charAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (m46599b(charAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (m46595f(charAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m46599b(charAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m46593h(charAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m46599b(charAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m46592i(charAt)) {
                c = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                c = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i3 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                m46600a(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int a3 = m46601a(bArr2);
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
                            if (m46594g(charAt2)) {
                                return 3;
                            }
                            if (!m46595f(charAt2)) {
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
    private static int m46600a(float[] fArr, int[] iArr, int i, byte[] bArr) {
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
    private static int m46601a(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    /* renamed from: f */
    private static boolean m46595f(char c) {
        if (m46594g(c) || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: a */
    public static int m46605a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char charAt = charSequence.charAt(i);
            while (m46607a(charAt) && i < length) {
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
    public static void m46598c(char c) {
        String hexString;
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + Integer.toHexString(c)) + ')');
    }
}
