package p451h.p452k0.p459i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7623a;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;
import p451h.p452k0.C7687b;
import p451h.p452k0.p459i.C7773d;
import p466i.AbstractC7936c0;
import p466i.AbstractC7954h;
import p466i.C7942d0;
import p466i.C7949f;
import p466i.C7955i;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.k0.i.h */
/* loaded from: classes2.dex */
public final class C7798h implements Closeable {

    /* renamed from: a */
    private static final Logger f30749a;

    /* renamed from: b */
    public static final C7799a f30750b = new C7799a(null);

    /* renamed from: c */
    private final C7800b f30751c;

    /* renamed from: d */
    private final C7773d.C7774a f30752d;

    /* renamed from: e */
    private final AbstractC7954h f30753e;

    /* renamed from: f */
    private final boolean f30754f;

    /* renamed from: h.k0.i.h$a */
    /* loaded from: classes2.dex */
    public static final class C7799a {
        private C7799a() {
        }

        public /* synthetic */ C7799a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final Logger m1154a() {
            return C7798h.f30749a;
        }

        /* renamed from: b */
        public final int m1153b(int i, int i2, int i3) {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
        }
    }

    /* renamed from: h.k0.i.h$b */
    /* loaded from: classes2.dex */
    public static final class C7800b implements AbstractC7936c0 {

        /* renamed from: a */
        private int f30755a;

        /* renamed from: b */
        private int f30756b;

        /* renamed from: c */
        private int f30757c;

        /* renamed from: d */
        private int f30758d;

        /* renamed from: e */
        private int f30759e;

        /* renamed from: f */
        private final AbstractC7954h f30760f;

        public C7800b(AbstractC7954h abstractC7954h) {
            C7603l.m1980e(abstractC7954h, "source");
            this.f30760f = abstractC7954h;
        }

        /* renamed from: d */
        private final void m1147d() {
            int i = this.f30757c;
            int m1635G = C7687b.m1635G(this.f30760f);
            this.f30758d = m1635G;
            this.f30755a = m1635G;
            int m1616b = C7687b.m1616b(this.f30760f.readByte(), 255);
            this.f30756b = C7687b.m1616b(this.f30760f.readByte(), 255);
            C7799a c7799a = C7798h.f30750b;
            if (c7799a.m1154a().isLoggable(Level.FINE)) {
                c7799a.m1154a().fine(C7776e.f30631e.m1252c(true, this.f30757c, this.f30755a, m1616b, this.f30756b));
            }
            int readInt = this.f30760f.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f30757c = readInt;
            if (m1616b == 9) {
                if (readInt != i) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
                return;
            }
            throw new IOException(m1616b + " != TYPE_CONTINUATION");
        }

        /* renamed from: D */
        public final void m1152D(int i) {
            this.f30758d = i;
        }

        /* renamed from: E */
        public final void m1151E(int i) {
            this.f30755a = i;
        }

        /* renamed from: F */
        public final void m1150F(int i) {
            this.f30759e = i;
        }

        /* renamed from: G */
        public final void m1149G(int i) {
            this.f30757c = i;
        }

        /* renamed from: b */
        public final int m1148b() {
            return this.f30758d;
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            while (true) {
                int i = this.f30758d;
                if (i != 0) {
                    long mo352c = this.f30760f.mo352c(c7949f, Math.min(j, i));
                    if (mo352c == -1) {
                        return -1L;
                    }
                    this.f30758d -= (int) mo352c;
                    return mo352c;
                }
                this.f30760f.skip(this.f30759e);
                this.f30759e = 0;
                if ((this.f30756b & 4) != 0) {
                    return -1L;
                }
                m1147d();
            }
        }

        @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: f */
        public C7942d0 mo552f() {
            return this.f30760f.mo552f();
        }

        /* renamed from: n */
        public final void m1146n(int i) {
            this.f30756b = i;
        }
    }

    /* renamed from: h.k0.i.h$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7801c {
        /* renamed from: a */
        void mo1145a();

        /* renamed from: c */
        void mo1144c(boolean z, C7814m c7814m);

        /* renamed from: d */
        void mo1143d(boolean z, int i, int i2, List<C7771c> list);

        /* renamed from: e */
        void mo1142e(int i, long j);

        /* renamed from: f */
        void mo1141f(boolean z, int i, AbstractC7954h abstractC7954h, int i2);

        /* renamed from: g */
        void mo1140g(boolean z, int i, int i2);

