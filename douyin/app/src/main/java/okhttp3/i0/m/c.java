package okhttp3.i0.m;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.scheduling.m;
import okio.ByteString;
import okio.c;
import okio.e;

/* compiled from: WebSocketReader.java */
/* loaded from: classes2.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    final boolean f10434a;

    /* renamed from: b  reason: collision with root package name */
    final e f10435b;

    /* renamed from: c  reason: collision with root package name */
    final a f10436c;

    /* renamed from: d  reason: collision with root package name */
    boolean f10437d;
    int e;
    long f;
    boolean g;
    boolean h;
    private final okio.c i = new okio.c();
    private final okio.c j = new okio.c();
    private final byte[] k;
    private final c.C0397c l;

    /* compiled from: WebSocketReader.java */
    /* loaded from: classes2.dex */
    public interface a {
        void b(int i, String str);

        void b(String str) throws IOException;

        void b(ByteString byteString) throws IOException;

        void c(ByteString byteString);

        void d(ByteString byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(boolean z, e eVar, a aVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        } else if (aVar != null) {
            this.f10434a = z;
            this.f10435b = eVar;
            this.f10436c = aVar;
            c.C0397c cVar = null;
            this.k = z ? null : new byte[4];
            this.l = !z ? new c.C0397c() : cVar;
        } else {
            throw new NullPointerException("frameCallback == null");
        }
    }

    private void b() throws IOException {
        String str;
        long j = this.f;
        if (j > 0) {
            this.f10435b.a(this.i, j);
            if (!this.f10434a) {
                this.i.a(this.l);
                this.l.n(0L);
                b.a(this.l, this.k);
                this.l.close();
            }
        }
        switch (this.e) {
            case 8:
                short s = 1005;
                long H = this.i.H();
                if (H != 1) {
                    if (H != 0) {
                        s = this.i.readShort();
                        str = this.i.o();
                        String a2 = b.a(s);
                        if (a2 != null) {
                            throw new ProtocolException(a2);
                        }
                    } else {
                        str = "";
                    }
                    this.f10436c.b(s, str);
                    this.f10437d = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.f10436c.c(this.i.l());
                return;
            case 10:
                this.f10436c.d(this.i.l());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.e));
        }
    }

    /* JADX WARN: Finally extract failed */
    private void c() throws IOException {
        if (!this.f10437d) {
            long f = this.f10435b.a().f();
            this.f10435b.a().b();
            try {
                int readByte = this.f10435b.readByte() & 255;
                this.f10435b.a().b(f, TimeUnit.NANOSECONDS);
                this.e = readByte & 15;
                boolean z = true;
                this.g = (readByte & 128) != 0;
                this.h = (readByte & 8) != 0;
                if (!this.h || this.g) {
                    boolean z2 = (readByte & 64) != 0;
                    boolean z3 = (readByte & 32) != 0;
                    boolean z4 = (readByte & 16) != 0;
                    if (z2 || z3 || z4) {
                        throw new ProtocolException("Reserved flags are unsupported.");
                    }
                    int readByte2 = this.f10435b.readByte() & 255;
                    if ((readByte2 & 128) == 0) {
                        z = false;
                    }
                    boolean z5 = this.f10434a;
                    if (z == z5) {
                        throw new ProtocolException(z5 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    this.f = readByte2 & m.f10251c;
                    long j = this.f;
                    if (j == 126) {
                        this.f = this.f10435b.readShort() & 65535;
                    } else if (j == 127) {
                        this.f = this.f10435b.readLong();
                        if (this.f < 0) {
                            throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f) + " > 0x7FFFFFFFFFFFFFFF");
                        }
                    }
                    if (this.h && this.f > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    } else if (z) {
                        this.f10435b.readFully(this.k);
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th) {
                this.f10435b.a().b(f, TimeUnit.NANOSECONDS);
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void d() throws IOException {
        while (!this.f10437d) {
            long j = this.f;
            if (j > 0) {
                this.f10435b.a(this.j, j);
                if (!this.f10434a) {
                    this.j.a(this.l);
                    this.l.n(this.j.H() - this.f);
                    b.a(this.l, this.k);
                    this.l.close();
                }
            }
            if (!this.g) {
                f();
                if (this.e != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.e));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }

    private void e() throws IOException {
        int i = this.e;
        if (i == 1 || i == 2) {
            d();
            if (i == 1) {
                this.f10436c.b(this.j.o());
            } else {
                this.f10436c.b(this.j.l());
            }
        } else {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
    }

    private void f() throws IOException {
        while (!this.f10437d) {
            c();
            if (this.h) {
                b();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() throws IOException {
        c();
        if (this.h) {
            b();
        } else {
            e();
        }
    }
}
