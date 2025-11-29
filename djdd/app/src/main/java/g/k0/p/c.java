package g.k0.p;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import e.a.a.c.b;
import h.c;
import h.e;
import h.f;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: WebSocketReader.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    final boolean f12312a;

    /* renamed from: b  reason: collision with root package name */
    final e f12313b;

    /* renamed from: c  reason: collision with root package name */
    final a f12314c;

    /* renamed from: d  reason: collision with root package name */
    boolean f12315d;

    /* renamed from: e  reason: collision with root package name */
    int f12316e;

    /* renamed from: f  reason: collision with root package name */
    long f12317f;

    /* renamed from: g  reason: collision with root package name */
    boolean f12318g;

    /* renamed from: h  reason: collision with root package name */
    boolean f12319h;

    /* renamed from: i  reason: collision with root package name */
    private final h.c f12320i = new h.c();

    /* renamed from: j  reason: collision with root package name */
    private final h.c f12321j = new h.c();

    /* renamed from: k  reason: collision with root package name */
    private final byte[] f12322k;
    private final c.C0340c l;

    /* compiled from: WebSocketReader.java */
    /* loaded from: classes.dex */
    public interface a {
        void b(int i2, String str);

        void b(f fVar) throws IOException;

        void b(String str) throws IOException;

        void c(f fVar);

        void d(f fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(boolean z, e eVar, a aVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        } else if (aVar != null) {
            this.f12312a = z;
            this.f12313b = eVar;
            this.f12314c = aVar;
            c.C0340c cVar = null;
            this.f12322k = z ? null : new byte[4];
            this.l = !z ? new c.C0340c() : cVar;
        } else {
            throw new NullPointerException("frameCallback == null");
        }
    }

    private void b() throws IOException {
        String str;
        long j2 = this.f12317f;
        if (j2 > 0) {
            this.f12313b.a(this.f12320i, j2);
            if (!this.f12312a) {
                this.f12320i.a(this.l);
                this.l.k(0L);
                b.a(this.l, this.f12322k);
                this.l.close();
            }
        }
        switch (this.f12316e) {
            case 8:
                short s = 1005;
                long A = this.f12320i.A();
                if (A != 1) {
                    if (A != 0) {
                        s = this.f12320i.readShort();
                        str = this.f12320i.m();
                        String a2 = b.a(s);
                        if (a2 != null) {
                            throw new ProtocolException(a2);
                        }
                    } else {
                        str = "";
                    }
                    this.f12314c.b(s, str);
                    this.f12315d = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.f12314c.c(this.f12320i.j());
                return;
            case 10:
                this.f12314c.d(this.f12320i.j());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f12316e));
        }
    }

    /* JADX WARN: Finally extract failed */
    private void c() throws IOException {
        if (!this.f12315d) {
            long f2 = this.f12313b.U().f();
            this.f12313b.U().b();
            try {
                int readByte = this.f12313b.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                this.f12313b.U().b(f2, TimeUnit.NANOSECONDS);
                this.f12316e = readByte & 15;
                boolean z = true;
                this.f12318g = (readByte & b.FILTER_TYPE_DUPLICATE_MERGE) != 0;
                this.f12319h = (readByte & 8) != 0;
                if (!this.f12319h || this.f12318g) {
                    boolean z2 = (readByte & 64) != 0;
                    boolean z3 = (readByte & 32) != 0;
                    boolean z4 = (readByte & 16) != 0;
                    if (z2 || z3 || z4) {
                        throw new ProtocolException("Reserved flags are unsupported.");
                    }
                    int readByte2 = this.f12313b.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                    if ((readByte2 & b.FILTER_TYPE_DUPLICATE_MERGE) == 0) {
                        z = false;
                    }
                    boolean z5 = this.f12312a;
                    if (z == z5) {
                        throw new ProtocolException(z5 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    this.f12317f = readByte2 & 127;
                    long j2 = this.f12317f;
                    if (j2 == 126) {
                        this.f12317f = this.f12313b.readShort() & 65535;
                    } else if (j2 == 127) {
                        this.f12317f = this.f12313b.readLong();
                        if (this.f12317f < 0) {
                            throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f12317f) + " > 0x7FFFFFFFFFFFFFFF");
                        }
                    }
                    if (this.f12319h && this.f12317f > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    } else if (z) {
                        this.f12313b.readFully(this.f12322k);
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th) {
                this.f12313b.U().b(f2, TimeUnit.NANOSECONDS);
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void d() throws IOException {
        while (!this.f12315d) {
            long j2 = this.f12317f;
            if (j2 > 0) {
                this.f12313b.a(this.f12321j, j2);
                if (!this.f12312a) {
                    this.f12321j.a(this.l);
                    this.l.k(this.f12321j.A() - this.f12317f);
                    b.a(this.l, this.f12322k);
                    this.l.close();
                }
            }
            if (!this.f12318g) {
                f();
                if (this.f12316e != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f12316e));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }

    private void e() throws IOException {
        int i2 = this.f12316e;
        if (i2 == 1 || i2 == 2) {
            d();
            if (i2 == 1) {
                this.f12314c.b(this.f12321j.m());
            } else {
                this.f12314c.b(this.f12321j.j());
            }
        } else {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i2));
        }
    }

    private void f() throws IOException {
        while (!this.f12315d) {
            c();
            if (this.f12319h) {
                b();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() throws IOException {
        c();
        if (this.f12319h) {
            b();
        } else {
            e();
        }
    }
}
