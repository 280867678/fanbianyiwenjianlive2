package p446h.p447i0.p454i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;
import p446h.p447i0.p454i.C7425d;
import p460i.AbstractC7587g;
import p460i.C7584f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.i.j */
/* loaded from: classes2.dex */
public final class C7459j implements Closeable {

    /* renamed from: c */
    private final C7584f f30028c;

    /* renamed from: d */
    private int f30029d = 16384;

    /* renamed from: e */
    private boolean f30030e;

    /* renamed from: f */
    private final C7425d.C7427b f30031f;

    /* renamed from: g */
    private final AbstractC7587g f30032g;

    /* renamed from: h */
    private final boolean f30033h;

    /* renamed from: b */
    public static final C7460a f30027b = new C7460a(null);

    /* renamed from: a */
    private static final Logger f30026a = Logger.getLogger(C7428e.class.getName());

    /* renamed from: h.i0.i.j$a */
    /* loaded from: classes2.dex */
    public static final class C7460a {
        private C7460a() {
        }

        public /* synthetic */ C7460a(C7256g c7256g) {
            this();
        }
    }

    public C7459j(AbstractC7587g abstractC7587g, boolean z) {
        C7261l.m1863e(abstractC7587g, "sink");
        this.f30032g = abstractC7587g;
        this.f30033h = z;
        C7584f c7584f = new C7584f();
        this.f30028c = c7584f;
        this.f30031f = new C7425d.C7427b(0, false, c7584f, 3, null);
    }

    /* renamed from: L */
    private final void m984L(int i, long j) {
        while (j > 0) {
            long min = Math.min(this.f30029d, j);
            j -= min;
            m993C(i, (int) min, 9, j == 0 ? 4 : 0);
            this.f30032g.mo484o(this.f30028c, min);
        }
    }

    /* renamed from: B */
    public final void m994B(int i, int i2, C7584f c7584f, int i3) {
        m993C(i, i3, 0, i2);
        if (i3 > 0) {
            AbstractC7587g abstractC7587g = this.f30032g;
            C7261l.m1865c(c7584f);
            abstractC7587g.mo484o(c7584f, i3);
        }
    }

