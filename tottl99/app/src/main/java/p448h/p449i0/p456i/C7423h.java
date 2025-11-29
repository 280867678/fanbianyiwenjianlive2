package p448h.p449i0.p456i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7253a;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;
import p448h.p449i0.C7313b;
import p448h.p449i0.p456i.C7398d;
import p462i.AbstractC7543b0;
import p462i.AbstractC7561h;
import p462i.C7545c0;
import p462i.C7557f;
import p462i.C7562i;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.i.h */
/* loaded from: classes2.dex */
public final class C7423h implements Closeable {

    /* renamed from: a */
    private static final Logger f27137a;

    /* renamed from: b */
    public static final C7424a f27138b = new C7424a(null);

    /* renamed from: c */
    private final C7425b f27139c;

    /* renamed from: d */
    private final C7398d.C7399a f27140d;

    /* renamed from: e */
    private final AbstractC7561h f27141e;

    /* renamed from: f */
    private final boolean f27142f;

    /* renamed from: h.i0.i.h$a */
    /* loaded from: classes2.dex */
    public static final class C7424a {
        private C7424a() {
        }

        public /* synthetic */ C7424a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final Logger mo25638a() {
            return C7423h.f27137a;
        }

        /* renamed from: b */
        public final int mo25639b(int i, int i2, int i3) {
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
    public static final class C7425b implements AbstractC7543b0 {

        /* renamed from: a */
        private int f27143a;

        /* renamed from: b */
        private int f27144b;

        /* renamed from: c */
        private int f27145c;

        /* renamed from: d */
        private int f27146d;

        /* renamed from: e */
        private int f27147e;

        /* renamed from: f */
        private final AbstractC7561h f27148f;

        public C7425b(AbstractC7561h abstractC7561h) {
            C7234l.m30617e(abstractC7561h, "source");
            this.f27148f = abstractC7561h;
        }

        /* renamed from: d */
        private final void m31533d() {
            int i = this.f27145c;
            int m30983G = C7313b.m30983G(this.f27148f);
            this.f27146d = m30983G;
            this.f27143a = m30983G;
            int m31000b = C7313b.m31000b(this.f27148f.readByte(), 255);
            this.f27144b = C7313b.m31000b(this.f27148f.readByte(), 255);
            C7424a c7424a = C7423h.f27138b;
            if (c7424a.mo25638a().isLoggable(Level.FINE)) {
                c7424a.mo25638a().fine(C7401e.f27019e.mo25572c(true, this.f27145c, this.f27143a, m31000b, this.f27144b));
            }
            int readInt = this.f27148f.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f27145c = readInt;
            if (m31000b == 9) {
                if (readInt != i) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
                return;
            }
            throw new IOException(m31000b + " != TYPE_CONTINUATION");
        }

        /* renamed from: B */
        public final void mo25640B(int i) {
            this.f27146d = i;
        }

        /* renamed from: C */
        public final void mo25641C(int i) {
            this.f27143a = i;
        }

        /* renamed from: D */
        public final void mo25642D(int i) {
            this.f27147e = i;
        }

        /* renamed from: E */
        public final void mo25643E(int i) {
            this.f27145c = i;
        }

        /* renamed from: b */
        public final int mo25644b() {
            return this.f27146d;
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            while (true) {
                int i = this.f27146d;
                if (i != 0) {
                    long mo25333c = this.f27148f.mo25333c(c7557f, Math.min(j, i));
                    if (mo25333c == -1) {
                        return -1L;
                    }
                    this.f27146d -= (int) mo25333c;
                    return mo25333c;
                }
                this.f27148f.skip(this.f27147e);
                this.f27147e = 0;
                if ((this.f27144b & 4) != 0) {
                    return -1L;
                }
                m31533d();
            }
        }

        @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: f */
        public C7545c0 mo25334f() {
            return this.f27148f.mo25334f();
        }

        /* renamed from: l */
        public final void mo25645l(int i) {
            this.f27144b = i;
        }
    }

    /* renamed from: h.i0.i.h$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7426c {
        /* renamed from: a */
        void mo25621a();

        /* renamed from: c */
        void mo25622c(boolean z, C7439m c7439m);

        /* renamed from: d */
        void mo25623d(boolean z, int i, int i2, List<C7396c> list);

        /* renamed from: e */
        void mo25624e(int i, long j);

        /* renamed from: f */
        void mo25625f(boolean z, int i, AbstractC7561h abstractC7561h, int i2);

        /* renamed from: g */
        void mo25626g(boolean z, int i, int i2);

        /* renamed from: h */
        void mo25627h(int i, int i2, int i3, boolean z);

        /* renamed from: i */
        void mo25628i(int i, EnumC7394b enumC7394b);

        /* renamed from: j */
        void mo25629j(int i, int i2, List<C7396c> list);

        /* renamed from: k */
        void mo25630k(int i, EnumC7394b enumC7394b, C7562i c7562i);
    }

