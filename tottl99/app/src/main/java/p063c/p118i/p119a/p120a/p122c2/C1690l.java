package p063c.p118i.p119a.p120a.p122c2;

import com.p381uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.l */
/* loaded from: classes.dex */
public final class C1690l {

    /* renamed from: a */
    private static final int[] f7485a = {1, 2, 3, 6};

    /* renamed from: b */
    private static final int[] f7486b = {48000, 44100, LogType.UNEXP_KNOWN_REASON};

    /* renamed from: c */
    private static final int[] f7487c = {24000, 22050, 16000};

    /* renamed from: d */
    private static final int[] f7488d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    private static final int[] f7489e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, LogType.UNEXP, 320, 384, 448, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, 576, 640};

    /* renamed from: f */
    private static final int[] f7490f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: c.i.a.a.c2.l$b */
    /* loaded from: classes.dex */
    public static final class C1692b {

        /* renamed from: a */
        public final String f7491a;

        /* renamed from: b */
        public final int f7492b;

        /* renamed from: c */
        public final int f7493c;

        /* renamed from: d */
        public final int f7494d;

        /* renamed from: e */
        public final int f7495e;

        /* renamed from: f */
        public final int f7496f;

        private C1692b(String str, int i, int i2, int i3, int i4, int i5) {
            this.f7491a = str;
            this.f7492b = i;
            this.f7494d = i2;
            this.f7493c = i3;
            this.f7495e = i4;
            this.f7496f = i5;
        }
    }

    /* renamed from: a */
    public static int m8131a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((C2458p0.m11906G(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - position;
            }
        }
        return -1;
    }

    /* renamed from: b */
    private static int m8132b(int i, int i2) {
        int i3 = i2 / 2;
        if (i >= 0) {
            int[] iArr = f7486b;
            if (i >= iArr.length || i2 < 0) {
                return -1;
            }
            int[] iArr2 = f7490f;
            if (i3 >= iArr2.length) {
                return -1;
            }
            int i4 = iArr[i];
            if (i4 == 44100) {
                return (iArr2[i3] + (i2 % 2)) * 2;
            }
            int i5 = f7489e[i3];
            return i4 == 32000 ? i5 * 6 : i5 * 4;
        }
        return -1;
    }

    /* renamed from: c */
    public static C2503v0 m8133c(C2419b0 c2419b0, String str, String str2, C1818t c1818t) {
        int i = f7486b[(c2419b0.mo8853D() & 192) >> 6];
        int mo8853D = c2419b0.mo8853D();
        int i2 = f7488d[(mo8853D & 56) >> 3];
        if ((mo8853D & 4) != 0) {
            i2++;
        }
        return new C2503v0.C2505b().mo9064S(str).mo9076e0("audio/ac3").mo9053H(i2).mo9077f0(i).mo9057L(c1818t).mo9067V(str2).mo9050E();
    }

    /* renamed from: d */
    public static int m8134d(ByteBuffer byteBuffer) {
        int i = 3;
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
                i = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
            }
            return f7485a[i] * LogType.UNEXP;
        }
        return 1536;
    }

    /* renamed from: e */
    public static C1692b m8135e(C2417a0 c2417a0) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int mo8837h;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int mo8834e = c2417a0.mo8834e();
        c2417a0.mo8847r(40);
        boolean z = c2417a0.mo8837h(5) > 10;
        c2417a0.mo8845p(mo8834e);
        int i11 = -1;
        if (z) {
            c2417a0.mo8847r(16);
            int mo8837h2 = c2417a0.mo8837h(2);
            if (mo8837h2 == 0) {
                i11 = 0;
            } else if (mo8837h2 == 1) {
                i11 = 1;
            } else if (mo8837h2 == 2) {
                i11 = 2;
            }
            c2417a0.mo8847r(3);
            int mo8837h3 = (c2417a0.mo8837h(11) + 1) * 2;
            int mo8837h4 = c2417a0.mo8837h(2);
            if (mo8837h4 == 3) {
                i7 = f7487c[c2417a0.mo8837h(2)];
                mo8837h = 3;
                i6 = 6;
            } else {
                mo8837h = c2417a0.mo8837h(2);
                i6 = f7485a[mo8837h];
                i7 = f7486b[mo8837h4];
            }
            int i12 = i6 * LogType.UNEXP;
            int mo8837h5 = c2417a0.mo8837h(3);
            boolean mo8836g = c2417a0.mo8836g();
            int i13 = f7488d[mo8837h5] + (mo8836g ? 1 : 0);
            c2417a0.mo8847r(10);
            if (c2417a0.mo8836g()) {
                c2417a0.mo8847r(8);
            }
            if (mo8837h5 == 0) {
                c2417a0.mo8847r(5);
                if (c2417a0.mo8836g()) {
                    c2417a0.mo8847r(8);
                }
            }
            if (i11 == 1 && c2417a0.mo8836g()) {
                c2417a0.mo8847r(16);
            }
            if (c2417a0.mo8836g()) {
                if (mo8837h5 > 2) {
                    c2417a0.mo8847r(2);
                }
                if ((mo8837h5 & 1) == 0 || mo8837h5 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    c2417a0.mo8847r(6);
                }
                if ((mo8837h5 & 4) != 0) {
                    c2417a0.mo8847r(i9);
                }
                if (mo8836g && c2417a0.mo8836g()) {
                    c2417a0.mo8847r(5);
                }
                if (i11 == 0) {
                    if (c2417a0.mo8836g()) {
                        i10 = 6;
                        c2417a0.mo8847r(6);
                    } else {
                        i10 = 6;
                    }
                    if (mo8837h5 == 0 && c2417a0.mo8836g()) {
                        c2417a0.mo8847r(i10);
                    }
                    if (c2417a0.mo8836g()) {
                        c2417a0.mo8847r(i10);
                    }
                    int mo8837h6 = c2417a0.mo8837h(2);
                    if (mo8837h6 == 1) {
                        c2417a0.mo8847r(5);
                    } else if (mo8837h6 == 2) {
                        c2417a0.mo8847r(12);
                    } else if (mo8837h6 == 3) {
                        int mo8837h7 = c2417a0.mo8837h(5);
                        if (c2417a0.mo8836g()) {
                            c2417a0.mo8847r(5);
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(4);
                            }
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(4);
                            }
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(4);
                            }
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(4);
                            }
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(4);
                            }
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(4);
                            }
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(4);
                            }
                            if (c2417a0.mo8836g()) {
                                if (c2417a0.mo8836g()) {
                                    c2417a0.mo8847r(4);
                                }
                                if (c2417a0.mo8836g()) {
                                    c2417a0.mo8847r(4);
                                }
                            }
                        }
                        if (c2417a0.mo8836g()) {
                            c2417a0.mo8847r(5);
                            if (c2417a0.mo8836g()) {
                                c2417a0.mo8847r(7);
                                if (c2417a0.mo8836g()) {
                                    c2417a0.mo8847r(8);
                                }
                            }
                        }
                        c2417a0.mo8847r((mo8837h7 + 2) * 8);
                        c2417a0.mo8832c();
                    }
                    if (mo8837h5 < 2) {
                        if (c2417a0.mo8836g()) {
                            c2417a0.mo8847r(14);
                        }
                        if (mo8837h5 == 0 && c2417a0.mo8836g()) {
                            c2417a0.mo8847r(14);
                        }
                    }
                    if (c2417a0.mo8836g()) {
                        if (mo8837h == 0) {
                            c2417a0.mo8847r(5);
                        } else {
                            for (int i14 = 0; i14 < i6; i14++) {
                                if (c2417a0.mo8836g()) {
                                    c2417a0.mo8847r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c2417a0.mo8836g()) {
                c2417a0.mo8847r(5);
                if (mo8837h5 == 2) {
                    c2417a0.mo8847r(4);
                }
                if (mo8837h5 >= 6) {
                    c2417a0.mo8847r(2);
                }
                if (c2417a0.mo8836g()) {
                    c2417a0.mo8847r(8);
                }
                if (mo8837h5 == 0 && c2417a0.mo8836g()) {
                    c2417a0.mo8847r(8);
                }
                if (mo8837h4 < 3) {
                    c2417a0.mo8846q();
                }
            }
            if (i11 == 0 && mo8837h != 3) {
                c2417a0.mo8846q();
            }
            if (i11 != 2 || (mo8837h != 3 && !c2417a0.mo8836g())) {
                i8 = 6;
            } else {
                i8 = 6;
                c2417a0.mo8847r(6);
            }
            str = (c2417a0.mo8836g() && c2417a0.mo8837h(i8) == 1 && c2417a0.mo8837h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = i11;
            i5 = i12;
            i = mo8837h3;
            i2 = i7;
            i3 = i13;
        } else {
            c2417a0.mo8847r(32);
            int mo8837h8 = c2417a0.mo8837h(2);
            String str2 = mo8837h8 == 3 ? null : "audio/ac3";
            int m8132b = m8132b(mo8837h8, c2417a0.mo8837h(6));
            c2417a0.mo8847r(8);
            int mo8837h9 = c2417a0.mo8837h(3);
            if ((mo8837h9 & 1) != 0 && mo8837h9 != 1) {
                c2417a0.mo8847r(2);
            }
            if ((mo8837h9 & 4) != 0) {
                c2417a0.mo8847r(2);
            }
            if (mo8837h9 == 2) {
                c2417a0.mo8847r(2);
            }
            int[] iArr = f7486b;
            str = str2;
            i = m8132b;
            i2 = mo8837h8 < iArr.length ? iArr[mo8837h8] : -1;
            i3 = f7488d[mo8837h9] + (c2417a0.mo8836g() ? 1 : 0);
            i4 = -1;
            i5 = 1536;
        }
        return new C1692b(str, i4, i3, i2, i, i5);
    }

    /* renamed from: f */
    public static int m8136f(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (!(((bArr[5] & 248) >> 3) > 10)) {
            return m8132b((bArr[4] & 192) >> 6, bArr[4] & 63);
        }
        return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
    }

    /* renamed from: g */
    public static C2503v0 m8137g(C2419b0 c2419b0, String str, String str2, C1818t c1818t) {
        c2419b0.mo8866Q(2);
        int i = f7486b[(c2419b0.mo8853D() & 192) >> 6];
        int mo8853D = c2419b0.mo8853D();
        int i2 = f7488d[(mo8853D & 14) >> 1];
        if ((mo8853D & 1) != 0) {
            i2++;
        }
        if (((c2419b0.mo8853D() & 30) >> 1) > 0 && (2 & c2419b0.mo8853D()) != 0) {
            i2 += 2;
        }
        return new C2503v0.C2505b().mo9064S(str).mo9076e0((c2419b0.mo8867a() <= 0 || (c2419b0.mo8853D() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").mo9053H(i2).mo9077f0(i).mo9057L(c1818t).mo9067V(str2).mo9050E();
    }

    /* renamed from: h */
    public static int m8138h(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: i */
    public static int m8139i(byte[] bArr) {
        boolean z = false;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            if ((bArr[7] & 255) == 187) {
                z = true;
            }
            return 40 << ((bArr[z ? '\t' : '\b'] >> 4) & 7);
        }
        return 0;
    }
}
