package p451h.p452k0.p459i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;
import p451h.p452k0.p459i.C7773d;
import p466i.AbstractC7953g;
import p466i.C7949f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.k0.i.j */
/* loaded from: classes2.dex */
public final class C7807j implements Closeable {

    /* renamed from: c */
    private final C7949f f30791c;

    /* renamed from: d */
    private int f30792d = 16384;

    /* renamed from: e */
    private boolean f30793e;

    /* renamed from: f */
    private final C7773d.C7775b f30794f;

    /* renamed from: g */
    private final AbstractC7953g f30795g;

    /* renamed from: h */
    private final boolean f30796h;

    /* renamed from: b */
    public static final C7808a f30790b = new C7808a(null);

    /* renamed from: a */
    private static final Logger f30789a = Logger.getLogger(C7776e.class.getName());

    /* renamed from: h.k0.i.j$a */
    /* loaded from: classes2.dex */
    public static final class C7808a {
        private C7808a() {
        }

        public /* synthetic */ C7808a(C7598g c7598g) {
            this();
        }
    }

    public C7807j(AbstractC7953g abstractC7953g, boolean z) {
        C7603l.m1980e(abstractC7953g, "sink");
        this.f30795g = abstractC7953g;
        this.f30796h = z;
        C7949f c7949f = new C7949f();
        this.f30791c = c7949f;
        this.f30794f = new C7773d.C7775b(0, false, c7949f, 3, null);
    }

    /* renamed from: N */
    private final void m1084N(int i, long j) {
        while (j > 0) {
            long min = Math.min(this.f30792d, j);
            j -= min;
            m1093E(i, (int) min, 9, j == 0 ? 4 : 0);
            this.f30795g.mo566q(this.f30791c, min);
        }
    }

    /* renamed from: D */
    public final void m1094D(int i, int i2, C7949f c7949f, int i3) {
        m1093E(i, i3, 0, i2);
        if (i3 > 0) {
            AbstractC7953g abstractC7953g = this.f30795g;
            C7603l.m1982c(c7949f);
            abstractC7953g.mo566q(c7949f, i3);
        }
    }

