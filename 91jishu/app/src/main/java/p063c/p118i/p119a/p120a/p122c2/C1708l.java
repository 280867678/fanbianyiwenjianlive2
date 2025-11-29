package p063c.p118i.p119a.p120a.p122c2;

import com.p380uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.l */
/* loaded from: classes.dex */
public final class C1708l {

    /* renamed from: a */
    private static final int[] f7491a = {1, 2, 3, 6};

    /* renamed from: b */
    private static final int[] f7492b = {48000, 44100, LogType.UNEXP_KNOWN_REASON};

    /* renamed from: c */
    private static final int[] f7493c = {24000, 22050, 16000};

    /* renamed from: d */
    private static final int[] f7494d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    private static final int[] f7495e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, LogType.UNEXP, 320, 384, 448, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, 576, 640};

    /* renamed from: f */
    private static final int[] f7496f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: c.i.a.a.c2.l$b */
    /* loaded from: classes.dex */
    public static final class C1710b {

        /* renamed from: a */
        public final String f7497a;

        /* renamed from: b */
        public final int f7498b;

        /* renamed from: c */
        public final int f7499c;

        /* renamed from: d */
        public final int f7500d;

        /* renamed from: e */
        public final int f7501e;

        /* renamed from: f */
        public final int f7502f;

        private C1710b(String str, int i, int i2, int i3, int i4, int i5) {
            this.f7497a = str;
            this.f7498b = i;
            this.f7500d = i2;
            this.f7499c = i3;
            this.f7501e = i4;
            this.f7502f = i5;
        }
    }

    /* renamed from: a */
    public static int m20103a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((C2476p0.m17443G(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - position;
            }
        }
        return -1;
    }

    /* renamed from: b */
    private static int m20102b(int i, int i2) {
        int i3 = i2 / 2;
        if (i >= 0) {
            int[] iArr = f7492b;
            if (i >= iArr.length || i2 < 0) {
                return -1;
            }
            int[] iArr2 = f7496f;
            if (i3 >= iArr2.length) {
                return -1;
            }
            int i4 = iArr[i];
            if (i4 == 44100) {
                return (iArr2[i3] + (i2 % 2)) * 2;
            }
            int i5 = f7495e[i3];
            return i4 == 32000 ? i5 * 6 : i5 * 4;
        }
        return -1;
    }

    /* renamed from: c */
    public static C2521v0 m20101c(C2437b0 c2437b0, String str, String str2, C1836t c1836t) {
        int i = f7492b[(c2437b0.m17621D() & 192) >> 6];
        int m17621D = c2437b0.m17621D();
        int i2 = f7494d[(m17621D & 56) >> 3];
        if ((m17621D & 4) != 0) {
            i2++;
        }
        return new C2521v0.C2523b().m17024S(str).m17007e0("audio/ac3").m17035H(i2).m17005f0(i).m17031L(c1836t).m17021V(str2).m17038E();
    }

    /* renamed from: d */
    public static int m20100d(ByteBuffer byteBuffer) {
        int i = 3;
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
                i = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
            }
            return f7491a[i] * LogType.UNEXP;
        }
        return 1536;
    }

    /* renamed from: e */
    public static C1710b m20099e(C2435a0 c2435a0) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int m17636h;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int m17639e = c2435a0.m17639e();
        c2435a0.m17626r(40);
        boolean z = c2435a0.m17636h(5) > 10;
        c2435a0.m17628p(m17639e);
        int i11 = -1;
        if (z) {
            c2435a0.m17626r(16);
            int m17636h2 = c2435a0.m17636h(2);
            if (m17636h2 == 0) {
                i11 = 0;
            } else if (m17636h2 == 1) {
                i11 = 1;
            } else if (m17636h2 == 2) {
                i11 = 2;
            }
            c2435a0.m17626r(3);
            int m17636h3 = (c2435a0.m17636h(11) + 1) * 2;
            int m17636h4 = c2435a0.m17636h(2);
            if (m17636h4 == 3) {
                i7 = f7493c[c2435a0.m17636h(2)];
                m17636h = 3;
                i6 = 6;
            } else {
                m17636h = c2435a0.m17636h(2);
                i6 = f7491a[m17636h];
                i7 = f7492b[m17636h4];
            }
            int i12 = i6 * LogType.UNEXP;
            int m17636h5 = c2435a0.m17636h(3);
            boolean m17637g = c2435a0.m17637g();
            int i13 = f7494d[m17636h5] + (m17637g ? 1 : 0);
            c2435a0.m17626r(10);
            if (c2435a0.m17637g()) {
                c2435a0.m17626r(8);
            }
            if (m17636h5 == 0) {
                c2435a0.m17626r(5);
                if (c2435a0.m17637g()) {
                    c2435a0.m17626r(8);
                }
            }
            if (i11 == 1 && c2435a0.m17637g()) {
                c2435a0.m17626r(16);
            }
            if (c2435a0.m17637g()) {
                if (m17636h5 > 2) {
                    c2435a0.m17626r(2);
                }
                if ((m17636h5 & 1) == 0 || m17636h5 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    c2435a0.m17626r(6);
                }
                if ((m17636h5 & 4) != 0) {
                    c2435a0.m17626r(i9);
                }
                if (m17637g && c2435a0.m17637g()) {
                    c2435a0.m17626r(5);
                }
                if (i11 == 0) {
                    if (c2435a0.m17637g()) {
                        i10 = 6;
                        c2435a0.m17626r(6);
                    } else {
                        i10 = 6;
                    }
                    if (m17636h5 == 0 && c2435a0.m17637g()) {
                        c2435a0.m17626r(i10);
                    }
                    if (c2435a0.m17637g()) {
                        c2435a0.m17626r(i10);
                    }
                    int m17636h6 = c2435a0.m17636h(2);
                    if (m17636h6 == 1) {
                        c2435a0.m17626r(5);
                    } else if (m17636h6 == 2) {
                        c2435a0.m17626r(12);
                    } else if (m17636h6 == 3) {
                        int m17636h7 = c2435a0.m17636h(5);
                        if (c2435a0.m17637g()) {
                            c2435a0.m17626r(5);
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(4);
                            }
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(4);
                            }
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(4);
                            }
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(4);
                            }
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(4);
                            }
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(4);
                            }
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(4);
                            }
                            if (c2435a0.m17637g()) {
                                if (c2435a0.m17637g()) {
                                    c2435a0.m17626r(4);
                                }
                                if (c2435a0.m17637g()) {
                                    c2435a0.m17626r(4);
                                }
                            }
                        }
                        if (c2435a0.m17637g()) {
                            c2435a0.m17626r(5);
                            if (c2435a0.m17637g()) {
                                c2435a0.m17626r(7);
                                if (c2435a0.m17637g()) {
                                    c2435a0.m17626r(8);
                                }
                            }
                        }
                        c2435a0.m17626r((m17636h7 + 2) * 8);
                        c2435a0.m17641c();
                    }
                    if (m17636h5 < 2) {
                        if (c2435a0.m17637g()) {
                            c2435a0.m17626r(14);
                        }
                        if (m17636h5 == 0 && c2435a0.m17637g()) {
                            c2435a0.m17626r(14);
                        }
                    }
                    if (c2435a0.m17637g()) {
                        if (m17636h == 0) {
                            c2435a0.m17626r(5);
                        } else {
                            for (int i14 = 0; i14 < i6; i14++) {
                                if (c2435a0.m17637g()) {
                                    c2435a0.m17626r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c2435a0.m17637g()) {
                c2435a0.m17626r(5);
                if (m17636h5 == 2) {
                    c2435a0.m17626r(4);
                }
                if (m17636h5 >= 6) {
                    c2435a0.m17626r(2);
                }
                if (c2435a0.m17637g()) {
                    c2435a0.m17626r(8);
                }
                if (m17636h5 == 0 && c2435a0.m17637g()) {
                    c2435a0.m17626r(8);
                }
                if (m17636h4 < 3) {
                    c2435a0.m17627q();
                }
            }
            if (i11 == 0 && m17636h != 3) {
                c2435a0.m17627q();
            }
            if (i11 != 2 || (m17636h != 3 && !c2435a0.m17637g())) {
                i8 = 6;
            } else {
                i8 = 6;
                c2435a0.m17626r(6);
            }
            str = (c2435a0.m17637g() && c2435a0.m17636h(i8) == 1 && c2435a0.m17636h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = i11;
            i5 = i12;
            i = m17636h3;
            i2 = i7;
            i3 = i13;
        } else {
            c2435a0.m17626r(32);
            int m17636h8 = c2435a0.m17636h(2);
            String str2 = m17636h8 == 3 ? null : "audio/ac3";
            int m20102b = m20102b(m17636h8, c2435a0.m17636h(6));
            c2435a0.m17626r(8);
            int m17636h9 = c2435a0.m17636h(3);
            if ((m17636h9 & 1) != 0 && m17636h9 != 1) {
                c2435a0.m17626r(2);
            }
            if ((m17636h9 & 4) != 0) {
                c2435a0.m17626r(2);
            }
            if (m17636h9 == 2) {
                c2435a0.m17626r(2);
            }
            int[] iArr = f7492b;
            str = str2;
            i = m20102b;
            i2 = m17636h8 < iArr.length ? iArr[m17636h8] : -1;
            i3 = f7494d[m17636h9] + (c2435a0.m17637g() ? 1 : 0);
            i4 = -1;
            i5 = 1536;
        }
        return new C1710b(str, i4, i3, i2, i, i5);
    }

    /* renamed from: f */
    public static int m20098f(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (!(((bArr[5] & 248) >> 3) > 10)) {
            return m20102b((bArr[4] & 192) >> 6, bArr[4] & 63);
        }
        return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
    }

    /* renamed from: g */
    public static C2521v0 m20097g(C2437b0 c2437b0, String str, String str2, C1836t c1836t) {
        c2437b0.m17608Q(2);
        int i = f7492b[(c2437b0.m17621D() & 192) >> 6];
        int m17621D = c2437b0.m17621D();
        int i2 = f7494d[(m17621D & 14) >> 1];
        if ((m17621D & 1) != 0) {
            i2++;
        }
        if (((c2437b0.m17621D() & 30) >> 1) > 0 && (2 & c2437b0.m17621D()) != 0) {
            i2 += 2;
        }
        return new C2521v0.C2523b().m17024S(str).m17007e0((c2437b0.m17607a() <= 0 || (c2437b0.m17621D() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").m17035H(i2).m17005f0(i).m17031L(c1836t).m17021V(str2).m17038E();
    }

    /* renamed from: h */
    public static int m20096h(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: i */
    public static int m20095i(byte[] bArr) {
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
