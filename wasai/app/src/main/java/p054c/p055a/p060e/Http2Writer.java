package p054c.p055a.p060e;

import com.tencent.imsdk.TIMImageElem;
import com.zhihu.matisse.filter.Filter;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import p054c.p055a.Util;
import p054c.p055a.p060e.Hpack;
import p462d.Buffer;
import p462d.BufferedSink;

/* renamed from: c.a.e.j */
/* loaded from: classes.dex */
final class Http2Writer implements Closeable {

    /* renamed from: b */
    private static final Logger f4737b = Logger.getLogger(Http2.class.getName());

    /* renamed from: c */
    private final BufferedSink f4739c;

    /* renamed from: d */
    private final boolean f4740d;

    /* renamed from: g */
    private boolean f4743g;

    /* renamed from: e */
    private final Buffer f4741e = new Buffer();

    /* renamed from: a */
    final Hpack.C0843b f4738a = new Hpack.C0843b(this.f4741e);

    /* renamed from: f */
    private int f4742f = 16384;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Http2Writer(BufferedSink dVar, boolean z) {
        this.f4739c = dVar;
        this.f4740d = z;
    }

    /* renamed from: a */
    public synchronized void m21291a() throws IOException {
        if (this.f4743g) {
            throw new IOException("closed");
        } else if (this.f4740d) {
            if (f4737b.isLoggable(Level.FINE)) {
                f4737b.fine(Util.m21471a(">> CONNECTION %s", Http2.f4618a.mo189e()));
            }
            this.f4739c.mo242c(Http2.f4618a.mo186h());
            this.f4739c.flush();
        }
    }

    /* renamed from: a */
    public synchronized void m21284a(Settings nVar) throws IOException {
        if (!this.f4743g) {
            this.f4742f = nVar.m21252d(this.f4742f);
            if (nVar.m21255c() != -1) {
                this.f4738a.m21391a(nVar.m21255c());
            }
            m21289a(0, 0, (byte) 4, (byte) 1);
            this.f4739c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m21288a(int i, int i2, List<Header> list) throws IOException {
        if (!this.f4743g) {
            this.f4738a.m21387a(list);
            long a = this.f4741e.m312a();
            int min = (int) Math.min(this.f4742f - 4, a);
            long j = min;
            int i3 = (a > j ? 1 : (a == j ? 0 : -1));
            m21289a(i, min + 4, (byte) 5, i3 == 0 ? (byte) 4 : (byte) 0);
            this.f4739c.mo239i(i2 & Filter.MAX);
            this.f4739c.write(this.f4741e, j);
            if (i3 > 0) {
                m21277b(i, a - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: b */
    public synchronized void m21278b() throws IOException {
        if (!this.f4743g) {
            this.f4739c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m21281a(boolean z, int i, int i2, List<Header> list) throws IOException {
        if (!this.f4743g) {
            m21279a(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m21286a(int i, ErrorCode bVar) throws IOException {
        if (this.f4743g) {
            throw new IOException("closed");
        } else if (bVar.f4588g != -1) {
            m21289a(i, 4, (byte) 3, (byte) 0);
            this.f4739c.mo239i(bVar.f4588g);
            this.f4739c.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public int m21275c() {
        return this.f4742f;
    }

    /* renamed from: a */
    public synchronized void m21280a(boolean z, int i, Buffer cVar, int i2) throws IOException {
        if (!this.f4743g) {
            byte b = 0;
            if (z) {
                b = (byte) 1;
            }
            m21290a(i, b, cVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    void m21290a(int i, byte b, Buffer cVar, int i2) throws IOException {
        m21289a(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.f4739c.write(cVar, i2);
        }
    }

    /* renamed from: b */
    public synchronized void m21276b(Settings nVar) throws IOException {
        if (!this.f4743g) {
            int i = 0;
            m21289a(0, nVar.m21257b() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (nVar.m21260a(i)) {
                    this.f4739c.mo238j(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f4739c.mo239i(nVar.m21256b(i));
                }
                i++;
            }
            this.f4739c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m21282a(boolean z, int i, int i2) throws IOException {
        if (!this.f4743g) {
            m21289a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f4739c.mo239i(i);
            this.f4739c.mo239i(i2);
            this.f4739c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m21285a(int i, ErrorCode bVar, byte[] bArr) throws IOException {
        if (this.f4743g) {
            throw new IOException("closed");
        } else if (bVar.f4588g != -1) {
            m21289a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f4739c.mo239i(i);
            this.f4739c.mo239i(bVar.f4588g);
            if (bArr.length > 0) {
                this.f4739c.mo242c(bArr);
            }
            this.f4739c.flush();
        } else {
            throw Http2.m21383a("errorCode.httpCode == -1", new Object[0]);
        }
    }

    /* renamed from: a */
    public synchronized void m21287a(int i, long j) throws IOException {
        if (this.f4743g) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            throw Http2.m21383a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        } else {
            m21289a(i, 4, (byte) 8, (byte) 0);
            this.f4739c.mo239i((int) j);
            this.f4739c.flush();
        }
    }

    /* renamed from: a */
    public void m21289a(int i, int i2, byte b, byte b2) throws IOException {
        if (f4737b.isLoggable(Level.FINE)) {
            f4737b.fine(Http2.m21382a(false, i, i2, b, b2));
        }
        int i3 = this.f4742f;
        if (i2 > i3) {
            throw Http2.m21383a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        } else if ((Integer.MIN_VALUE & i) == 0) {
            m21283a(this.f4739c, i2);
            this.f4739c.mo237k(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            this.f4739c.mo237k(b2 & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            this.f4739c.mo239i(i & Filter.MAX);
        } else {
            throw Http2.m21383a("reserved bit set: %s", Integer.valueOf(i));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f4743g = true;
        this.f4739c.close();
    }

    /* renamed from: a */
    private static void m21283a(BufferedSink dVar, int i) throws IOException {
        dVar.mo237k((i >>> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        dVar.mo237k((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        dVar.mo237k(i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: b */
    private void m21277b(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min(this.f4742f, j);
            long j2 = min;
            j -= j2;
            m21289a(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f4739c.write(this.f4741e, j2);
        }
    }

    /* renamed from: a */
    void m21279a(boolean z, int i, List<Header> list) throws IOException {
        if (!this.f4743g) {
            this.f4738a.m21387a(list);
            long a = this.f4741e.m312a();
            int min = (int) Math.min(this.f4742f, a);
            long j = min;
            int i2 = (a > j ? 1 : (a == j ? 0 : -1));
            byte b = i2 == 0 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            m21289a(i, min, (byte) 1, b);
            this.f4739c.write(this.f4741e, j);
            if (i2 > 0) {
                m21277b(i, a - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
