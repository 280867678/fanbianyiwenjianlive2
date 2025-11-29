package tencent.p518pt;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import tencent.p518pt.Hpack;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.C5969f;

/* renamed from: tencent.pt.r */
/* loaded from: classes.dex */
public final class Http2Writer implements Closeable {

    /* renamed from: g */
    public static final Logger f17515g = Logger.getLogger(Http2.class.getName());

    /* renamed from: a */
    public final BufferedSink f17516a;

    /* renamed from: b */
    public final boolean f17517b;

    /* renamed from: c */
    public final C5969f f17518c;

    /* renamed from: d */
    public int f17519d = 16384;

    /* renamed from: e */
    public boolean f17520e;

    /* renamed from: f */
    public final Hpack.C4397b f17521f;

    public Http2Writer(BufferedSink gVar, boolean z) {
        this.f17516a = gVar;
        this.f17517b = z;
        C5969f fVar = new C5969f();
        this.f17518c = fVar;
        this.f17521f = new Hpack.C4397b(fVar);
    }

    /* renamed from: Q */
    public synchronized void m4824Q(int i, ErrorCode bVar, byte[] bArr) {
        if (this.f17520e) {
            throw new IOException("closed");
        } else if (bVar.httpCode != -1) {
            m4816s(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f17516a.writeInt(i);
            this.f17516a.writeInt(bVar.httpCode);
            if (bArr.length > 0) {
                this.f17516a.write(bArr);
            }
            this.f17516a.flush();
        } else {
            Http2.m4871b("errorCode.httpCode == -1", new Object[0]);
            throw null;
        }
    }

    /* renamed from: S */
    public synchronized void m4823S(boolean z, int i, List<C4395c> list) {
        if (!this.f17520e) {
            this.f17521f.m4874e(list);
            long j = this.f17518c.f22791b;
            int min = (int) Math.min(this.f17519d, j);
            long j2 = min;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            byte b = i2 == 0 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            m4816s(i, min, (byte) 1, b);
            this.f17516a.mo2042i(this.f17518c, j2);
            if (i2 > 0) {
                m4818d0(i, j - j2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: T */
    public synchronized void m4822T(boolean z, int i, int i2) {
        if (!this.f17520e) {
            m4816s(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f17516a.writeInt(i);
            this.f17516a.writeInt(i2);
            this.f17516a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: W */
    public synchronized void m4821W(int i, ErrorCode bVar) {
        if (this.f17520e) {
            throw new IOException("closed");
        } else if (bVar.httpCode != -1) {
            m4816s(i, 4, (byte) 3, (byte) 0);
            this.f17516a.writeInt(bVar.httpCode);
            this.f17516a.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a0 */
    public synchronized void m4820a0(int i, long j) {
        if (this.f17520e) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            Http2.m4871b("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            throw null;
        } else {
            m4816s(i, 4, (byte) 8, (byte) 0);
            this.f17516a.writeInt((int) j);
            this.f17516a.flush();
        }
    }

    /* renamed from: b */
    public synchronized void m4819b(Settings uVar) {
        if (!this.f17520e) {
            int i = this.f17519d;
            int i2 = uVar.f17530a;
            if ((i2 & 32) != 0) {
                i = uVar.f17531b[5];
            }
            this.f17519d = i;
            int i3 = i2 & 2;
            int i4 = -1;
            if ((i3 != 0 ? uVar.f17531b[1] : -1) != -1) {
                Hpack.C4397b bVar = this.f17521f;
                if (i3 != 0) {
                    i4 = uVar.f17531b[1];
                }
                Objects.requireNonNull(bVar);
                int min = Math.min(i4, 16384);
                int i5 = bVar.f17413d;
                if (i5 != min) {
                    if (min < i5) {
                        bVar.f17411b = Math.min(bVar.f17411b, min);
                    }
                    bVar.f17412c = true;
                    bVar.f17413d = min;
                    int i6 = bVar.f17417h;
                    if (min < i6) {
                        if (min == 0) {
                            bVar.m4878a();
                        } else {
                            bVar.m4877b(i6 - min);
                        }
                    }
                }
            }
            m4816s(0, 0, (byte) 4, (byte) 1);
            this.f17516a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f17520e = true;
        this.f17516a.close();
    }

    /* renamed from: d0 */
    public final void m4818d0(int i, long j) {
        while (j > 0) {
            int min = (int) Math.min(this.f17519d, j);
            long j2 = min;
            j -= j2;
            m4816s(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f17516a.mo2042i(this.f17518c, j2);
        }
    }

    public synchronized void flush() {
        if (!this.f17520e) {
            this.f17516a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: q */
    public synchronized void m4817q(boolean z, int i, C5969f fVar, int i2) {
        if (!this.f17520e) {
            m4816s(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
            if (i2 > 0) {
                this.f17516a.mo2042i(fVar, i2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: s */
    public void m4816s(int i, int i2, byte b, byte b2) {
        Logger logger = f17515g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Http2.m4872a(false, i, i2, b, b2));
        }
        int i3 = this.f17519d;
        if (i2 > i3) {
            Http2.m4871b("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        } else if ((Integer.MIN_VALUE & i) == 0) {
            BufferedSink gVar = this.f17516a;
            gVar.writeByte((i2 >>> 16) & NeuQuant.maxnetpos);
            gVar.writeByte((i2 >>> 8) & NeuQuant.maxnetpos);
            gVar.writeByte(i2 & NeuQuant.maxnetpos);
            this.f17516a.writeByte(b & 255);
            this.f17516a.writeByte(b2 & 255);
            this.f17516a.writeInt(i & Integer.MAX_VALUE);
        } else {
            Http2.m4871b("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
    }
}