    static {
        Logger logger = Logger.getLogger(C7401e.class.getName());
        C7234l.m30616d(logger, "Logger.getLogger(Http2::class.java.name)");
        f27137a = logger;
    }

    public C7423h(AbstractC7561h abstractC7561h, boolean z) {
        C7234l.m30617e(abstractC7561h, "source");
        this.f27141e = abstractC7561h;
        this.f27142f = z;
        C7425b c7425b = new C7425b(abstractC7561h);
        this.f27139c = c7425b;
        this.f27140d = new C7398d.C7399a(c7425b, 4096, 0, 4, null);
    }

    /* renamed from: B */
    private final void m31517B(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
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
                i4 = C7313b.m31000b(this.f27141e.readByte(), 255);
            }
            abstractC7426c.mo25625f(z2, i3, this.f27141e, f27138b.mo25639b(i, i2, i4));
            this.f27141e.skip(i4);
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    /* renamed from: C */
    private final void m31518C(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        if (i < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i);
        } else if (i3 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        } else {
            int readInt = this.f27141e.readInt();
            int readInt2 = this.f27141e.readInt();
            int i4 = i - 8;
            EnumC7394b mo25553a = EnumC7394b.Companion.mo25553a(readInt2);
            if (mo25553a == null) {
                throw new IOException("TYPE_GOAWAY unexpected error code: " + readInt2);
            }
            C7562i c7562i = C7562i.f27403a;
            if (i4 > 0) {
                c7562i = this.f27141e.mo25990a(i4);
            }
            abstractC7426c.mo25630k(readInt, mo25553a, c7562i);
        }
    }

    /* renamed from: D */
    private final List<C7396c> m31519D(int i, int i2, int i3, int i4) {
        this.f27139c.mo25640B(i);
        C7425b c7425b = this.f27139c;
        c7425b.mo25641C(c7425b.mo25644b());
        this.f27139c.mo25642D(i2);
        this.f27139c.mo25645l(i3);
        this.f27139c.mo25643E(i4);
        this.f27140d.mo25564k();
        return this.f27140d.mo25562e();
    }

