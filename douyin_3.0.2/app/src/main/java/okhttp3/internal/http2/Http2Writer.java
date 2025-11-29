package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.C6448c;
import okhttp3.internal.http2.Hpack;
import okio.BufferedSink;
import okio.C6525c;

/* renamed from: okhttp3.internal.http2.h */
/* loaded from: classes2.dex */
final class Http2Writer implements Closeable {

    /* renamed from: b */
    private static final Logger f33598b = Logger.getLogger(Http2.class.getName());

    /* renamed from: c */
    private final BufferedSink f33600c;

    /* renamed from: d */
    private final boolean f33601d;

    /* renamed from: g */
    private boolean f33604g;

    /* renamed from: e */
    private final C6525c f33602e = new C6525c();

    /* renamed from: a */
    final Hpack.C6471b f33599a = new Hpack.C6471b(this.f33602e);

    /* renamed from: f */
    private int f33603f = 16384;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Http2Writer(BufferedSink dVar, boolean z) {
        this.f33600c = dVar;
        this.f33601d = z;
    }

    /* renamed from: a */
    public synchronized void m1279a() throws IOException {
        if (this.f33604g) {
            throw new IOException("closed");
        } else if (this.f33601d) {
            if (f33598b.isLoggable(Level.FINE)) {
                f33598b.fine(C6448c.m1630a(">> CONNECTION %s", Http2.f33455a.hex()));
            }
            this.f33600c.mo684d(Http2.f33455a.toByteArray());
            this.f33600c.flush();
        }
    }

    /* renamed from: a */
    public synchronized void m1271a(Settings kVar) throws IOException {
        if (!this.f33604g) {
            this.f33603f = kVar.m1240d(this.f33603f);
            if (kVar.m1243c() != -1) {
                this.f33599a.m1401a(kVar.m1243c());
            }
            m1277a(0, 0, (byte) 4, (byte) 1);
            this.f33600c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m1276a(int i, int i2, List<Header> list) throws IOException {
        if (!this.f33604g) {
            this.f33599a.m1399a(list);
            long b = this.f33602e.m777b();
            int min = (int) Math.min(this.f33603f - 4, b);
            long j = min;
            int i3 = (b > j ? 1 : (b == j ? 0 : -1));
            m1277a(i, min + 4, (byte) 5, i3 == 0 ? (byte) 4 : (byte) 0);
            this.f33600c.mo680j(i2 & Integer.MAX_VALUE);
            this.f33600c.mo615a_(this.f33602e, j);
            if (i3 > 0) {
                m1264b(i, b - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: b */
    public synchronized void m1265b() throws IOException {
        if (!this.f33604g) {
            this.f33600c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m1268a(boolean z, int i, int i2, List<Header> list) throws IOException {
        if (!this.f33604g) {
            m1262b(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m1267a(boolean z, int i, List<Header> list) throws IOException {
        if (!this.f33604g) {
            m1262b(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m1274a(int i, List<Header> list) throws IOException {
        if (!this.f33604g) {
            m1262b(false, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m1273a(int i, ErrorCode errorCode) throws IOException {
        if (this.f33604g) {
            throw new IOException("closed");
        } else if (errorCode.httpCode != -1) {
            m1277a(i, 4, (byte) 3, (byte) 0);
            this.f33600c.mo680j(errorCode.httpCode);
            this.f33600c.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public int m1261c() {
        return this.f33603f;
    }

    /* renamed from: a */
    public synchronized void m1266a(boolean z, int i, C6525c cVar, int i2) throws IOException {
        if (!this.f33604g) {
            byte b = 0;
            if (z) {
                b = (byte) 1;
            }
            m1278a(i, b, cVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    void m1278a(int i, byte b, C6525c cVar, int i2) throws IOException {
        m1277a(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.f33600c.mo615a_(cVar, i2);
        }
    }

    /* renamed from: b */
    public synchronized void m1263b(Settings kVar) throws IOException {
        if (!this.f33604g) {
            int i = 0;
            m1277a(0, kVar.m1245b() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (kVar.m1249a(i)) {
                    this.f33600c.mo678l(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f33600c.mo680j(kVar.m1244b(i));
                }
                i++;
            }
            this.f33600c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m1269a(boolean z, int i, int i2) throws IOException {
        if (!this.f33604g) {
            m1277a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f33600c.mo680j(i);
            this.f33600c.mo680j(i2);
            this.f33600c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m1272a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        if (this.f33604g) {
            throw new IOException("closed");
        } else if (errorCode.httpCode != -1) {
            m1277a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f33600c.mo680j(i);
            this.f33600c.mo680j(errorCode.httpCode);
            if (bArr.length > 0) {
                this.f33600c.mo684d(bArr);
            }
            this.f33600c.flush();
        } else {
            throw Http2.m1393a("errorCode.httpCode == -1", new Object[0]);
        }
    }

    /* renamed from: a */
    public synchronized void m1275a(int i, long j) throws IOException {
        if (this.f33604g) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            throw Http2.m1393a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        } else {
            m1277a(i, 4, (byte) 8, (byte) 0);
            this.f33600c.mo680j((int) j);
            this.f33600c.flush();
        }
    }

    /* renamed from: a */
    public void m1277a(int i, int i2, byte b, byte b2) throws IOException {
        if (f33598b.isLoggable(Level.FINE)) {
            f33598b.fine(Http2.m1392a(false, i, i2, b, b2));
        }
        int i3 = this.f33603f;
        if (i2 > i3) {
            throw Http2.m1393a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        } else if ((Integer.MIN_VALUE & i) == 0) {
            m1270a(this.f33600c, i2);
            this.f33600c.mo677m(b & 255);
            this.f33600c.mo677m(b2 & 255);
            this.f33600c.mo680j(i & Integer.MAX_VALUE);
        } else {
            throw Http2.m1393a("reserved bit set: %s", Integer.valueOf(i));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f33604g = true;
        this.f33600c.close();
    }

    /* renamed from: a */
    private static void m1270a(BufferedSink dVar, int i) throws IOException {
        dVar.mo677m((i >>> 16) & 255);
        dVar.mo677m((i >>> 8) & 255);
        dVar.mo677m(i & 255);
    }

    /* renamed from: b */
    private void m1264b(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min(this.f33603f, j);
            long j2 = min;
            j -= j2;
            m1277a(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f33600c.mo615a_(this.f33602e, j2);
        }
    }

    /* renamed from: b */
    void m1262b(boolean z, int i, List<Header> list) throws IOException {
        if (!this.f33604g) {
            this.f33599a.m1399a(list);
            long b = this.f33602e.m777b();
            int min = (int) Math.min(this.f33603f, b);
            long j = min;
            int i2 = (b > j ? 1 : (b == j ? 0 : -1));
            byte b2 = i2 == 0 ? (byte) 4 : (byte) 0;
            if (z) {
                b2 = (byte) (b2 | 1);
            }
            m1277a(i, min, (byte) 1, b2);
            this.f33600c.mo615a_(this.f33602e, j);
            if (i2 > 0) {
                m1264b(i, b - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