    /* renamed from: C */
    public final void m993C(int i, int i2, int i3, int i4) {
        Logger logger = f30026a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C7428e.f29868e.m1153c(false, i, i2, i3, i4));
        }
        boolean z = true;
        if (!(i2 <= this.f30029d)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f30029d + ": " + i2).toString());
        }
        if ((((int) IjkMediaMeta.AV_CH_WIDE_LEFT) & i) != 0) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException(("reserved bit set: " + i).toString());
        }
        C7340b.m1516V(this.f30032g, i2);
        this.f30032g.writeByte(i3 & 255);
        this.f30032g.writeByte(i4 & 255);
        this.f30032g.writeInt(i & SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: D */
    public final synchronized void m992D(int i, EnumC7421b enumC7421b, byte[] bArr) {
        C7261l.m1863e(enumC7421b, "errorCode");
        C7261l.m1863e(bArr, "debugData");
        if (this.f30030e) {
            throw new IOException("closed");
        }
        boolean z = false;
        if (!(enumC7421b.getHttpCode() != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        m993C(0, bArr.length + 8, 7, 0);
        this.f30032g.writeInt(i);
        this.f30032g.writeInt(enumC7421b.getHttpCode());
        if (bArr.length == 0) {
            z = true;
        }
        if (!z) {
            this.f30032g.write(bArr);
        }
        this.f30032g.flush();
    }

    /* renamed from: E */
    public final synchronized void m991E(boolean z, int i, List<C7423c> list) {
        C7261l.m1863e(list, "headerBlock");
        if (this.f30030e) {
            throw new IOException("closed");
        }
        this.f30031f.m1157g(list);
        long m626X = this.f30028c.m626X();
        long min = Math.min(this.f30029d, m626X);
        int i2 = (m626X > min ? 1 : (m626X == min ? 0 : -1));
        int i3 = i2 == 0 ? 4 : 0;
        if (z) {
            i3 |= 1;
        }
        m993C(i, (int) min, 1, i3);
        this.f30032g.mo484o(this.f30028c, min);
        if (i2 > 0) {
            m984L(i, m626X - min);
        }
    }

    /* renamed from: F */
    public final int m990F() {
        return this.f30029d;
    }

    /* renamed from: G */
    public final synchronized void m989G(boolean z, int i, int i2) {
        if (this.f30030e) {
            throw new IOException("closed");
        }
        m993C(0, 8, 6, z ? 1 : 0);
        this.f30032g.writeInt(i);
        this.f30032g.writeInt(i2);
        this.f30032g.flush();
    }

    /* renamed from: H */
    public final synchronized void m988H(int i, int i2, List<C7423c> list) {
        C7261l.m1863e(list, "requestHeaders");
        if (this.f30030e) {
            throw new IOException("closed");
        }
        this.f30031f.m1157g(list);
        long m626X = this.f30028c.m626X();
        int min = (int) Math.min(this.f30029d - 4, m626X);
        int i3 = min + 4;
        long j = min;
        int i4 = (m626X > j ? 1 : (m626X == j ? 0 : -1));
        m993C(i, i3, 5, i4 == 0 ? 4 : 0);
        this.f30032g.writeInt(i2 & SubsamplingScaleImageView.TILE_SIZE_AUTO);
        this.f30032g.mo484o(this.f30028c, j);
        if (i4 > 0) {
            m984L(i, m626X - j);
        }
    }

    /* renamed from: I */
    public final synchronized void m987I(int i, EnumC7421b enumC7421b) {
        C7261l.m1863e(enumC7421b, "errorCode");
        if (this.f30030e) {
            throw new IOException("closed");
        }
        if (!(enumC7421b.getHttpCode() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        m993C(i, 4, 3, 0);
        this.f30032g.writeInt(enumC7421b.getHttpCode());
        this.f30032g.flush();
    }

    /* renamed from: J */
    public final synchronized void m986J(C7466m c7466m) {
        C7261l.m1863e(c7466m, "settings");
        if (this.f30030e) {
            throw new IOException("closed");
        }
        int i = 0;
        m993C(0, c7466m.m961i() * 6, 4, 0);
        while (i < 10) {
            if (c7466m.m964f(i)) {
                this.f30032g.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                this.f30032g.writeInt(c7466m.m969a(i));
            }
            i++;
        }
        this.f30032g.flush();
    }

    /* renamed from: K */
    public final synchronized void m985K(int i, long j) {
        if (this.f30030e) {
            throw new IOException("closed");
        }
        if (!(j != 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        m993C(i, 4, 8, 0);
        this.f30032g.writeInt((int) j);
        this.f30032g.flush();
    }

    /* renamed from: b */
    public final synchronized void m983b(C7466m c7466m) {
        C7261l.m1863e(c7466m, "peerSettings");
        if (this.f30030e) {
            throw new IOException("closed");
        }
        this.f30029d = c7466m.m965e(this.f30029d);
        if (c7466m.m968b() != -1) {
            this.f30031f.m1159e(c7466m.m968b());
        }
        m993C(0, 0, 4, 1);
        this.f30032g.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f30030e = true;
        this.f30032g.close();
    }

    /* renamed from: d */
    public final synchronized void m982d() {
        if (!this.f30030e) {
            if (!this.f30033h) {
                return;
            }
            Logger logger = f30026a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C7340b.m1499q(">> CONNECTION " + C7428e.f29864a.mo495i(), new Object[0]));
            }
            this.f30032g.mo531u(C7428e.f29864a);
            this.f30032g.flush();
            return;
        }
        throw new IOException("closed");
    }

    public final synchronized void flush() {
        if (this.f30030e) {
            throw new IOException("closed");
        }
        this.f30032g.flush();
    }

    /* renamed from: l */
    public final synchronized void m981l(boolean z, int i, C7584f c7584f, int i2) {
        if (this.f30030e) {
            throw new IOException("closed");
        }
        int i3 = 0;
        if (z) {
            i3 = 1;
        }
        m994B(i, i3, c7584f, i2);
    }
}
