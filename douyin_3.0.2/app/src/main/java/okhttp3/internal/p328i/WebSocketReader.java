package okhttp3.internal.p328i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.scheduling.C6359n;
import okio.BufferedSource;
import okio.ByteString;
import okio.C6525c;

/* renamed from: okhttp3.internal.i.c */
/* loaded from: classes2.dex */
final class WebSocketReader {

    /* renamed from: a */
    final boolean f33685a;

    /* renamed from: b */
    final BufferedSource f33686b;

    /* renamed from: c */
    final AbstractC6501a f33687c;

    /* renamed from: d */
    boolean f33688d;

    /* renamed from: e */
    int f33689e;

    /* renamed from: f */
    long f33690f;

    /* renamed from: g */
    boolean f33691g;

    /* renamed from: h */
    boolean f33692h;

    /* renamed from: i */
    private final C6525c f33693i = new C6525c();

    /* renamed from: j */
    private final C6525c f33694j = new C6525c();

    /* renamed from: k */
    private final byte[] f33695k;

    /* renamed from: l */
    private final C6525c.C6528a f33696l;

    /* compiled from: WebSocketReader.java */
    /* renamed from: okhttp3.internal.i.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6501a {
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
    public WebSocketReader(boolean z, BufferedSource eVar, AbstractC6501a aVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        } else if (aVar != null) {
            this.f33685a = z;
            this.f33686b = eVar;
            this.f33687c = aVar;
            C6525c.C6528a aVar2 = null;
            this.f33695k = z ? null : new byte[4];
            this.f33696l = !z ? new C6525c.C6528a() : aVar2;
        } else {
            throw new NullPointerException("frameCallback == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1209a() throws IOException {
        m1208b();
        if (this.f33692h) {
            m1207c();
        } else {
            m1206d();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private void m1208b() throws IOException {
        if (!this.f33688d) {
            long av_ = this.f33686b.mo614a().av_();
            this.f33686b.mo614a().au_();
            try {
                int j = this.f33686b.mo644j() & 255;
                this.f33686b.mo614a().mo607a(av_, TimeUnit.NANOSECONDS);
                this.f33689e = j & 15;
                boolean z = true;
                this.f33691g = (j & 128) != 0;
                this.f33692h = (j & 8) != 0;
                if (!this.f33692h || this.f33691g) {
                    boolean z2 = (j & 64) != 0;
                    boolean z3 = (j & 32) != 0;
                    boolean z4 = (j & 16) != 0;
                    if (z2 || z3 || z4) {
                        throw new ProtocolException("Reserved flags are unsupported.");
                    }
                    int j2 = this.f33686b.mo644j() & 255;
                    if ((j2 & 128) == 0) {
                        z = false;
                    }
                    boolean z5 = this.f33685a;
                    if (z == z5) {
                        throw new ProtocolException(z5 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    this.f33690f = j2 & C6359n.f32699c;
                    long j3 = this.f33690f;
                    if (j3 == 126) {
                        this.f33690f = this.f33686b.mo643k() & 65535;
                    } else if (j3 == 127) {
                        this.f33690f = this.f33686b.mo641m();
                        if (this.f33690f < 0) {
                            throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f33690f) + " > 0x7FFFFFFFFFFFFFFF");
                        }
                    }
                    if (this.f33692h && this.f33690f > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    } else if (z) {
                        this.f33686b.mo654b(this.f33695k);
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th) {
                this.f33686b.mo614a().mo607a(av_, TimeUnit.NANOSECONDS);
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: c */
    private void m1207c() throws IOException {
        long j = this.f33690f;
        if (j > 0) {
            this.f33686b.mo655b(this.f33693i, j);
            if (!this.f33685a) {
                this.f33693i.m774b(this.f33696l);
                this.f33696l.m749a(0L);
                WebSocketProtocol.m1211a(this.f33696l, this.f33695k);
                this.f33696l.close();
            }
        }
        switch (this.f33689e) {
            case 8:
                short s = 1005;
                String str = "";
                long b = this.f33693i.m777b();
                if (b != 1) {
                    if (b != 0) {
                        s = this.f33693i.mo643k();
                        str = this.f33693i.mo634t();
                        String a = WebSocketProtocol.m1213a(s);
                        if (a != null) {
                            throw new ProtocolException(a);
                        }
                    }
                    this.f33687c.mo1203b(s, str);
                    this.f33688d = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.f33687c.mo1200c(this.f33693i.mo635s());
                return;
            case 10:
                this.f33687c.mo1199d(this.f33693i.mo635s());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f33689e));
        }
    }

    /* renamed from: d */
    private void m1206d() throws IOException {
        int i = this.f33689e;
        if (i == 1 || i == 2) {
            m1204f();
            if (i == 1) {
                this.f33687c.mo1202b(this.f33694j.mo634t());
            } else {
                this.f33687c.mo1201b(this.f33694j.mo635s());
            }
        } else {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
    }

    /* renamed from: e */
    private void m1205e() throws IOException {
        while (!this.f33688d) {
            m1208b();
            if (this.f33692h) {
                m1207c();
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m1204f() throws IOException {
        while (!this.f33688d) {
            long j = this.f33690f;
            if (j > 0) {
                this.f33686b.mo655b(this.f33694j, j);
                if (!this.f33685a) {
                    this.f33694j.m774b(this.f33696l);
                    this.f33696l.m749a(this.f33694j.m777b() - this.f33690f);
                    WebSocketProtocol.m1211a(this.f33696l, this.f33695k);
                    this.f33696l.close();
                }
            }
            if (!this.f33691g) {
                m1205e();
                if (this.f33689e != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f33689e));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }
}
