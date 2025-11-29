package p063c.p120j.p121a.p122a.p124c2;

import com.p385uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.c2.l */
/* loaded from: classes.dex */
public final class C1732l {

    /* renamed from: a */
    private static final int[] f7519a = {1, 2, 3, 6};

    /* renamed from: b */
    private static final int[] f7520b = {48000, 44100, LogType.UNEXP_KNOWN_REASON};

    /* renamed from: c */
    private static final int[] f7521c = {24000, 22050, 16000};

    /* renamed from: d */
    private static final int[] f7522d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    private static final int[] f7523e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, LogType.UNEXP, 320, 384, 448, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, 576, 640};

    /* renamed from: f */
    private static final int[] f7524f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: c.j.a.a.c2.l$b */
    /* loaded from: classes.dex */
    public static final class C1734b {

        /* renamed from: a */
        public final String f7525a;

        /* renamed from: b */
        public final int f7526b;

        /* renamed from: c */
        public final int f7527c;

        /* renamed from: d */
        public final int f7528d;

        /* renamed from: e */
        public final int f7529e;

        /* renamed from: f */
        public final int f7530f;

        private C1734b(String str, int i, int i2, int i3, int i4, int i5) {
            this.f7525a = str;
            this.f7526b = i;
            this.f7528d = i2;
            this.f7527c = i3;
            this.f7529e = i4;
            this.f7530f = i5;
        }
    }

    /* renamed from: a */
    public static int m21110a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((C2500p0.m18450G(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - position;
            }
        }
        return -1;
    }

    /* renamed from: b */
    private static int m21109b(int i, int i2) {
        int i3 = i2 / 2;
        if (i >= 0) {
            int[] iArr = f7520b;
            if (i >= iArr.length || i2 < 0) {
                return -1;
            }
            int[] iArr2 = f7524f;
            if (i3 >= iArr2.length) {
                return -1;
            }
            int i4 = iArr[i];
            if (i4 == 44100) {
                return (iArr2[i3] + (i2 % 2)) * 2;
            }
            int i5 = f7523e[i3];
            return i4 == 32000 ? i5 * 6 : i5 * 4;
        }
        return -1;
    }

    /* renamed from: c */
    public static C2545v0 m21108c(C2461b0 c2461b0, String str, String str2, C1860t c1860t) {
        int i = f7520b[(c2461b0.m18628D() & 192) >> 6];
        int m18628D = c2461b0.m18628D();
        int i2 = f7522d[(m18628D & 56) >> 3];
        if ((m18628D & 4) != 0) {
            i2++;
        }
        return new C2545v0.C2547b().m18031S(str).m18014e0("audio/ac3").m18042H(i2).m18012f0(i).m18038L(c1860t).m18028V(str2).m18045E();
    }

    /* renamed from: d */
    public static int m21107d(ByteBuffer byteBuffer) {
        int i = 3;
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
                i = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
            }
            return f7519a[i] * LogType.UNEXP;
        }
        return 1536;
    }

    /* renamed from: e */
    public static C1734b m21106e(C2459a0 c2459a0) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int m18643h;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int m18646e = c2459a0.m18646e();
        c2459a0.m18633r(40);
        boolean z = c2459a0.m18643h(5) > 10;
        c2459a0.m18635p(m18646e);
        int i11 = -1;
        if (z) {
            c2459a0.m18633r(16);
            int m18643h2 = c2459a0.m18643h(2);
            if (m18643h2 == 0) {
                i11 = 0;
            } else if (m18643h2 == 1) {
                i11 = 1;
            } else if (m18643h2 == 2) {
                i11 = 2;
            }
            c2459a0.m18633r(3);
            int m18643h3 = (c2459a0.m18643h(11) + 1) * 2;
            int m18643h4 = c2459a0.m18643h(2);
            if (m18643h4 == 3) {
                i7 = f7521c[c2459a0.m18643h(2)];
                m18643h = 3;
                i6 = 6;
            } else {
                m18643h = c2459a0.m18643h(2);
                i6 = f7519a[m18643h];
                i7 = f7520b[m18643h4];
            }
            int i12 = i6 * LogType.UNEXP;
            int m18643h5 = c2459a0.m18643h(3);
            boolean m18644g = c2459a0.m18644g();
            int i13 = f7522d[m18643h5] + (m18644g ? 1 : 0);
            c2459a0.m18633r(10);
            if (c2459a0.m18644g()) {
                c2459a0.m18633r(8);
            }
            if (m18643h5 == 0) {
                c2459a0.m18633r(5);
                if (c2459a0.m18644g()) {
                    c2459a0.m18633r(8);
                }
            }
            if (i11 == 1 && c2459a0.m18644g()) {
                c2459a0.m18633r(16);
            }
            if (c2459a0.m18644g()) {
                if (m18643h5 > 2) {
                    c2459a0.m18633r(2);
                }
                if ((m18643h5 & 1) == 0 || m18643h5 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    c2459a0.m18633r(6);
                }
                if ((m18643h5 & 4) != 0) {
                    c2459a0.m18633r(i9);
                }
                if (m18644g && c2459a0.m18644g()) {
                    c2459a0.m18633r(5);
                }
                if (i11 == 0) {
                    if (c2459a0.m18644g()) {
                        i10 = 6;
                        c2459a0.m18633r(6);
                    } else {
                        i10 = 6;
                    }
                    if (m18643h5 == 0 && c2459a0.m18644g()) {
                        c2459a0.m18633r(i10);
                    }
                    if (c2459a0.m18644g()) {
                        c2459a0.m18633r(i10);
                    }
                    int m18643h6 = c2459a0.m18643h(2);
                    if (m18643h6 == 1) {
                        c2459a0.m18633r(5);
                    } else if (m18643h6 == 2) {
                        c2459a0.m18633r(12);
                    } else if (m18643h6 == 3) {
                        int m18643h7 = c2459a0.m18643h(5);
                        if (c2459a0.m18644g()) {
                            c2459a0.m18633r(5);
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(4);
                            }
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(4);
                            }
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(4);
                            }
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(4);
                            }
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(4);
                            }
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(4);
                            }
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(4);
                            }
                            if (c2459a0.m18644g()) {
                                if (c2459a0.m18644g()) {
                                    c2459a0.m18633r(4);
                                }
                                if (c2459a0.m18644g()) {
                                    c2459a0.m18633r(4);
                                }
                            }
                        }
                        if (c2459a0.m18644g()) {
                            c2459a0.m18633r(5);
                            if (c2459a0.m18644g()) {
                                c2459a0.m18633r(7);
                                if (c2459a0.m18644g()) {
                                    c2459a0.m18633r(8);
                                }
                            }
                        }
                        c2459a0.m18633r((m18643h7 + 2) * 8);
                        c2459a0.m18648c();
                    }
                    if (m18643h5 < 2) {
                        if (c2459a0.m18644g()) {
                            c2459a0.m18633r(14);
                        }
                        if (m18643h5 == 0 && c2459a0.m18644g()) {
                            c2459a0.m18633r(14);
                        }
                    }
                    if (c2459a0.m18644g()) {
                        if (m18643h == 0) {
                            c2459a0.m18633r(5);
                        } else {
                            for (int i14 = 0; i14 < i6; i14++) {
                                if (c2459a0.m18644g()) {
                                    c2459a0.m18633r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c2459a0.m18644g()) {
                c2459a0.m18633r(5);
                if (m18643h5 == 2) {
                    c2459a0.m18633r(4);
                }
                if (m18643h5 >= 6) {
                    c2459a0.m18633r(2);
                }
                if (c2459a0.m18644g()) {
                    c2459a0.m18633r(8);
                }
                if (m18643h5 == 0 && c2459a0.m18644g()) {
                    c2459a0.m18633r(8);
                }
                if (m18643h4 < 3) {
                    c2459a0.m18634q();
                }
            }
            if (i11 == 0 && m18643h != 3) {
                c2459a0.m18634q();
            }
            if (i11 != 2 || (m18643h != 3 && !c2459a0.m18644g())) {
                i8 = 6;
            } else {
                i8 = 6;
                c2459a0.m18633r(6);
            }
            str = (c2459a0.m18644g() && c2459a0.m18643h(i8) == 1 && c2459a0.m18643h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = i11;
            i5 = i12;
            i = m18643h3;
            i2 = i7;
            i3 = i13;
        } else {
            c2459a0.m18633r(32);
            int m18643h8 = c2459a0.m18643h(2);
            String str2 = m18643h8 == 3 ? null : "audio/ac3";
            int m21109b = m21109b(m18643h8, c2459a0.m18643h(6));
            c2459a0.m18633r(8);
            int m18643h9 = c2459a0.m18643h(3);
            if ((m18643h9 & 1) != 0 && m18643h9 != 1) {
                c2459a0.m18633r(2);
            }
            if ((m18643h9 & 4) != 0) {
                c2459a0.m18633r(2);
            }
            if (m18643h9 == 2) {
                c2459a0.m18633r(2);
            }
            int[] iArr = f7520b;
            str = str2;
            i = m21109b;
            i2 = m18643h8 < iArr.length ? iArr[m18643h8] : -1;
            i3 = f7522d[m18643h9] + (c2459a0.m18644g() ? 1 : 0);
            i4 = -1;
            i5 = 1536;
        }
        return new C1734b(str, i4, i3, i2, i, i5);
    }

    /* renamed from: f */
    public static int m21105f(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (!(((bArr[5] & 248) >> 3) > 10)) {
            return m21109b((bArr[4] & 192) >> 6, bArr[4] & 63);
        }
        return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
    }

    /* renamed from: g */
    public static C2545v0 m21104g(C2461b0 c2461b0, String str, String str2, C1860t c1860t) {
        c2461b0.m18615Q(2);
        int i = f7520b[(c2461b0.m18628D() & 192) >> 6];
        int m18628D = c2461b0.m18628D();
        int i2 = f7522d[(m18628D & 14) >> 1];
        if ((m18628D & 1) != 0) {
            i2++;
        }
        if (((c2461b0.m18628D() & 30) >> 1) > 0 && (2 & c2461b0.m18628D()) != 0) {
            i2 += 2;
        }
        return new C2545v0.C2547b().m18031S(str).m18014e0((c2461b0.m18614a() <= 0 || (c2461b0.m18628D() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").m18042H(i2).m18012f0(i).m18038L(c1860t).m18028V(str2).m18045E();
    }

    /* renamed from: h */
    public static int m21103h(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: i */
    public static int m21102i(byte[] bArr) {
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
