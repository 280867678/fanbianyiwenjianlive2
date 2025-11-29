package okhttp3.internal.p535j;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.AbstractC20178e;
import okio.ByteString;
import okio.C20173c;

/* renamed from: okhttp3.internal.j.c */
/* loaded from: classes.dex */
final class C20128c {

    /* renamed from: a */
    final boolean f62152a;

    /* renamed from: b */
    final AbstractC20178e f62153b;

    /* renamed from: c */
    final AbstractC20129a f62154c;

    /* renamed from: d */
    boolean f62155d;

    /* renamed from: e */
    int f62156e;

    /* renamed from: f */
    long f62157f;

    /* renamed from: g */
    boolean f62158g;

    /* renamed from: h */
    boolean f62159h;

    /* renamed from: i */
    private final C20173c f62160i = new C20173c();

    /* renamed from: j */
    private final C20173c f62161j = new C20173c();

    /* renamed from: k */
    private final byte[] f62162k;

    /* renamed from: l */
    private final C20173c.C20176a f62163l;

    /* renamed from: okhttp3.internal.j.c$a */
    /* loaded from: classes3.dex */
    public interface AbstractC20129a {
        /* renamed from: b */
        void mo7893b(int i, String str);

        /* renamed from: b */
        void mo7892b(String str) throws IOException;

        /* renamed from: b */
        void mo7891b(ByteString byteString) throws IOException;

        /* renamed from: c */
        void mo7890c(ByteString byteString);

        /* renamed from: d */
        void mo7889d(ByteString byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20128c(boolean z, AbstractC20178e eVar, AbstractC20129a aVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        } else if (aVar != null) {
            this.f62152a = z;
            this.f62153b = eVar;
            this.f62154c = aVar;
            C20173c.C20176a aVar2 = null;
            this.f62162k = z ? null : new byte[4];
            this.f62163l = !z ? new C20173c.C20176a() : aVar2;
        } else {
            throw new NullPointerException("frameCallback == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7899a() throws IOException {
        m7898b();
        if (this.f62159h) {
            m7897c();
        } else {
            m7896d();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private void m7898b() throws IOException {
        if (!this.f62155d) {
            long D_ = this.f62153b.timeout().mo7314D_();
            this.f62153b.timeout().mo7312F_();
            try {
                int i = this.f62153b.mo7339i() & 255;
                this.f62153b.timeout().mo7306a(D_, TimeUnit.NANOSECONDS);
                this.f62156e = i & 15;
                boolean z = true;
                this.f62158g = (i & 128) != 0;
                this.f62159h = (i & 8) != 0;
                if (!this.f62159h || this.f62158g) {
                    boolean z2 = (i & 64) != 0;
                    boolean z3 = (i & 32) != 0;
                    boolean z4 = (i & 16) != 0;
                    if (z2 || z3 || z4) {
                        throw new ProtocolException("Reserved flags are unsupported.");
                    }
                    int i2 = this.f62153b.mo7339i() & 255;
                    if ((i2 & 128) == 0) {
                        z = false;
                    }
                    boolean z5 = this.f62152a;
                    if (z == z5) {
                        throw new ProtocolException(z5 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    this.f62157f = i2 & 127;
                    long j = this.f62157f;
                    if (j == 126) {
                        this.f62157f = this.f62153b.mo7337j() & 65535;
                    } else if (j == 127) {
                        this.f62157f = this.f62153b.mo7335l();
                        if (this.f62157f < 0) {
                            throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f62157f) + " > 0x7FFFFFFFFFFFFFFF");
                        }
                    }
                    if (this.f62159h && this.f62157f > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    } else if (z) {
                        this.f62153b.mo7347b(this.f62162k);
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th) {
                this.f62153b.timeout().mo7306a(D_, TimeUnit.NANOSECONDS);
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: c */
    private void m7897c() throws IOException {
        String str;
        long j = this.f62157f;
        if (j > 0) {
            this.f62153b.mo7356a(this.f62160i, j);
            if (!this.f62152a) {
                this.f62160i.m7468b(this.f62163l);
                this.f62163l.m7442a(0L);
                C20127b.m7901a(this.f62163l, this.f62162k);
                this.f62163l.close();
            }
        }
        switch (this.f62156e) {
            case 8:
                short s = 1005;
                long a = this.f62160i.m7488a();
                if (a != 1) {
                    if (a != 0) {
                        s = this.f62160i.mo7337j();
                        str = this.f62160i.mo7328s();
                        String a2 = C20127b.m7903a(s);
                        if (a2 != null) {
                            throw new ProtocolException(a2);
                        }
                    } else {
                        str = "";
                    }
                    this.f62154c.mo7893b(s, str);
                    this.f62155d = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.f62154c.mo7890c(this.f62160i.mo7329r());
                return;
            case 10:
                this.f62154c.mo7889d(this.f62160i.mo7329r());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f62156e));
        }
    }

    /* renamed from: d */
    private void m7896d() throws IOException {
        int i = this.f62156e;
        if (i == 1 || i == 2) {
            m7894f();
            if (i == 1) {
                this.f62154c.mo7892b(this.f62161j.mo7328s());
            } else {
                this.f62154c.mo7891b(this.f62161j.mo7329r());
            }
        } else {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
    }

    /* renamed from: e */
    private void m7895e() throws IOException {
        while (!this.f62155d) {
            m7898b();
            if (this.f62159h) {
                m7897c();
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m7894f() throws IOException {
        while (!this.f62155d) {
            long j = this.f62157f;
            if (j > 0) {
                this.f62153b.mo7356a(this.f62161j, j);
                if (!this.f62152a) {
                    this.f62161j.m7468b(this.f62163l);
                    this.f62163l.m7442a(this.f62161j.m7488a() - this.f62157f);
                    C20127b.m7901a(this.f62163l, this.f62162k);
                    this.f62163l.close();
                }
            }
            if (!this.f62158g) {
                m7895e();
                if (this.f62156e != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f62156e));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }
}
