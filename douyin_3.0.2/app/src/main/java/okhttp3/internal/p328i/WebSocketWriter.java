package okhttp3.internal.p328i;

import java.io.IOException;
import java.util.Random;
import kotlinx.coroutines.scheduling.C6359n;
import okio.BufferedSink;
import okio.ByteString;
import okio.C6525c;
import okio.C6540y;
import okio.Sink;

/* renamed from: okhttp3.internal.i.d */
/* loaded from: classes2.dex */
final class WebSocketWriter {

    /* renamed from: a */
    final boolean f33697a;

    /* renamed from: b */
    final Random f33698b;

    /* renamed from: c */
    final BufferedSink f33699c;

    /* renamed from: d */
    final C6525c f33700d;

    /* renamed from: e */
    boolean f33701e;

    /* renamed from: f */
    final C6525c f33702f = new C6525c();

    /* renamed from: g */
    final C6502a f33703g = new C6502a();

    /* renamed from: h */
    boolean f33704h;

    /* renamed from: i */
    private final byte[] f33705i;

    /* renamed from: j */
    private final C6525c.C6528a f33706j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebSocketWriter(boolean z, BufferedSink dVar, Random random) {
        if (dVar == null) {
            throw new NullPointerException("sink == null");
        } else if (random != null) {
            this.f33697a = z;
            this.f33699c = dVar;
            this.f33700d = dVar.mo653c();
            this.f33698b = random;
            C6525c.C6528a aVar = null;
            this.f33705i = z ? new byte[4] : null;
            this.f33706j = z ? new C6525c.C6528a() : aVar;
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
            C6525c cVar = new C6525c();
            cVar.mo678l(i);
            if (byteString != null) {
                cVar.mo682g(byteString);
            }
            byteString2 = cVar.mo635s();
        }
        try {
            m1194b(8, byteString2);
        } finally {
            this.f33701e = true;
        }
    }

    /* renamed from: b */
    private void m1194b(int i, ByteString byteString) throws IOException {
        if (!this.f33701e) {
            int size = byteString.size();
            if (size <= 125) {
                this.f33700d.mo677m(i | 128);
                if (this.f33697a) {
                    this.f33700d.mo677m(size | 128);
                    this.f33698b.nextBytes(this.f33705i);
                    this.f33700d.mo684d(this.f33705i);
                    if (size > 0) {
                        long b = this.f33700d.m777b();
                        this.f33700d.mo682g(byteString);
                        this.f33700d.m774b(this.f33706j);
                        this.f33706j.m749a(b);
                        WebSocketProtocol.m1211a(this.f33706j, this.f33705i);
                        this.f33706j.close();
                    }
                } else {
                    this.f33700d.mo677m(size);
                    this.f33700d.mo682g(byteString);
                }
                this.f33699c.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Sink m1198a(int i, long j) {
        if (!this.f33704h) {
            this.f33704h = true;
            C6502a aVar = this.f33703g;
            aVar.f33707a = i;
            aVar.f33708b = j;
            aVar.f33709c = true;
            aVar.f33710d = false;
            return aVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    /* renamed from: a */
    void m1197a(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.f33701e) {
            int i2 = 0;
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.f33700d.mo677m(i);
            if (this.f33697a) {
                i2 = 128;
            }
            if (j <= 125) {
                this.f33700d.mo677m(((int) j) | i2);
            } else if (j <= 65535) {
                this.f33700d.mo677m(i2 | 126);
                this.f33700d.mo678l((int) j);
            } else {
                this.f33700d.mo677m(i2 | C6359n.f32699c);
                this.f33700d.mo672q(j);
            }
            if (this.f33697a) {
                this.f33698b.nextBytes(this.f33705i);
                this.f33700d.mo684d(this.f33705i);
                if (j > 0) {
                    long b = this.f33700d.m777b();
                    this.f33700d.mo615a_(this.f33702f, j);
                    this.f33700d.m774b(this.f33706j);
                    this.f33706j.m749a(b);
                    WebSocketProtocol.m1211a(this.f33706j, this.f33705i);
                    this.f33706j.close();
                }
            } else {
                this.f33700d.mo615a_(this.f33702f, j);
            }
            this.f33699c.mo683f();
            return;
        }
        throw new IOException("closed");
    }

    /* compiled from: WebSocketWriter.java */
    /* renamed from: okhttp3.internal.i.d$a */
    /* loaded from: classes2.dex */
    final class C6502a implements Sink {

        /* renamed from: a */
        int f33707a;

        /* renamed from: b */
        long f33708b;

        /* renamed from: c */
        boolean f33709c;

        /* renamed from: d */
        boolean f33710d;

        C6502a() {
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C6525c cVar, long j) throws IOException {
            if (!this.f33710d) {
                WebSocketWriter.this.f33702f.mo615a_(cVar, j);
                boolean z = this.f33709c && this.f33708b != -1 && WebSocketWriter.this.f33702f.m777b() > this.f33708b - 8192;
                long i = WebSocketWriter.this.f33702f.m758i();
                if (i > 0 && !z) {
                    WebSocketWriter.this.m1197a(this.f33707a, i, this.f33709c, false);
                    this.f33709c = false;
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f33710d) {
                WebSocketWriter dVar = WebSocketWriter.this;
                dVar.m1197a(this.f33707a, dVar.f33702f.m777b(), this.f33709c, false);
                this.f33709c = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C6540y mo616a() {
            return WebSocketWriter.this.f33699c.mo616a();
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f33710d) {
                WebSocketWriter dVar = WebSocketWriter.this;
                dVar.m1197a(this.f33707a, dVar.f33702f.m777b(), this.f33709c, true);
                this.f33710d = true;
                WebSocketWriter.this.f33704h = false;
                return;
            }
            throw new IOException("closed");
        }
    }
}
