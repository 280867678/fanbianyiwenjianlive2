package p067e.p170j.p222b.p229p.p231d;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.util.Arrays;
import p067e.p170j.p222b.Dimension;

/* compiled from: HighLevelEncoder.java */
/* renamed from: e.j.b.p.d.j */
/* loaded from: classes.dex */
public final class C4679j {
    /* renamed from: a */
    public static char m5660a(char c, int i) {
        int i2 = c + ((i * 149) % 253) + 1;
        if (i2 > 254) {
            i2 -= 254;
        }
        return (char) i2;
    }

    /* renamed from: b */
    public static boolean m5654b(char c) {
        return c >= '0' && c <= '9';
    }

    /* renamed from: c */
    public static boolean m5653c(char c) {
        return c >= 128 && c <= 255;
    }

    /* renamed from: d */
    public static boolean m5652d(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m5651e(char c) {
        return c >= ' ' && c <= '^';
    }

    /* renamed from: f */
    public static boolean m5650f(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m5649g(char c) {
        if (m5647i(c) || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m5648h(char c) {
        return false;
    }

    /* renamed from: i */
    public static boolean m5647i(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    /* renamed from: a */
    public static String m5657a(String str, SymbolShapeHint symbolShapeHint, Dimension cVar, Dimension cVar2) {
        int i = 0;
        AbstractC4678g[] gVarArr = {new ASCIIEncoder(), new C40Encoder(), new TextEncoder(), new X12Encoder(), new EdifactEncoder(), new Base256Encoder()};
        EncoderContext hVar = new EncoderContext(str);
        hVar.m5680a(symbolShapeHint);
        hVar.m5679a(cVar, cVar2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.m5682a((char) 236);
            hVar.m5681a(2);
            hVar.f16762f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.m5682a((char) 237);
            hVar.m5681a(2);
            hVar.f16762f += 7;
        }
        while (hVar.m5668i()) {
            gVarArr[i].mo5632a(hVar);
            if (hVar.m5672e() >= 0) {
                i = hVar.m5672e();
                hVar.m5667j();
            }
        }
        int a = hVar.m5683a();
        hVar.m5665l();
        int a2 = hVar.m5670g().m5646a();
        if (!(a >= a2 || i == 0 || i == 5 || i == 4)) {
            hVar.m5682a((char) 254);
        }
        StringBuilder b = hVar.m5677b();
        if (b.length() < a2) {
            b.append((char) 129);
        }
        while (b.length() < a2) {
            b.append(m5660a((char) 129, b.length() + 1));
        }
        return hVar.m5677b().toString();
    }

    /* renamed from: a */
    public static int m5658a(CharSequence charSequence, int i, int i2) {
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
                int a = m5655a(fArr, iArr, Integer.MAX_VALUE, bArr);
                int a2 = m5656a(bArr);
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
            if (m5654b(charAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (m5653c(charAt)) {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 2.0f;
            } else {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 1.0f;
            }
            if (m5652d(charAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m5653c(charAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m5650f(charAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (m5653c(charAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (m5649g(charAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m5653c(charAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m5651e(charAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m5653c(charAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m5648h(charAt)) {
                c = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                c = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i3 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                m5655a(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int a3 = m5656a(bArr2);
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
                            if (m5647i(charAt2)) {
                                return 3;
                            }
                            if (!m5649g(charAt2)) {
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
    public static int m5655a(float[] fArr, int[] iArr, int i, byte[] bArr) {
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
    public static int m5656a(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    /* renamed from: a */
    public static int m5659a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        if (i < length) {
            char charAt = charSequence.charAt(i);
            while (m5654b(charAt) && i < length) {
                i2++;
                i++;
                if (i < length) {
                    charAt = charSequence.charAt(i);
                }
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static void m5661a(char c) {
        String hexString;
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + Integer.toHexString(c)) + ')');
    }
}
