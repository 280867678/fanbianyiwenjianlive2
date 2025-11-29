package okhttp3.internal.p355i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.scheduling.C7427n;
import okio.BufferedSource;
import okio.ByteString;
import okio.C7593c;

/* renamed from: okhttp3.internal.i.c */
/* loaded from: classes2.dex */
final class WebSocketReader {

    /* renamed from: a */
    final boolean f37203a;

    /* renamed from: b */
    final BufferedSource f37204b;

    /* renamed from: c */
    final AbstractC7569a f37205c;

    /* renamed from: d */
    boolean f37206d;

    /* renamed from: e */
    int f37207e;

    /* renamed from: f */
    long f37208f;

    /* renamed from: g */
    boolean f37209g;

    /* renamed from: h */
    boolean f37210h;

    /* renamed from: i */
    private final C7593c f37211i = new C7593c();

    /* renamed from: j */
    private final C7593c f37212j = new C7593c();

    /* renamed from: k */
    private final byte[] f37213k;

    /* renamed from: l */
    private final C7593c.C7596a f37214l;

    /* compiled from: WebSocketReader.java */
    /* renamed from: okhttp3.internal.i.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7569a {
        /* renamed from: b */
        void mo1203b(int i, String str);

        /* renamed from: b */
        void mo1202b(String str) throws IOException;

        /* renamed from: b */
        void mo1201b(ByteString byteString) throws IOException;

        /* renamed from: c */
        void mo1200c(ByteString byteString);

        /* renamed from: d */
        void mo1199d(ByteString byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebSocketReader(boolean z, BufferedSource eVar, AbstractC7569a aVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        } else if (aVar != null) {
            this.f37203a = z;
            this.f37204b = eVar;
            this.f37205c = aVar;
            C7593c.C7596a aVar2 = null;
            this.f37213k = z ? null : new byte[4];
            this.f37214l = !z ? new C7593c.C7596a() : aVar2;
        } else {
            throw new NullPointerException("frameCallback == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1209a() throws IOException {
        m1208b();
        if (this.f37210h) {
            m1207c();
        } else {
            m1206d();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private void m1208b() throws IOException {
        if (!this.f37206d) {
            long ax_ = this.f37204b.mo614a().ax_();
            this.f37204b.mo614a().aw_();
            try {
                int j = this.f37204b.mo644j() & 255;
                this.f37204b.mo614a().mo607a(ax_, TimeUnit.NANOSECONDS);
                this.f37207e = j & 15;
                boolean z = true;
                this.f37209g = (j & 128) != 0;
                this.f37210h = (j & 8) != 0;
                if (!this.f37210h || this.f37209g) {
                    boolean z2 = (j & 64) != 0;
                    boolean z3 = (j & 32) != 0;
                    boolean z4 = (j & 16) != 0;
                    if (z2 || z3 || z4) {
                        throw new ProtocolException("Reserved flags are unsupported.");
                    }
                    int j2 = this.f37204b.mo644j() & 255;
                    if ((j2 & 128) == 0) {
                        z = false;
                    }
                    boolean z5 = this.f37203a;
                    if (z == z5) {
                        throw new ProtocolException(z5 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    this.f37208f = j2 & C7427n.f36217c;
                    long j3 = this.f37208f;
                    if (j3 == 126) {
                        this.f37208f = this.f37204b.mo643k() & 65535;
                    } else if (j3 == 127) {
                        this.f37208f = this.f37204b.mo641m();
                        if (this.f37208f < 0) {
                            throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f37208f) + " > 0x7FFFFFFFFFFFFFFF");
                        }
                    }
                    if (this.f37210h && this.f37208f > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    } else if (z) {
                        this.f37204b.mo654b(this.f37213k);
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th) {
                this.f37204b.mo614a().mo607a(ax_, TimeUnit.NANOSECONDS);
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: c */
    private void m1207c() throws IOException {
        long j = this.f37208f;
        if (j > 0) {
            this.f37204b.mo655b(this.f37211i, j);
            if (!this.f37203a) {
                this.f37211i.m774b(this.f37214l);
                this.f37214l.m749a(0L);
                WebSocketProtocol.m1211a(this.f37214l, this.f37213k);
                this.f37214l.close();
            }
        }
        switch (this.f37207e) {
            case 8:
                short s = 1005;
                String str = "";
                long b = this.f37211i.m777b();
                if (b != 1) {
                    if (b != 0) {
                        s = this.f37211i.mo643k();
                        str = this.f37211i.mo634t();
                        String a = WebSocketProtocol.m1213a(s);
                        if (a != null) {
                            throw new ProtocolException(a);
                        }
                    }
                    this.f37205c.mo1203b(s, str);
                    this.f37206d = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.f37205c.mo1200c(this.f37211i.mo635s());
                return;
            case 10:
                this.f37205c.mo1199d(this.f37211i.mo635s());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f37207e));
        }
    }

    /* renamed from: d */
    private void m1206d() throws IOException {
        int i = this.f37207e;
        if (i == 1 || i == 2) {
            m1204f();
            if (i == 1) {
                this.f37205c.mo1202b(this.f37212j.mo634t());
            } else {
                this.f37205c.mo1201b(this.f37212j.mo635s());
            }
        } else {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
    }

    /* renamed from: e */
    private void m1205e() throws IOException {
        while (!this.f37206d) {
            m1208b();
            if (this.f37210h) {
                m1207c();
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m1204f() throws IOException {
        while (!this.f37206d) {
            long j = this.f37208f;
            if (j > 0) {
                this.f37204b.mo655b(this.f37212j, j);
                if (!this.f37203a) {
                    this.f37212j.m774b(this.f37214l);
                    this.f37214l.m749a(this.f37212j.m777b() - this.f37208f);
                    WebSocketProtocol.m1211a(this.f37214l, this.f37213k);
                    this.f37214l.close();
                }
            }
            if (!this.f37209g) {
                m1205e();
                if (this.f37207e != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f37207e));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }
}
