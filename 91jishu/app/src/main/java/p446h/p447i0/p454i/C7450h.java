package p446h.p447i0.p454i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7280a;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;
import p446h.p447i0.C7340b;
import p446h.p447i0.p454i.C7425d;
import p460i.AbstractC7570b0;
import p460i.AbstractC7588h;
import p460i.C7572c0;
import p460i.C7584f;
import p460i.C7589i;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.i.h */
/* loaded from: classes2.dex */
public final class C7450h implements Closeable {

    /* renamed from: a */
    private static final Logger f29986a;

    /* renamed from: b */
    public static final C7451a f29987b = new C7451a(null);

    /* renamed from: c */
    private final C7452b f29988c;

    /* renamed from: d */
    private final C7425d.C7426a f29989d;

    /* renamed from: e */
    private final AbstractC7588h f29990e;

    /* renamed from: f */
    private final boolean f29991f;

    /* renamed from: h.i0.i.h$a */
    /* loaded from: classes2.dex */
    public static final class C7451a {
        private C7451a() {
        }

        public /* synthetic */ C7451a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final Logger m1054a() {
            return C7450h.f29986a;
        }

        /* renamed from: b */
        public final int m1053b(int i, int i2, int i3) {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
        }
    }

    /* renamed from: h.i0.i.h$b */
    /* loaded from: classes2.dex */
    public static final class C7452b implements AbstractC7570b0 {

        /* renamed from: a */
        private int f29992a;

        /* renamed from: b */
        private int f29993b;

        /* renamed from: c */
        private int f29994c;

        /* renamed from: d */
        private int f29995d;

        /* renamed from: e */
        private int f29996e;

        /* renamed from: f */
        private final AbstractC7588h f29997f;

        public C7452b(AbstractC7588h abstractC7588h) {
            C7261l.m1863e(abstractC7588h, "source");
            this.f29997f = abstractC7588h;
        }

        /* renamed from: d */
        private final void m1047d() {
            int i = this.f29994c;
            int m1531G = C7340b.m1531G(this.f29997f);
            this.f29995d = m1531G;
            this.f29992a = m1531G;
            int m1514b = C7340b.m1514b(this.f29997f.readByte(), 255);
            this.f29993b = C7340b.m1514b(this.f29997f.readByte(), 255);
            C7451a c7451a = C7450h.f29987b;
            if (c7451a.m1054a().isLoggable(Level.FINE)) {
                c7451a.m1054a().fine(C7428e.f29868e.m1153c(true, this.f29994c, this.f29992a, m1514b, this.f29993b));
            }
            int readInt = this.f29997f.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f29994c = readInt;
            if (m1514b == 9) {
                if (readInt != i) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
                return;
            }
            throw new IOException(m1514b + " != TYPE_CONTINUATION");
        }

        /* renamed from: B */
        public final void m1052B(int i) {
            this.f29995d = i;
        }

        /* renamed from: C */
        public final void m1051C(int i) {
            this.f29992a = i;
        }

        /* renamed from: D */
        public final void m1050D(int i) {
            this.f29996e = i;
        }

        /* renamed from: E */
        public final void m1049E(int i) {
            this.f29994c = i;
        }

        /* renamed from: b */
        public final int m1048b() {
            return this.f29995d;
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            while (true) {
                int i = this.f29995d;
                if (i != 0) {
                    long mo320c = this.f29997f.mo320c(c7584f, Math.min(j, i));
                    if (mo320c == -1) {
                        return -1L;
                    }
                    this.f29995d -= (int) mo320c;
                    return mo320c;
                }
                this.f29997f.skip(this.f29996e);
                this.f29996e = 0;
                if ((this.f29993b & 4) != 0) {
                    return -1L;
                }
                m1047d();
            }
        }

        @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: f */
        public C7572c0 mo522f() {
            return this.f29997f.mo522f();
        }

        /* renamed from: l */
        public final void m1046l(int i) {
            this.f29993b = i;
        }
    }

    /* renamed from: h.i0.i.h$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7453c {
        /* renamed from: a */
        void mo1045a();

        /* renamed from: c */
        void mo1044c(boolean z, C7466m c7466m);

        /* renamed from: d */
        void mo1043d(boolean z, int i, int i2, List<C7423c> list);

        /* renamed from: e */
        void mo1042e(int i, long j);

        /* renamed from: f */
        void mo1041f(boolean z, int i, AbstractC7588h abstractC7588h, int i2);

        /* renamed from: g */
        void mo1040g(boolean z, int i, int i2);