        /* renamed from: h */
        void mo1139h(int i, int i2, int i3, boolean z);

        /* renamed from: i */
        void mo1138i(int i, EnumC7769b enumC7769b);

        /* renamed from: j */
        void mo1137j(int i, int i2, List<C7771c> list);

        /* renamed from: k */
        void mo1136k(int i, EnumC7769b enumC7769b, C7955i c7955i);
    }

    static {
        Logger logger = Logger.getLogger(C7776e.class.getName());
        C7603l.m1981d(logger, "Logger.getLogger(Http2::class.java.name)");
        f30749a = logger;
    }

    public C7798h(AbstractC7954h abstractC7954h, boolean z) {
        C7603l.m1980e(abstractC7954h, "source");
        this.f30753e = abstractC7954h;
        this.f30754f = z;
        C7800b c7800b = new C7800b(abstractC7954h);
        this.f30751c = c7800b;
        this.f30752d = new C7773d.C7774a(c7800b, 4096, 0, 4, null);
    }

    /* renamed from: D */
    private final void m1168D(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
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
                i4 = C7687b.m1616b(this.f30753e.readByte(), 255);
            }
            abstractC7801c.mo1141f(z2, i3, this.f30753e, f30750b.m1153b(i, i2, i4));
            this.f30753e.skip(i4);
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    /* renamed from: E */
    private final void m1167E(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        if (i < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i);
        } else if (i3 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        } else {
            int readInt = this.f30753e.readInt();
            int readInt2 = this.f30753e.readInt();
            int i4 = i - 8;
            EnumC7769b m1286a = EnumC7769b.Companion.m1286a(readInt2);
            if (m1286a == null) {
                throw new IOException("TYPE_GOAWAY unexpected error code: " + readInt2);
            }
            C7955i c7955i = C7955i.f31121a;
            if (i4 > 0) {
                c7955i = this.f30753e.mo556a(i4);
            }
            abstractC7801c.mo1136k(readInt, m1286a, c7955i);
        }
    }

    /* renamed from: F */
    private final List<C7771c> m1166F(int i, int i2, int i3, int i4) {
        this.f30751c.m1152D(i);
        C7800b c7800b = this.f30751c;
        c7800b.m1151E(c7800b.m1148b());
        this.f30751c.m1150F(i2);
        this.f30751c.m1146n(i3);
        this.f30751c.m1149G(i4);
        this.f30752d.m1269k();
        return this.f30752d.m1275e();
    }

    /* renamed from: G */
    private final void m1165G(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        if (i3 != 0) {
            int i4 = 0;
            boolean z = (i2 & 1) != 0;
            if ((i2 & 8) != 0) {
                i4 = C7687b.m1616b(this.f30753e.readByte(), 255);
            }
            if ((i2 & 32) != 0) {
                m1163I(abstractC7801c, i3);
                i -= 5;
            }
            abstractC7801c.mo1143d(z, i3, -1, m1166F(f30750b.m1153b(i, i2, i4), i4, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    /* renamed from: H */
    private final void m1164H(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        if (i != 8) {
            throw new IOException("TYPE_PING length != 8: " + i);
        } else if (i3 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        } else {
            int readInt = this.f30753e.readInt();
            int readInt2 = this.f30753e.readInt();
            boolean z = true;
            if ((i2 & 1) == 0) {
                z = false;
            }
            abstractC7801c.mo1140g(z, readInt, readInt2);
        }
    }

    /* renamed from: I */
    private final void m1163I(AbstractC7801c abstractC7801c, int i) {
        int readInt = this.f30753e.readInt();
        abstractC7801c.mo1139h(i, readInt & SubsamplingScaleImageView.TILE_SIZE_AUTO, C7687b.m1616b(this.f30753e.readByte(), 255) + 1, (readInt & ((int) IjkMediaMeta.AV_CH_WIDE_LEFT)) != 0);
    }

    /* renamed from: J */
    private final void m1162J(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        if (i == 5) {
            if (i3 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            m1163I(abstractC7801c, i3);
            return;
        }
        throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
    }

    /* renamed from: K */
    private final void m1161K(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        if (i3 != 0) {
            int m1616b = (i2 & 8) != 0 ? C7687b.m1616b(this.f30753e.readByte(), 255) : 0;
            abstractC7801c.mo1137j(i3, this.f30753e.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO, m1166F(f30750b.m1153b(i - 4, i2, m1616b), m1616b, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    /* renamed from: L */
    private final void m1160L(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        if (i != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
        } else if (i3 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        } else {
            int readInt = this.f30753e.readInt();
            EnumC7769b m1286a = EnumC7769b.Companion.m1286a(readInt);
            if (m1286a != null) {
                abstractC7801c.mo1138i(i3, m1286a);
                return;
            }
            throw new IOException("TYPE_RST_STREAM unexpected error code: " + readInt);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
        throw new java.io.IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + r4);
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m1159M(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        C7626c m1913h;
        C7623a m1914g;
        if (i3 == 0) {
            if ((i2 & 1) != 0) {
                if (i != 0) {
                    throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                }
                abstractC7801c.mo1145a();
                return;
            } else if (i % 6 != 0) {
                throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i);
            } else {
                C7814m c7814m = new C7814m();
                m1913h = C7630f.m1913h(0, i);
                m1914g = C7630f.m1914g(m1913h, 6);
                int m1937b = m1914g.m1937b();
                int m1936c = m1914g.m1936c();
                int m1935d = m1914g.m1935d();
                if (m1935d < 0 ? m1937b >= m1936c : m1937b <= m1936c) {
                    while (true) {
                        int m1615c = C7687b.m1615c(this.f30753e.readShort(), 65535);
                        int readInt = this.f30753e.readInt();
                        if (m1615c != 2) {
                            if (m1615c == 3) {
                                m1615c = 4;
                            } else if (m1615c == 4) {
                                m1615c = 7;
                                if (readInt < 0) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                }
                            } else if (m1615c == 5 && (readInt < 16384 || readInt > 16777215)) {
                                break;
                            }
                        } else if (readInt != 0 && readInt != 1) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                        }
                        c7814m.m1062h(m1615c, readInt);
                        if (m1937b == m1936c) {
                            break;
                        }
                        m1937b += m1935d;
                    }
                }
                abstractC7801c.mo1144c(false, c7814m);
                return;
            }
        }
        throw new IOException("TYPE_SETTINGS streamId != 0");
    }

    /* renamed from: N */
    private final void m1158N(AbstractC7801c abstractC7801c, int i, int i2, int i3) {
        if (i != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i);
        }
        long m1614d = C7687b.m1614d(this.f30753e.readInt(), 2147483647L);
        if (m1614d == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        abstractC7801c.mo1142e(i3, m1614d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30753e.close();
    }

    /* renamed from: d */
    public final boolean m1156d(boolean z, AbstractC7801c abstractC7801c) {
        C7603l.m1980e(abstractC7801c, "handler");
        try {
            this.f30753e.mo540y(9L);
            int m1635G = C7687b.m1635G(this.f30753e);
            if (m1635G > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + m1635G);
            }
            int m1616b = C7687b.m1616b(this.f30753e.readByte(), 255);
            int m1616b2 = C7687b.m1616b(this.f30753e.readByte(), 255);
            int readInt = this.f30753e.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO;
            Logger logger = f30749a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C7776e.f30631e.m1252c(true, readInt, m1635G, m1616b, m1616b2));
            }
            if (z && m1616b != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + C7776e.f30631e.m1253b(m1616b));
            }
            switch (m1616b) {
                case 0:
                    m1168D(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 1:
                    m1165G(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 2:
                    m1162J(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 3:
                    m1160L(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 4:
                    m1159M(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 5:
                    m1161K(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 6:
                    m1164H(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 7:
                    m1167E(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                case 8:
                    m1158N(abstractC7801c, m1635G, m1616b2, readInt);
                    return true;
                default:
                    this.f30753e.skip(m1635G);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: n */
    public final void m1155n(AbstractC7801c abstractC7801c) {
        C7603l.m1980e(abstractC7801c, "handler");
        if (this.f30754f) {
            if (!m1156d(true, abstractC7801c)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        AbstractC7954h abstractC7954h = this.f30753e;
        C7955i c7955i = C7776e.f30627a;
        C7955i mo556a = abstractC7954h.mo556a(c7955i.m635s());
        Logger logger = f30749a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C7687b.m1601q("<< CONNECTION " + mo556a.mo525i(), new Object[0]));
        }
        if (!(!C7603l.m1984a(c7955i, mo556a))) {
            return;
        }
        throw new IOException("Expected a connection header but was " + mo556a.m633v());
    }
}
