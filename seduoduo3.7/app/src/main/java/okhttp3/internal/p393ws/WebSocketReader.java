package okhttp3.internal.p393ws;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* renamed from: okhttp3.internal.ws.WebSocketReader */
/* loaded from: classes3.dex */
public final class WebSocketReader {

    /* renamed from: a */
    public final boolean f42128a;

    /* renamed from: b */
    public final BufferedSource f42129b;

    /* renamed from: c */
    public final FrameCallback f42130c;

    /* renamed from: d */
    public boolean f42131d;

    /* renamed from: e */
    public int f42132e;

    /* renamed from: f */
    public long f42133f;

    /* renamed from: g */
    public boolean f42134g;

    /* renamed from: h */
    public boolean f42135h;

    /* renamed from: i */
    public final Buffer f42136i = new Buffer();

    /* renamed from: j */
    public final Buffer f42137j = new Buffer();

    /* renamed from: k */
    public final byte[] f42138k;

    /* renamed from: l */
    public final Buffer.UnsafeCursor f42139l;

    /* renamed from: okhttp3.internal.ws.WebSocketReader$FrameCallback */
    /* loaded from: classes3.dex */
    public interface FrameCallback {
        /* renamed from: a */
        void mo2578a(int i, String str);

        /* renamed from: a */
        void mo2577a(String str) throws IOException;

        /* renamed from: a */
        void mo2576a(ByteString byteString) throws IOException;

        /* renamed from: b */
        void mo2575b(ByteString byteString);

        /* renamed from: c */
        void mo2574c(ByteString byteString);
    }

    public WebSocketReader(boolean z, BufferedSource bufferedSource, FrameCallback frameCallback) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        } else if (frameCallback != null) {
            this.f42128a = z;
            this.f42129b = bufferedSource;
            this.f42130c = frameCallback;
            Buffer.UnsafeCursor unsafeCursor = null;
            this.f42138k = z ? null : new byte[4];
            this.f42139l = !z ? new Buffer.UnsafeCursor() : unsafeCursor;
        } else {
            throw new NullPointerException("frameCallback == null");
        }
    }

    /* renamed from: a */
    public void m2584a() throws IOException {
        m2582c();
        if (this.f42135h) {
            m2583b();
        } else {
            m2580e();
        }
    }

    /* renamed from: b */
    public final void m2583b() throws IOException {
        String str;
        long j = this.f42133f;
        if (j > 0) {
            this.f42129b.mo2474a(this.f42136i, j);
            if (!this.f42128a) {
                this.f42136i.m2545a(this.f42139l);
                this.f42139l.m2530a(0L);
                WebSocketProtocol.m2585a(this.f42139l, this.f42138k);
                this.f42139l.close();
            }
        }
        switch (this.f42132e) {
            case 8:
                short s = 1005;
                long size = this.f42136i.size();
                if (size != 1) {
                    if (size != 0) {
                        s = this.f42136i.readShort();
                        str = this.f42136i.mo2458v();
                        String a = WebSocketProtocol.m2586a(s);
                        if (a != null) {
                            throw new ProtocolException(a);
                        }
                    } else {
                        str = "";
                    }
                    this.f42130c.mo2578a(s, str);
                    this.f42131d = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.f42130c.mo2575b(this.f42136i.m2536e());
                return;
            case 10:
                this.f42130c.mo2574c(this.f42136i.m2536e());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f42132e));
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    public final void m2582c() throws IOException {
        if (!this.f42131d) {
            long f = this.f42129b.mo2428l().mo2421f();
            this.f42129b.mo2428l().mo2424b();
            try {
                int readByte = this.f42129b.readByte() & 255;
                this.f42129b.mo2428l().mo2419a(f, TimeUnit.NANOSECONDS);
                this.f42132e = readByte & 15;
                boolean z = true;
                this.f42134g = (readByte & 128) != 0;
                this.f42135h = (readByte & 8) != 0;
                if (!this.f42135h || this.f42134g) {
                    boolean z2 = (readByte & 64) != 0;
                    boolean z3 = (readByte & 32) != 0;
                    boolean z4 = (readByte & 16) != 0;
                    if (z2 || z3 || z4) {
                        throw new ProtocolException("Reserved flags are unsupported.");
                    }
                    int readByte2 = this.f42129b.readByte() & 255;
                    if ((readByte2 & 128) == 0) {
                        z = false;
                    }
                    boolean z5 = this.f42128a;
                    if (z == z5) {
                        throw new ProtocolException(z5 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    this.f42133f = readByte2 & 127;
                    long j = this.f42133f;
                    if (j == 126) {
                        this.f42133f = this.f42129b.readShort() & 65535;
                    } else if (j == 127) {
                        this.f42133f = this.f42129b.readLong();
                        if (this.f42133f < 0) {
                            throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f42133f) + " > 0x7FFFFFFFFFFFFFFF");
                        }
                    }
                    if (this.f42135h && this.f42133f > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    } else if (z) {
                        this.f42129b.readFully(this.f42138k);
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th) {
                this.f42129b.mo2428l().mo2419a(f, TimeUnit.NANOSECONDS);
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: d */
    public final void m2581d() throws IOException {
        while (!this.f42131d) {
            long j = this.f42133f;
            if (j > 0) {
                this.f42129b.mo2474a(this.f42137j, j);
                if (!this.f42128a) {
                    this.f42137j.m2545a(this.f42139l);
                    this.f42139l.m2530a(this.f42137j.size() - this.f42133f);
                    WebSocketProtocol.m2585a(this.f42139l, this.f42138k);
                    this.f42139l.close();
                }
            }
            if (!this.f42134g) {
                m2579f();
                if (this.f42132e != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f42132e));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }

    /* renamed from: e */
    public final void m2580e() throws IOException {
        int i = this.f42132e;
        if (i == 1 || i == 2) {
            m2581d();
            if (i == 1) {
                this.f42130c.mo2577a(this.f42137j.mo2458v());
            } else {
                this.f42130c.mo2576a(this.f42137j.m2536e());
            }
        } else {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
    }

    /* renamed from: f */
    public final void m2579f() throws IOException {
        while (!this.f42131d) {
            m2582c();
            if (this.f42135h) {
                m2583b();
            } else {
                return;
            }
        }
    }
}
