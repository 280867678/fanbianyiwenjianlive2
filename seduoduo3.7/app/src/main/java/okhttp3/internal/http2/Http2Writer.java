package okhttp3.internal.http2;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSink;

/* loaded from: classes3.dex */
public final class Http2Writer implements Closeable {

    /* renamed from: a */
    public static final Logger f42046a = Logger.getLogger(Http2.class.getName());

    /* renamed from: b */
    public final BufferedSink f42047b;

    /* renamed from: c */
    public final boolean f42048c;

    /* renamed from: f */
    public boolean f42051f;

    /* renamed from: d */
    public final Buffer f42049d = new Buffer();

    /* renamed from: g */
    public final Hpack.Writer f42052g = new Hpack.Writer(this.f42049d);

    /* renamed from: e */
    public int f42050e = SKWinNTUtils.MEM_DECOMMIT;

    public Http2Writer(BufferedSink bufferedSink, boolean z) {
        this.f42047b = bufferedSink;
        this.f42048c = z;
    }

    /* renamed from: a */
    public synchronized void m2689a() throws IOException {
        if (this.f42051f) {
            throw new IOException("closed");
        } else if (this.f42048c) {
            if (f42046a.isLoggable(Level.FINE)) {
                f42046a.fine(Util.m3060a(">> CONNECTION %s", Http2.f41944a.mo2439d()));
            }
            this.f42047b.write(Http2.f41944a.mo2433j());
            this.f42047b.flush();
        }
    }

    /* renamed from: b */
    public int m2678b() {
        return this.f42050e;
    }

    /* renamed from: c */
    public final void m2675c(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min(this.f42050e, j);
            long j2 = min;
            j -= j2;
            m2687a(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f42047b.mo2430b(this.f42049d, j2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f42051f = true;
        this.f42047b.close();
    }

    public synchronized void flush() throws IOException {
        if (!this.f42051f) {
            this.f42047b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: b */
    public synchronized void m2676b(Settings settings) throws IOException {
        if (!this.f42051f) {
            int i = 0;
            m2687a(0, settings.m2656d() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (settings.m2655d(i)) {
                    this.f42047b.writeShort(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f42047b.writeInt(settings.m2663a(i));
                }
                i++;
            }
            this.f42047b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m2683a(Settings settings) throws IOException {
        if (!this.f42051f) {
            this.f42050e = settings.m2657c(this.f42050e);
            if (settings.m2660b() != -1) {
                this.f42052g.m2797b(settings.m2660b());
            }
            m2687a(0, 0, (byte) 4, (byte) 1);
            this.f42047b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: b */
    public synchronized void m2677b(int i, long j) throws IOException {
        if (this.f42051f) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            Http2.m2795a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            throw null;
        } else {
            m2687a(i, 4, (byte) 8, (byte) 0);
            this.f42047b.writeInt((int) j);
            this.f42047b.flush();
        }
    }

    /* renamed from: a */
    public synchronized void m2686a(int i, int i2, List<Header> list) throws IOException {
        if (!this.f42051f) {
            this.f42052g.m2801a(list);
            long size = this.f42049d.size();
            int min = (int) Math.min(this.f42050e - 4, size);
            long j = min;
            int i3 = (size > j ? 1 : (size == j ? 0 : -1));
            m2687a(i, min + 4, (byte) 5, i3 == 0 ? (byte) 4 : (byte) 0);
            this.f42047b.writeInt(i2 & Integer.MAX_VALUE);
            this.f42047b.mo2430b(this.f42049d, j);
            if (i3 > 0) {
                m2675c(i, size - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m2685a(int i, ErrorCode errorCode) throws IOException {
        if (this.f42051f) {
            throw new IOException("closed");
        } else if (errorCode.f41914m != -1) {
            m2687a(i, 4, (byte) 3, (byte) 0);
            this.f42047b.writeInt(errorCode.f41914m);
            this.f42047b.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public synchronized void m2679a(boolean z, int i, Buffer buffer, int i2) throws IOException {
        if (!this.f42051f) {
            byte b = 0;
            if (z) {
                b = (byte) 1;
            }
            m2688a(i, b, buffer, i2);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public void m2688a(int i, byte b, Buffer buffer, int i2) throws IOException {
        m2687a(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.f42047b.mo2430b(buffer, i2);
        }
    }

    /* renamed from: a */
    public synchronized void m2681a(boolean z, int i, int i2) throws IOException {
        if (!this.f42051f) {
            m2687a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f42047b.writeInt(i);
            this.f42047b.writeInt(i2);
            this.f42047b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m2684a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        if (this.f42051f) {
            throw new IOException("closed");
        } else if (errorCode.f41914m != -1) {
            m2687a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f42047b.writeInt(i);
            this.f42047b.writeInt(errorCode.f41914m);
            if (bArr.length > 0) {
                this.f42047b.write(bArr);
            }
            this.f42047b.flush();
        } else {
            Http2.m2795a("errorCode.httpCode == -1", new Object[0]);
            throw null;
        }
    }

    /* renamed from: a */
    public void m2687a(int i, int i2, byte b, byte b2) throws IOException {
        if (f42046a.isLoggable(Level.FINE)) {
            f42046a.fine(Http2.m2794a(false, i, i2, b, b2));
        }
        int i3 = this.f42050e;
        if (i2 > i3) {
            Http2.m2795a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        } else if ((Integer.MIN_VALUE & i) == 0) {
            m2682a(this.f42047b, i2);
            this.f42047b.writeByte(b & 255);
            this.f42047b.writeByte(b2 & 255);
            this.f42047b.writeInt(i & Integer.MAX_VALUE);
        } else {
            Http2.m2795a("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
    }

    /* renamed from: a */
    public static void m2682a(BufferedSink bufferedSink, int i) throws IOException {
        bufferedSink.writeByte((i >>> 16) & 255);
        bufferedSink.writeByte((i >>> 8) & 255);
        bufferedSink.writeByte(i & 255);
    }

    /* renamed from: a */
    public synchronized void m2680a(boolean z, int i, List<Header> list) throws IOException {
        if (!this.f42051f) {
            this.f42052g.m2801a(list);
            long size = this.f42049d.size();
            int min = (int) Math.min(this.f42050e, size);
            long j = min;
            int i2 = (size > j ? 1 : (size == j ? 0 : -1));
            byte b = i2 == 0 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            m2687a(i, min, (byte) 1, b);
            this.f42047b.mo2430b(this.f42049d, j);
            if (i2 > 0) {
                m2675c(i, size - j);
            }
        } else {
            throw new IOException("closed");
        }
    }
}
