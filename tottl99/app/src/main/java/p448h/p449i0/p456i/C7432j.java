package p448h.p449i0.p456i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;
import p448h.p449i0.p456i.C7398d;
import p462i.AbstractC7560g;
import p462i.C7557f;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.i.j */
/* loaded from: classes2.dex */
public final class C7432j implements Closeable {

    /* renamed from: c */
    private final C7557f f27179c;

    /* renamed from: d */
    private int f27180d = 16384;

    /* renamed from: e */
    private boolean f27181e;

    /* renamed from: f */
    private final C7398d.C7400b f27182f;

    /* renamed from: g */
    private final AbstractC7560g f27183g;

    /* renamed from: h */
    private final boolean f27184h;

    /* renamed from: b */
    public static final C7433a f27178b = new C7433a(null);

    /* renamed from: a */
    private static final Logger f27177a = Logger.getLogger(C7401e.class.getName());

    /* renamed from: h.i0.i.j$a */
    /* loaded from: classes2.dex */
    public static final class C7433a {
        private C7433a() {
        }

        public /* synthetic */ C7433a(C7229g c7229g) {
            this();
        }
    }

    public C7432j(AbstractC7560g abstractC7560g, boolean z) {
        C7234l.m30617e(abstractC7560g, "sink");
        this.f27183g = abstractC7560g;
        this.f27184h = z;
        C7557f c7557f = new C7557f();
        this.f27179c = c7557f;
        this.f27182f = new C7398d.C7400b(0, false, c7557f, 3, null);
    }

    /* renamed from: L */
    private final void m31599L(int i, long j) {
        while (j > 0) {
            long min = Math.min(this.f27180d, j);
            j -= min;
            mo25686C(i, (int) min, 9, j == 0 ? 4 : 0);
            this.f27183g.mo25384o(this.f27179c, min);
        }
    }

    /* renamed from: B */
    public final void mo25685B(int i, int i2, C7557f c7557f, int i3) {
        mo25686C(i, i3, 0, i2);
        if (i3 > 0) {
            AbstractC7560g abstractC7560g = this.f27183g;
            C7234l.m30615c(c7557f);
            abstractC7560g.mo25384o(c7557f, i3);
        }
    }