        /* renamed from: h */
        void mo1039h(int i, int i2, int i3, boolean z);

        /* renamed from: i */
        void mo1038i(int i, EnumC7421b enumC7421b);

        /* renamed from: j */
        void mo1037j(int i, int i2, List<C7423c> list);

        /* renamed from: k */
        void mo1036k(int i, EnumC7421b enumC7421b, C7589i c7589i);
    }

    static {
        Logger logger = Logger.getLogger(C7428e.class.getName());
        C7261l.m1864d(logger, "Logger.getLogger(Http2::class.java.name)");
        f29986a = logger;
    }

    public C7450h(AbstractC7588h abstractC7588h, boolean z) {
        C7261l.m1863e(abstractC7588h, "source");
        this.f29990e = abstractC7588h;
        this.f29991f = z;
        C7452b c7452b = new C7452b(abstractC7588h);
        this.f29988c = c7452b;
        this.f29989d = new C7425d.C7426a(c7452b, 4096, 0, 4, null);
    }

    /* renamed from: B */
    private final void m1068B(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i3 != 0) {
            int i4 = 0;
            boolean z = true;
            boolean z2 = (i2 & 1) != 0;
            if ((i2 & 32) == 0) {
                z = false;
            }
            if (z) {
                throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            }
            if ((i2 & 8) != 0) {
                i4 = C7340b.m1514b(this.f29990e.readByte(), 255);
            }
            abstractC7453c.mo1041f(z2, i3, this.f29990e, f29987b.m1053b(i, i2, i4));
            this.f29990e.skip(i4);
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    /* renamed from: C */
    private final void m1067C(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i);
        } else if (i3 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        } else {
            int readInt = this.f29990e.readInt();
            int readInt2 = this.f29990e.readInt();
            int i4 = i - 8;
            EnumC7421b m1187a = EnumC7421b.Companion.m1187a(readInt2);
            if (m1187a == null) {
                throw new IOException("TYPE_GOAWAY unexpected error code: " + readInt2);
            }
            C7589i c7589i = C7589i.f30252a;
            if (i4 > 0) {
                c7589i = this.f29990e.mo526a(i4);
            }
            abstractC7453c.mo1036k(readInt, m1187a, c7589i);
        }
    }

    /* renamed from: D */
    private final List<C7423c> m1066D(int i, int i2, int i3, int i4) {
        this.f29988c.m1052B(i);
        C7452b c7452b = this.f29988c;
        c7452b.m1051C(c7452b.m1048b());
        this.f29988c.m1050D(i2);
        this.f29988c.m1046l(i3);
        this.f29988c.m1049E(i4);
        this.f29989d.m1170k();
        return this.f29989d.m1176e();
    }

    /* renamed from: E */
    private final void m1065E(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i3 != 0) {
            int i4 = 0;
            boolean z = (i2 & 1) != 0;
            if ((i2 & 8) != 0) {
                i4 = C7340b.m1514b(this.f29990e.readByte(), 255);
            }
            if ((i2 & 32) != 0) {
                m1063G(abstractC7453c, i3);
                i -= 5;
            }
            abstractC7453c.mo1043d(z, i3, -1, m1066D(f29987b.m1053b(i, i2, i4), i4, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    /* renamed from: F */
    private final void m1064F(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i != 8) {
            throw new IOException("TYPE_PING length != 8: " + i);
        } else if (i3 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        } else {
            int readInt = this.f29990e.readInt();
            int readInt2 = this.f29990e.readInt();
            boolean z = true;
            if ((i2 & 1) == 0) {
                z = false;
            }
            abstractC7453c.mo1040g(z, readInt, readInt2);
        }
    }

    /* renamed from: G */
    private final void m1063G(AbstractC7453c abstractC7453c, int i) {
        int readInt = this.f29990e.readInt();
        abstractC7453c.mo1039h(i, readInt & SubsamplingScaleImageView.TILE_SIZE_AUTO, C7340b.m1514b(this.f29990e.readByte(), 255) + 1, (readInt & ((int) IjkMediaMeta.AV_CH_WIDE_LEFT)) != 0);
    }

    /* renamed from: H */
    private final void m1062H(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i == 5) {
            if (i3 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            m1063G(abstractC7453c, i3);
            return;
        }
        throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
    }

    /* renamed from: I */
    private final void m1061I(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i3 != 0) {
            int m1514b = (i2 & 8) != 0 ? C7340b.m1514b(this.f29990e.readByte(), 255) : 0;
            abstractC7453c.mo1037j(i3, this.f29990e.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO, m1066D(f29987b.m1053b(i - 4, i2, m1514b), m1514b, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    /* renamed from: J */
    private final void m1060J(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
        } else if (i3 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        } else {
            int readInt = this.f29990e.readInt();
            EnumC7421b m1187a = EnumC7421b.Companion.m1187a(readInt);
            if (m1187a != null) {
                abstractC7453c.mo1038i(i3, m1187a);
                return;
            }
            throw new IOException("TYPE_RST_STREAM unexpected error code: " + readInt);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
        throw new java.io.IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + r4);
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m1059K(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        C7283c m1796h;
        C7280a m1797g;
        if (i3 == 0) {
            if ((i2 & 1) != 0) {
                if (i != 0) {
                    throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                }
                abstractC7453c.mo1045a();
                return;
            } else if (i % 6 != 0) {
                throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i);
            } else {
                C7466m c7466m = new C7466m();
                m1796h = C7287f.m1796h(0, i);
                m1797g = C7287f.m1797g(m1796h, 6);
                int m1820b = m1797g.m1820b();
                int m1819c = m1797g.m1819c();
                int m1818d = m1797g.m1818d();
                if (m1818d < 0 ? m1820b >= m1819c : m1820b <= m1819c) {
                    while (true) {
                        int m1513c = C7340b.m1513c(this.f29990e.readShort(), 65535);
                        int readInt = this.f29990e.readInt();
                        if (m1513c != 2) {
                            if (m1513c == 3) {
                                m1513c = 4;
                            } else if (m1513c == 4) {
                                m1513c = 7;
                                if (readInt < 0) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                }
                            } else if (m1513c == 5 && (readInt < 16384 || readInt > 16777215)) {
                                break;
                            }
                        } else if (readInt != 0 && readInt != 1) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                        }
                        c7466m.m962h(m1513c, readInt);
                        if (m1820b == m1819c) {
                            break;
                        }
                        m1820b += m1818d;
                    }
                }
                abstractC7453c.mo1044c(false, c7466m);
                return;
            }
        }
        throw new IOException("TYPE_SETTINGS streamId != 0");
    }

    /* renamed from: L */
    private final void m1058L(AbstractC7453c abstractC7453c, int i, int i2, int i3) {
        if (i != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i);
        }
        long m1512d = C7340b.m1512d(this.f29990e.readInt(), 2147483647L);
        if (m1512d == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        abstractC7453c.mo1042e(i3, m1512d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29990e.close();
    }

    /* renamed from: d */
    public final boolean m1056d(boolean z, AbstractC7453c abstractC7453c) {
        C7261l.m1863e(abstractC7453c, "handler");
        try {
            this.f29990e.mo511w(9L);
            int m1531G = C7340b.m1531G(this.f29990e);
            if (m1531G > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + m1531G);
            }
            int m1514b = C7340b.m1514b(this.f29990e.readByte(), 255);
            int m1514b2 = C7340b.m1514b(this.f29990e.readByte(), 255);
            int readInt = this.f29990e.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO;
            Logger logger = f29986a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C7428e.f29868e.m1153c(true, readInt, m1531G, m1514b, m1514b2));
            }
            if (z && m1514b != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + C7428e.f29868e.m1154b(m1514b));
            }
            switch (m1514b) {
                case 0:
                    m1068B(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 1:
                    m1065E(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 2:
                    m1062H(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 3:
                    m1060J(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 4:
                    m1059K(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 5:
                    m1061I(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 6:
                    m1064F(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 7:
                    m1067C(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                case 8:
                    m1058L(abstractC7453c, m1531G, m1514b2, readInt);
                    return true;
                default:
                    this.f29990e.skip(m1531G);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: l */
    public final void m1055l(AbstractC7453c abstractC7453c) {
        C7261l.m1863e(abstractC7453c, "handler");
        if (this.f29991f) {
            if (!m1056d(true, abstractC7453c)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        AbstractC7588h abstractC7588h = this.f29990e;
        C7589i c7589i = C7428e.f29864a;
        C7589i mo526a = abstractC7588h.mo526a(c7589i.m597s());
        Logger logger = f29986a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C7340b.m1499q("<< CONNECTION " + mo526a.mo495i(), new Object[0]));
        }
        if (!(!C7261l.m1867a(c7589i, mo526a))) {
            return;
        }
        throw new IOException("Expected a connection header but was " + mo526a.m595v());
    }
}
