package g.k0.k;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import g.k0.k.d;
import h.c;
import h.d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: Http2Writer.java */
/* loaded from: classes.dex */
final class j implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    private static final Logger f12211g = Logger.getLogger(e.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final d f12212a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12213b;

    /* renamed from: e  reason: collision with root package name */
    private boolean f12216e;

    /* renamed from: c  reason: collision with root package name */
    private final c f12214c = new c();

    /* renamed from: f  reason: collision with root package name */
    final d.b f12217f = new d.b(this.f12214c);

    /* renamed from: d  reason: collision with root package name */
    private int f12215d = 16384;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(h.d dVar, boolean z) {
        this.f12212a = dVar;
        this.f12213b = z;
    }

    public int A() {
        return this.f12215d;
    }

    public synchronized void a(m mVar) throws IOException {
        if (!this.f12216e) {
            this.f12215d = mVar.c(this.f12215d);
            if (mVar.b() != -1) {
                this.f12217f.a(mVar.b());
            }
            a(0, 0, (byte) 4, (byte) 1);
            this.f12212a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void b(boolean z, int i2, List<c> list) throws IOException {
        if (!this.f12216e) {
            a(z, i2, list);
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f12216e = true;
        this.f12212a.close();
    }

    public synchronized void flush() throws IOException {
        if (!this.f12216e) {
            this.f12212a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void z() throws IOException {
        if (this.f12216e) {
            throw new IOException("closed");
        } else if (this.f12213b) {
            if (f12211g.isLoggable(Level.FINE)) {
                f12211g.fine(g.k0.c.a(">> CONNECTION %s", e.f12098a.d()));
            }
            this.f12212a.write(e.f12098a.m());
            this.f12212a.flush();
        }
    }

    public synchronized void b(m mVar) throws IOException {
        if (!this.f12216e) {
            int i2 = 0;
            a(0, mVar.d() * 6, (byte) 4, (byte) 0);
            while (i2 < 10) {
                if (mVar.e(i2)) {
                    this.f12212a.writeShort(i2 == 4 ? 3 : i2 == 7 ? 4 : i2);
                    this.f12212a.writeInt(mVar.a(i2));
                }
                i2++;
            }
            this.f12212a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i2, int i3, List<c> list) throws IOException {
        if (!this.f12216e) {
            this.f12217f.a(list);
            long A = this.f12214c.A();
            int min = (int) Math.min(this.f12215d - 4, A);
            long j2 = min;
            a(i2, min + 4, (byte) 5, A == j2 ? (byte) 4 : (byte) 0);
            this.f12212a.writeInt(i3 & Integer.MAX_VALUE);
            this.f12212a.b(this.f12214c, j2);
            if (A > j2) {
                b(i2, A - j2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void b(int i2, long j2) throws IOException {
        while (j2 > 0) {
            int min = (int) Math.min(this.f12215d, j2);
            long j3 = min;
            j2 -= j3;
            a(i2, min, (byte) 9, j2 == 0 ? (byte) 4 : (byte) 0);
            this.f12212a.b(this.f12214c, j3);
        }
    }

    public synchronized void a(boolean z, int i2, int i3, List<c> list) throws IOException {
        if (!this.f12216e) {
            a(z, i2, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i2, List<c> list) throws IOException {
        if (!this.f12216e) {
            a(false, i2, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i2, b bVar) throws IOException {
        if (this.f12216e) {
            throw new IOException("closed");
        } else if (bVar.f12069a != -1) {
            a(i2, 4, (byte) 3, (byte) 0);
            this.f12212a.writeInt(bVar.f12069a);
            this.f12212a.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void a(boolean z, int i2, c cVar, int i3) throws IOException {
        if (!this.f12216e) {
            byte b2 = 0;
            if (z) {
                b2 = (byte) 1;
            }
            a(i2, b2, cVar, i3);
        } else {
            throw new IOException("closed");
        }
    }

    void a(int i2, byte b2, c cVar, int i3) throws IOException {
        a(i2, i3, (byte) 0, b2);
        if (i3 > 0) {
            this.f12212a.b(cVar, i3);
        }
    }

    public synchronized void a(boolean z, int i2, int i3) throws IOException {
        if (!this.f12216e) {
            a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f12212a.writeInt(i2);
            this.f12212a.writeInt(i3);
            this.f12212a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i2, b bVar, byte[] bArr) throws IOException {
        if (this.f12216e) {
            throw new IOException("closed");
        } else if (bVar.f12069a != -1) {
            a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f12212a.writeInt(i2);
            this.f12212a.writeInt(bVar.f12069a);
            if (bArr.length > 0) {
                this.f12212a.write(bArr);
            }
            this.f12212a.flush();
        } else {
            throw e.a("errorCode.httpCode == -1", new Object[0]);
        }
    }

    public synchronized void a(int i2, long j2) throws IOException {
        if (this.f12216e) {
            throw new IOException("closed");
        } else if (j2 == 0 || j2 > 2147483647L) {
            throw e.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j2));
        } else {
            a(i2, 4, (byte) 8, (byte) 0);
            this.f12212a.writeInt((int) j2);
            this.f12212a.flush();
        }
    }

    public void a(int i2, int i3, byte b2, byte b3) throws IOException {
        if (f12211g.isLoggable(Level.FINE)) {
            f12211g.fine(e.a(false, i2, i3, b2, b3));
        }
        int i4 = this.f12215d;
        if (i3 > i4) {
            throw e.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i4), Integer.valueOf(i3));
        } else if ((Integer.MIN_VALUE & i2) == 0) {
            a(this.f12212a, i3);
            this.f12212a.writeByte(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            this.f12212a.writeByte(b3 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            this.f12212a.writeInt(i2 & Integer.MAX_VALUE);
        } else {
            throw e.a("reserved bit set: %s", Integer.valueOf(i2));
        }
    }

    private static void a(h.d dVar, int i2) throws IOException {
        dVar.writeByte((i2 >>> 16) & ISdkLite.REGION_UNSET);
        dVar.writeByte((i2 >>> 8) & ISdkLite.REGION_UNSET);
        dVar.writeByte(i2 & ISdkLite.REGION_UNSET);
    }

    void a(boolean z, int i2, List<c> list) throws IOException {
        if (!this.f12216e) {
            this.f12217f.a(list);
            long A = this.f12214c.A();
            int min = (int) Math.min(this.f12215d, A);
            long j2 = min;
            byte b2 = A == j2 ? (byte) 4 : (byte) 0;
            if (z) {
                b2 = (byte) (b2 | 1);
            }
            a(i2, min, (byte) 1, b2);
            this.f12212a.b(this.f12214c, j2);
            if (A > j2) {
                b(i2, A - j2);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