    /* renamed from: E */
    private final void m31520E(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        if (i3 != 0) {
            int i4 = 0;
            boolean z = (i2 & 1) != 0;
            if ((i2 & 8) != 0) {
                i4 = C7313b.m31000b(this.f27141e.readByte(), 255);
            }
            if ((i2 & 32) != 0) {
                m31522G(abstractC7426c, i3);
                i -= 5;
            }
            abstractC7426c.mo25623d(z, i3, -1, m31519D(f27138b.mo25639b(i, i2, i4), i4, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    /* renamed from: F */
    private final void m31521F(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        if (i != 8) {
            throw new IOException("TYPE_PING length != 8: " + i);
        } else if (i3 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        } else {
            int readInt = this.f27141e.readInt();
            int readInt2 = this.f27141e.readInt();
            boolean z = true;
            if ((i2 & 1) == 0) {
                z = false;
            }
            abstractC7426c.mo25626g(z, readInt, readInt2);
        }
    }

    /* renamed from: G */
    private final void m31522G(AbstractC7426c abstractC7426c, int i) {
        int readInt = this.f27141e.readInt();
        abstractC7426c.mo25627h(i, readInt & SubsamplingScaleImageView.TILE_SIZE_AUTO, C7313b.m31000b(this.f27141e.readByte(), 255) + 1, (readInt & ((int) IjkMediaMeta.AV_CH_WIDE_LEFT)) != 0);
    }

    /* renamed from: H */
    private final void m31523H(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        if (i == 5) {
            if (i3 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            m31522G(abstractC7426c, i3);
            return;
        }
        throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
    }

    /* renamed from: I */
    private final void m31524I(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        if (i3 != 0) {
            int m31000b = (i2 & 8) != 0 ? C7313b.m31000b(this.f27141e.readByte(), 255) : 0;
            abstractC7426c.mo25629j(i3, this.f27141e.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO, m31519D(f27138b.mo25639b(i - 4, i2, m31000b), m31000b, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    /* renamed from: J */
    private final void m31525J(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        if (i != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
        } else if (i3 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        } else {
            int readInt = this.f27141e.readInt();
            EnumC7394b mo25553a = EnumC7394b.Companion.mo25553a(readInt);
            if (mo25553a != null) {
                abstractC7426c.mo25628i(i3, mo25553a);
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
    private final void m31526K(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        C7256c m30694h;
        C7253a m30693g;
        if (i3 == 0) {
            if ((i2 & 1) != 0) {
                if (i != 0) {
                    throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                }
                abstractC7426c.mo25621a();
                return;
            } else if (i % 6 != 0) {
                throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i);
            } else {
                C7439m c7439m = new C7439m();
                m30694h = C7260f.m30694h(0, i);
                m30693g = C7260f.m30693g(m30694h, 6);
                int mo25046b = m30693g.mo25046b();
                int mo25047c = m30693g.mo25047c();
                int mo25048d = m30693g.mo25048d();
                if (mo25048d < 0 ? mo25046b >= mo25047c : mo25046b <= mo25047c) {
                    while (true) {
                        int m31001c = C7313b.m31001c(this.f27141e.readShort(), 65535);
                        int readInt = this.f27141e.readInt();
                        if (m31001c != 2) {
                            if (m31001c == 3) {
                                m31001c = 4;
                            } else if (m31001c == 4) {
                                m31001c = 7;
                                if (readInt < 0) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                }
                            } else if (m31001c == 5 && (readInt < 16384 || readInt > 16777215)) {
                                break;
                            }
                        } else if (readInt != 0 && readInt != 1) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                        }
                        c7439m.mo25717h(m31001c, readInt);
                        if (mo25046b == mo25047c) {
                            break;
                        }
                        mo25046b += mo25048d;
                    }
                }
                abstractC7426c.mo25622c(false, c7439m);
                return;
            }
        }
        throw new IOException("TYPE_SETTINGS streamId != 0");
    }

    /* renamed from: L */
    private final void m31527L(AbstractC7426c abstractC7426c, int i, int i2, int i3) {
        if (i != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i);
        }
        long m31002d = C7313b.m31002d(this.f27141e.readInt(), 2147483647L);
        if (m31002d == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        abstractC7426c.mo25624e(i3, m31002d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27141e.close();
    }

    /* renamed from: d */
    public final boolean mo25636d(boolean z, AbstractC7426c abstractC7426c) {
        C7234l.m30617e(abstractC7426c, "handler");
        try {
            this.f27141e.mo26032w(9L);
            int m30983G = C7313b.m30983G(this.f27141e);
            if (m30983G > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + m30983G);
            }
            int m31000b = C7313b.m31000b(this.f27141e.readByte(), 255);
            int m31000b2 = C7313b.m31000b(this.f27141e.readByte(), 255);
            int readInt = this.f27141e.readInt() & SubsamplingScaleImageView.TILE_SIZE_AUTO;
            Logger logger = f27137a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C7401e.f27019e.mo25572c(true, readInt, m30983G, m31000b, m31000b2));
            }
            if (z && m31000b != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + C7401e.f27019e.mo25571b(m31000b));
            }
            switch (m31000b) {
                case 0:
                    m31517B(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 1:
                    m31520E(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 2:
                    m31523H(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 3:
                    m31525J(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 4:
                    m31526K(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 5:
                    m31524I(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 6:
                    m31521F(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 7:
                    m31518C(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                case 8:
                    m31527L(abstractC7426c, m30983G, m31000b2, readInt);
                    return true;
                default:
                    this.f27141e.skip(m30983G);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: l */
    public final void mo25637l(AbstractC7426c abstractC7426c) {
        C7234l.m30617e(abstractC7426c, "handler");
        if (this.f27142f) {
            if (!mo25636d(true, abstractC7426c)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        AbstractC7561h abstractC7561h = this.f27141e;
        C7562i c7562i = C7401e.f27015a;
        C7562i mo25990a = abstractC7561h.mo25990a(c7562i.mo26073s());
        Logger logger = f27137a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C7313b.m31015q("<< CONNECTION " + mo25990a.mo26063i(), new Object[0]));
        }
        if (!(!C7234l.m30613a(c7562i, mo25990a))) {
            return;
        }
        throw new IOException("Expected a connection header but was " + mo25990a.mo26077v());
    }
}