    /* renamed from: E */
    public final void m1093E(int i, int i2, int i3, int i4) {
        Logger logger = f30789a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C7776e.f30631e.m1252c(false, i, i2, i3, i4));
        }
        boolean z = true;
        if (!(i2 <= this.f30792d)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f30792d + ": " + i2).toString());
        }
        if ((((int) IjkMediaMeta.AV_CH_WIDE_LEFT) & i) != 0) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException(("reserved bit set: " + i).toString());
        }
        C7687b.m1618X(this.f30795g, i2);
        this.f30795g.writeByte(i3 & 255);
        this.f30795g.writeByte(i4 & 255);
        this.f30795g.writeInt(i & SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: F */
    public final synchronized void m1092F(int i, EnumC7769b enumC7769b, byte[] bArr) {
        C7603l.m1980e(enumC7769b, "errorCode");
        C7603l.m1980e(bArr, "debugData");
        if (this.f30793e) {
            throw new IOException("closed");
        }
        boolean z = false;
        if (!(enumC7769b.getHttpCode() != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        m1093E(0, bArr.length + 8, 7, 0);
        this.f30795g.writeInt(i);
        this.f30795g.writeInt(enumC7769b.getHttpCode());
        if (bArr.length == 0) {
            z = true;
        }
        if (!z) {
            this.f30795g.write(bArr);
        }
        this.f30795g.flush();
    }

    /* renamed from: G */
    public final synchronized void m1091G(boolean z, int i, List<C7771c> list) {
        C7603l.m1980e(list, "headerBlock");
        if (this.f30793e) {
            throw new IOException("closed");
        }
        this.f30794f.m1256g(list);
        long m666d0 = this.f30791c.m666d0();
        long min = Math.min(this.f30792d, m666d0);
        int i2 = (m666d0 > min ? 1 : (m666d0 == min ? 0 : -1));
        int i3 = i2 == 0 ? 4 : 0;
        if (z) {
            i3 |= 1;
        }
        m1093E(i, (int) min, 1, i3);
        this.f30795g.mo566q(this.f30791c, min);
        if (i2 > 0) {
            m1084N(i, m666d0 - min);
        }
    }

    /* renamed from: H */
    public final int m1090H() {
        return this.f30792d;
    }

    /* renamed from: I */
    public final synchronized void m1089I(boolean z, int i, int i2) {
        if (this.f30793e) {
            throw new IOException("closed");
        }
        m1093E(0, 8, 6, z ? 1 : 0);
        this.f30795g.writeInt(i);
        this.f30795g.writeInt(i2);
        this.f30795g.flush();
    }

    /* renamed from: J */
    public final synchronized void m1088J(int i, int i2, List<C7771c> list) {
        C7603l.m1980e(list, "requestHeaders");
        if (this.f30793e) {
            throw new IOException("closed");
        }
        this.f30794f.m1256g(list);
        long m666d0 = this.f30791c.m666d0();
        int min = (int) Math.min(this.f30792d - 4, m666d0);
        int i3 = min + 4;
        long j = min;
        int i4 = (m666d0 > j ? 1 : (m666d0 == j ? 0 : -1));
        m1093E(i, i3, 5, i4 == 0 ? 4 : 0);
        this.f30795g.writeInt(i2 & SubsamplingScaleImageView.TILE_SIZE_AUTO);
        this.f30795g.mo566q(this.f30791c, j);
        if (i4 > 0) {
            m1084N(i, m666d0 - j);
        }
    }

    /* renamed from: K */
    public final synchronized void m1087K(int i, EnumC7769b enumC7769b) {
        C7603l.m1980e(enumC7769b, "errorCode");
        if (this.f30793e) {
            throw new IOException("closed");
        }
        if (!(enumC7769b.getHttpCode() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        m1093E(i, 4, 3, 0);
        this.f30795g.writeInt(enumC7769b.getHttpCode());
        this.f30795g.flush();
    }

    /* renamed from: L */
    public final synchronized void m1086L(C7814m c7814m) {
        C7603l.m1980e(c7814m, "settings");
        if (this.f30793e) {
            throw new IOException("closed");
        }
        int i = 0;
        m1093E(0, c7814m.m1061i() * 6, 4, 0);
        while (i < 10) {
            if (c7814m.m1064f(i)) {
                this.f30795g.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                this.f30795g.writeInt(c7814m.m1069a(i));
            }
            i++;
        }
        this.f30795g.flush();
    }

    /* renamed from: M */
    public final synchronized void m1085M(int i, long j) {
        if (this.f30793e) {
            throw new IOException("closed");
        }
        if (!(j != 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        m1093E(i, 4, 8, 0);
        this.f30795g.writeInt((int) j);
        this.f30795g.flush();
    }

    /* renamed from: b */
    public final synchronized void m1083b(C7814m c7814m) {
        C7603l.m1980e(c7814m, "peerSettings");
        if (this.f30793e) {
            throw new IOException("closed");
        }
        this.f30792d = c7814m.m1065e(this.f30792d);
        if (c7814m.m1068b() != -1) {
            this.f30794f.m1258e(c7814m.m1068b());
        }
        m1093E(0, 0, 4, 1);
        this.f30795g.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f30793e = true;
        this.f30795g.close();
    }

    /* renamed from: d */
    public final synchronized void m1082d() {
        if (!this.f30793e) {
            if (!this.f30796h) {
                return;
            }
            Logger logger = f30789a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C7687b.m1601q(">> CONNECTION " + C7776e.f30627a.mo525i(), new Object[0]));
            }
            this.f30795g.mo563w(C7776e.f30627a);
            this.f30795g.flush();
            return;
        }
        throw new IOException("closed");
    }

    public final synchronized void flush() {
        if (this.f30793e) {
            throw new IOException("closed");
        }
        this.f30795g.flush();
    }

    /* renamed from: n */
    public final synchronized void m1081n(boolean z, int i, C7949f c7949f, int i2) {
        if (this.f30793e) {
            throw new IOException("closed");
        }
        int i3 = 0;
        if (z) {
            i3 = 1;
        }
        m1094D(i, i3, c7949f, i2);
    }
}
