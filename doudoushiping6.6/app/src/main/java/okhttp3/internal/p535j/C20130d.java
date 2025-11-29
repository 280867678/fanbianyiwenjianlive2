package okhttp3.internal.p535j;

import java.io.IOException;
import java.util.Random;
import okio.AbstractC20177d;
import okio.AbstractC20203v;
import okio.ByteString;
import okio.C20173c;
import okio.C20205x;

/* renamed from: okhttp3.internal.j.d */
/* loaded from: classes.dex */
final class C20130d {

    /* renamed from: a */
    final boolean f62164a;

    /* renamed from: b */
    final Random f62165b;

    /* renamed from: c */
    final AbstractC20177d f62166c;

    /* renamed from: d */
    final C20173c f62167d;

    /* renamed from: e */
    boolean f62168e;

    /* renamed from: f */
    final C20173c f62169f = new C20173c();

    /* renamed from: g */
    final C20131a f62170g = new C20131a();

    /* renamed from: h */
    boolean f62171h;

    /* renamed from: i */
    private final byte[] f62172i;

    /* renamed from: j */
    private final C20173c.C20176a f62173j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20130d(boolean z, AbstractC20177d dVar, Random random) {
        if (dVar == null) {
            throw new NullPointerException("sink == null");
        } else if (random != null) {
            this.f62164a = z;
            this.f62166c = dVar;
            this.f62167d = dVar.mo7351b();
            this.f62165b = random;
            C20173c.C20176a aVar = null;
            this.f62172i = z ? new byte[4] : null;
            this.f62173j = z ? new C20173c.C20176a() : aVar;
        } else {
            throw new NullPointerException("random == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7885a(ByteString byteString) throws IOException {
        m7884b(9, byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m7883b(ByteString byteString) throws IOException {
        m7884b(10, byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7886a(int i, ByteString byteString) throws IOException {
        ByteString byteString2 = ByteString.EMPTY;
        if (!(i == 0 && byteString == null)) {
            if (i != 0) {
                C20127b.m7900b(i);
            }
            C20173c cVar = new C20173c();
            cVar.mo7372l(i);
            if (byteString != null) {
                cVar.mo7376g(byteString);
            }
            byteString2 = cVar.mo7329r();
        }
        try {
            m7884b(8, byteString2);
        } finally {
            this.f62168e = true;
        }
    }

    /* renamed from: b */
    private void m7884b(int i, ByteString byteString) throws IOException {
        if (!this.f62168e) {
            int size = byteString.size();
            if (size <= 125) {
                this.f62167d.mo7371m(i | 128);
                if (this.f62164a) {
                    this.f62167d.mo7371m(size | 128);
                    this.f62165b.nextBytes(this.f62172i);
                    this.f62167d.mo7378d(this.f62172i);
                    if (size > 0) {
                        long a = this.f62167d.m7488a();
                        this.f62167d.mo7376g(byteString);
                        this.f62167d.m7468b(this.f62173j);
                        this.f62173j.m7442a(a);
                        C20127b.m7901a(this.f62173j, this.f62172i);
                        this.f62173j.close();
                    }
                } else {
                    this.f62167d.mo7371m(size);
                    this.f62167d.mo7376g(byteString);
                }
                this.f62166c.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC20203v m7888a(int i, long j) {
        if (!this.f62171h) {
            this.f62171h = true;
            C20131a aVar = this.f62170g;
            aVar.f62174a = i;
            aVar.f62175b = j;
            aVar.f62176c = true;
            aVar.f62177d = false;
            return aVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    /* renamed from: a */
    void m7887a(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.f62168e) {
            int i2 = 0;
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.f62167d.mo7371m(i);
            if (this.f62164a) {
                i2 = 128;
            }
            if (j <= 125) {
                this.f62167d.mo7371m(((int) j) | i2);
            } else if (j <= 65535) {
                this.f62167d.mo7371m(i2 | 126);
                this.f62167d.mo7372l((int) j);
            } else {
                this.f62167d.mo7371m(i2 | 127);
                this.f62167d.mo7366q(j);
            }
            if (this.f62164a) {
                this.f62165b.nextBytes(this.f62172i);
                this.f62167d.mo7378d(this.f62172i);
                if (j > 0) {
                    long a = this.f62167d.m7488a();
                    this.f62167d.write(this.f62169f, j);
                    this.f62167d.m7468b(this.f62173j);
                    this.f62173j.m7442a(a);
                    C20127b.m7901a(this.f62173j, this.f62172i);
                    this.f62173j.close();
                }
            } else {
                this.f62167d.write(this.f62169f, j);
            }
            this.f62166c.mo7377e();
            return;
        }
        throw new IOException("closed");
    }

    /* renamed from: okhttp3.internal.j.d$a */
    /* loaded from: classes.dex */
    final class C20131a implements AbstractC20203v {

        /* renamed from: a */
        int f62174a;

        /* renamed from: b */
        long f62175b;

        /* renamed from: c */
        boolean f62176c;

        /* renamed from: d */
        boolean f62177d;

        C20131a() {
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            if (!this.f62177d) {
                C20130d.this.f62169f.write(cVar, j);
                boolean z = this.f62176c && this.f62175b != -1 && C20130d.this.f62169f.m7488a() > this.f62175b - 8192;
                long h = C20130d.this.f62169f.m7453h();
                if (h > 0 && !z) {
                    C20130d.this.m7887a(this.f62174a, h, this.f62176c, false);
                    this.f62176c = false;
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.AbstractC20203v, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f62177d) {
                C20130d dVar = C20130d.this;
                dVar.m7887a(this.f62174a, dVar.f62169f.m7488a(), this.f62176c, false);
                this.f62176c = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return C20130d.this.f62166c.timeout();
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f62177d) {
                C20130d dVar = C20130d.this;
                dVar.m7887a(this.f62174a, dVar.f62169f.m7488a(), this.f62176c, true);
                this.f62177d = true;
                C20130d.this.f62171h = false;
                return;
            }
            throw new IOException("closed");
        }
    }
}