    /* renamed from: C */
    public final void mo25686C(int i, int i2, int i3, int i4) {
        Logger logger = f27177a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C7401e.f27019e.mo25572c(false, i, i2, i3, i4));
        }
        boolean z = true;
        if (!(i2 <= this.f27180d)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f27180d + ": " + i2).toString());
        }
        if ((((int) IjkMediaMeta.AV_CH_WIDE_LEFT) & i) != 0) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException(("reserved bit set: " + i).toString());
        }
        C7313b.m30998V(this.f27183g, i2);
        this.f27183g.writeByte(i3 & 255);
        this.f27183g.writeByte(i4 & 255);
        this.f27183g.writeInt(i & SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    /* renamed from: D */
    public final synchronized void mo25687D(int i, EnumC7394b enumC7394b, byte[] bArr) {
        C7234l.m30617e(enumC7394b, "errorCode");
        C7234l.m30617e(bArr, "debugData");
        if (this.f27181e) {
            throw new IOException("closed");
        }
        boolean z = false;
        if (!(enumC7394b.getHttpCode() != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        mo25686C(0, bArr.length + 8, 7, 0);
        this.f27183g.writeInt(i);
        this.f27183g.writeInt(enumC7394b.getHttpCode());
        if (bArr.length == 0) {
            z = true;
        }
        if (!z) {
            this.f27183g.write(bArr);
        }
        this.f27183g.flush();
    }

    /* renamed from: E */
    public final synchronized void mo25688E(boolean z, int i, List<C7396c> list) {
        C7234l.m30617e(list, "headerBlock");
        if (this.f27181e) {
            throw new IOException("closed");
        }
        this.f27182f.mo25568g(list);
        long mo25987X = this.f27179c.mo25987X();
        long min = Math.min(this.f27180d, mo25987X);
        int i2 = (mo25987X > min ? 1 : (mo25987X == min ? 0 : -1));
        int i3 = i2 == 0 ? 4 : 0;
        if (z) {
            i3 |= 1;
        }
        mo25686C(i, (int) min, 1, i3);
        this.f27183g.mo25384o(this.f27179c, min);
        if (i2 > 0) {
            m31599L(i, mo25987X - min);
        }
    }

    /* renamed from: F */
    public final int mo25689F() {
        return this.f27180d;
    }

    /* renamed from: G */
    public final synchronized void mo25690G(boolean z, int i, int i2) {
        if (this.f27181e) {
            throw new IOException("closed");
        }
        mo25686C(0, 8, 6, z ? 1 : 0);
        this.f27183g.writeInt(i);
        this.f27183g.writeInt(i2);
        this.f27183g.flush();
    }

    /* renamed from: H */
    public final synchronized void mo25691H(int i, int i2, List<C7396c> list) {
        C7234l.m30617e(list, "requestHeaders");
        if (this.f27181e) {
            throw new IOException("closed");
        }
        this.f27182f.mo25568g(list);
        long mo25987X = this.f27179c.mo25987X();
        int min = (int) Math.min(this.f27180d - 4, mo25987X);
        int i3 = min + 4;
        long j = min;
        int i4 = (mo25987X > j ? 1 : (mo25987X == j ? 0 : -1));
        mo25686C(i, i3, 5, i4 == 0 ? 4 : 0);
        this.f27183g.writeInt(i2 & SubsamplingScaleImageView.TILE_SIZE_AUTO);
        this.f27183g.mo25384o(this.f27179c, j);
        if (i4 > 0) {
            m31599L(i, mo25987X - j);
        }
    }

    /* renamed from: I */
    public final synchronized void mo25692I(int i, EnumC7394b enumC7394b) {
        C7234l.m30617e(enumC7394b, "errorCode");
        if (this.f27181e) {
            throw new IOException("closed");
        }
        if (!(enumC7394b.getHttpCode() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        mo25686C(i, 4, 3, 0);
        this.f27183g.writeInt(enumC7394b.getHttpCode());
        this.f27183g.flush();
    }

    /* renamed from: J */
    public final synchronized void mo25693J(C7439m c7439m) {
        C7234l.m30617e(c7439m, "settings");
        if (this.f27181e) {
            throw new IOException("closed");
        }
        int i = 0;
        mo25686C(0, c7439m.mo25718i() * 6, 4, 0);
        while (i < 10) {
            if (c7439m.mo25715f(i)) {
                this.f27183g.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                this.f27183g.writeInt(c7439m.mo25710a(i));
            }
            i++;
        }
        this.f27183g.flush();
    }

    /* renamed from: K */
    public final synchronized void mo25694K(int i, long j) {
        if (this.f27181e) {
            throw new IOException("closed");
        }
        if (!(j != 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        mo25686C(i, 4, 8, 0);
        this.f27183g.writeInt((int) j);
        this.f27183g.flush();
    }

    /* renamed from: b */
    public final synchronized void mo25695b(C7439m c7439m) {
        C7234l.m30617e(c7439m, "peerSettings");
        if (this.f27181e) {
            throw new IOException("closed");
        }
        this.f27180d = c7439m.mo25714e(this.f27180d);
        if (c7439m.mo25711b() != -1) {
            this.f27182f.mo25566e(c7439m.mo25711b());
        }
        mo25686C(0, 0, 4, 1);
        this.f27183g.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f27181e = true;
        this.f27183g.close();
    }

    /* renamed from: d */
    public final synchronized void mo25697d() {
        if (!this.f27181e) {
            if (!this.f27184h) {
                return;
            }
            Logger logger = f27177a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C7313b.m31015q(">> CONNECTION " + C7401e.f27015a.mo26063i(), new Object[0]));
            }
            this.f27183g.mo26030u(C7401e.f27015a);
            this.f27183g.flush();
            return;
        }
        throw new IOException("closed");
    }

    public final synchronized void flush() {
        if (this.f27181e) {
            throw new IOException("closed");
        }
        this.f27183g.flush();
    }

    /* renamed from: l */
    public final synchronized void mo25699l(boolean z, int i, C7557f c7557f, int i2) {
        if (this.f27181e) {
            throw new IOException("closed");
        }
        int i3 = 0;
        if (z) {
            i3 = 1;
        }
        mo25685B(i, i3, c7557f, i2);
    }
}
