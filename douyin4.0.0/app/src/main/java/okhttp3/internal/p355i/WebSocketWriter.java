package okhttp3.internal.p355i;

import java.io.IOException;
import java.util.Random;
import kotlinx.coroutines.scheduling.C7427n;
import okio.BufferedSink;
import okio.ByteString;
import okio.C7593c;
import okio.C7608y;
import okio.Sink;

/* renamed from: okhttp3.internal.i.d */
/* loaded from: classes2.dex */
final class WebSocketWriter {

    /* renamed from: a */
    final boolean f37215a;

    /* renamed from: b */
    final Random f37216b;

    /* renamed from: c */
    final BufferedSink f37217c;

    /* renamed from: d */
    final C7593c f37218d;

    /* renamed from: e */
    boolean f37219e;

    /* renamed from: f */
    final C7593c f37220f = new C7593c();

    /* renamed from: g */
    final C7570a f37221g = new C7570a();

    /* renamed from: h */
    boolean f37222h;

    /* renamed from: i */
    private final byte[] f37223i;

    /* renamed from: j */
    private final C7593c.C7596a f37224j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebSocketWriter(boolean z, BufferedSink dVar, Random random) {
        if (dVar == null) {
            throw new NullPointerException("sink == null");
        } else if (random != null) {
            this.f37215a = z;
            this.f37217c = dVar;
            this.f37218d = dVar.mo653c();
            this.f37216b = random;
            C7593c.C7596a aVar = null;
            this.f37223i = z ? new byte[4] : null;
            this.f37224j = z ? new C7593c.C7596a() : aVar;
        } else {
            throw new NullPointerException("random == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1195a(ByteString byteString) throws IOException {
        m1194b(9, byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1193b(ByteString byteString) throws IOException {
        m1194b(10, byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1196a(int i, ByteString byteString) throws IOException {
        ByteString byteString2 = ByteString.EMPTY;
        if (!(i == 0 && byteString == null)) {
            if (i != 0) {
                WebSocketProtocol.m1210b(i);
            }
            C7593c cVar = new C7593c();
            cVar.mo678l(i);
            if (byteString != null) {
                cVar.mo682g(byteString);
            }
            byteString2 = cVar.mo635s();
        }
        try {
            m1194b(8, byteString2);
        } finally {
            this.f37219e = true;
        }
    }

    /* renamed from: b */
    private void m1194b(int i, ByteString byteString) throws IOException {
        if (!this.f37219e) {
            int size = byteString.size();
            if (size <= 125) {
                this.f37218d.mo677m(i | 128);
                if (this.f37215a) {
                    this.f37218d.mo677m(size | 128);
                    this.f37216b.nextBytes(this.f37223i);
                    this.f37218d.mo684d(this.f37223i);
                    if (size > 0) {
                        long b = this.f37218d.m777b();
                        this.f37218d.mo682g(byteString);
                        this.f37218d.m774b(this.f37224j);
                        this.f37224j.m749a(b);
                        WebSocketProtocol.m1211a(this.f37224j, this.f37223i);
                        this.f37224j.close();
                    }
                } else {
                    this.f37218d.mo677m(size);
                    this.f37218d.mo682g(byteString);
                }
                this.f37217c.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Sink m1198a(int i, long j) {
        if (!this.f37222h) {
            this.f37222h = true;
            C7570a aVar = this.f37221g;
            aVar.f37225a = i;
            aVar.f37226b = j;
            aVar.f37227c = true;
            aVar.f37228d = false;
            return aVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    /* renamed from: a */
    void m1197a(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.f37219e) {
            int i2 = 0;
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.f37218d.mo677m(i);
            if (this.f37215a) {
                i2 = 128;
            }
            if (j <= 125) {
                this.f37218d.mo677m(((int) j) | i2);
            } else if (j <= 65535) {
                this.f37218d.mo677m(i2 | 126);
                this.f37218d.mo678l((int) j);
            } else {
                this.f37218d.mo677m(i2 | C7427n.f36217c);
                this.f37218d.mo672q(j);
            }
            if (this.f37215a) {
                this.f37216b.nextBytes(this.f37223i);
                this.f37218d.mo684d(this.f37223i);
                if (j > 0) {
                    long b = this.f37218d.m777b();
                    this.f37218d.mo615a_(this.f37220f, j);
                    this.f37218d.m774b(this.f37224j);
                    this.f37224j.m749a(b);
                    WebSocketProtocol.m1211a(this.f37224j, this.f37223i);
                    this.f37224j.close();
                }
            } else {
                this.f37218d.mo615a_(this.f37220f, j);
            }
            this.f37217c.mo683f();
            return;
        }
        throw new IOException("closed");
    }

    /* compiled from: WebSocketWriter.java */
    /* renamed from: okhttp3.internal.i.d$a */
    /* loaded from: classes2.dex */
    final class C7570a implements Sink {

        /* renamed from: a */
        int f37225a;

        /* renamed from: b */
        long f37226b;

        /* renamed from: c */
        boolean f37227c;

        /* renamed from: d */
        boolean f37228d;

        C7570a() {
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C7593c cVar, long j) throws IOException {
            if (!this.f37228d) {
                WebSocketWriter.this.f37220f.mo615a_(cVar, j);
                boolean z = this.f37227c && this.f37226b != -1 && WebSocketWriter.this.f37220f.m777b() > this.f37226b - 8192;
                long i = WebSocketWriter.this.f37220f.m758i();
                if (i > 0 && !z) {
                    WebSocketWriter.this.m1197a(this.f37225a, i, this.f37227c, false);
                    this.f37227c = false;
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f37228d) {
                WebSocketWriter dVar = WebSocketWriter.this;
                dVar.m1197a(this.f37225a, dVar.f37220f.m777b(), this.f37227c, false);
                this.f37227c = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C7608y mo616a() {
            return WebSocketWriter.this.f37217c.mo616a();
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f37228d) {
                WebSocketWriter dVar = WebSocketWriter.this;
                dVar.m1197a(this.f37225a, dVar.f37220f.m777b(), this.f37227c, true);
                this.f37228d = true;
                WebSocketWriter.this.f37222h = false;
                return;
            }
            throw new IOException("closed");
        }
    }
}
