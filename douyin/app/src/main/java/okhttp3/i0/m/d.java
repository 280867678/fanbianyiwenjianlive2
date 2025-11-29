package okhttp3.i0.m;

import java.io.IOException;
import java.util.Random;
import kotlinx.coroutines.scheduling.m;
import okio.ByteString;
import okio.c;
import okio.w;
import okio.y;

/* compiled from: WebSocketWriter.java */
/* loaded from: classes2.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    final boolean f10438a;

    /* renamed from: b  reason: collision with root package name */
    final Random f10439b;

    /* renamed from: c  reason: collision with root package name */
    final okio.d f10440c;

    /* renamed from: d  reason: collision with root package name */
    final c f10441d;
    boolean e;
    final c f = new c();
    final a g = new a();
    boolean h;
    private final byte[] i;
    private final c.C0397c j;

    /* compiled from: WebSocketWriter.java */
    /* loaded from: classes2.dex */
    final class a implements w {
        int o0;
        long p0;
        boolean q0;
        boolean r0;

        a() {
        }

        @Override // okio.w
        public y a() {
            return d.this.f10440c.a();
        }

        @Override // okio.w
        public void b(c cVar, long j) throws IOException {
            if (!this.r0) {
                d.this.f.b(cVar, j);
                boolean z = this.q0 && this.p0 != -1 && d.this.f.H() > this.p0 - 8192;
                long z2 = d.this.f.z();
                if (z2 > 0 && !z) {
                    d.this.a(this.o0, z2, this.q0, false);
                    this.q0 = false;
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.r0) {
                d dVar = d.this;
                dVar.a(this.o0, dVar.f.H(), this.q0, true);
                this.r0 = true;
                d.this.h = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.w, java.io.Flushable
        public void flush() throws IOException {
            if (!this.r0) {
                d dVar = d.this;
                dVar.a(this.o0, dVar.f.H(), this.q0, false);
                this.q0 = false;
                return;
            }
            throw new IOException("closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(boolean z, okio.d dVar, Random random) {
        if (dVar == null) {
            throw new NullPointerException("sink == null");
        } else if (random != null) {
            this.f10438a = z;
            this.f10440c = dVar;
            this.f10441d = dVar.c();
            this.f10439b = random;
            c.C0397c cVar = null;
            this.i = z ? new byte[4] : null;
            this.j = z ? new c.C0397c() : cVar;
        } else {
            throw new NullPointerException("random == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ByteString byteString) throws IOException {
        b(9, byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ByteString byteString) throws IOException {
        b(10, byteString);
    }

    private void b(int i, ByteString byteString) throws IOException {
        if (!this.e) {
            int size = byteString.size();
            if (size <= 125) {
                this.f10441d.writeByte(i | 128);
                if (this.f10438a) {
                    this.f10441d.writeByte(size | 128);
                    this.f10439b.nextBytes(this.i);
                    this.f10441d.write(this.i);
                    if (size > 0) {
                        long H = this.f10441d.H();
                        this.f10441d.a(byteString);
                        this.f10441d.a(this.j);
                        this.j.n(H);
                        b.a(this.j, this.i);
                        this.j.close();
                    }
                } else {
                    this.f10441d.writeByte(size);
                    this.f10441d.a(byteString);
                }
                this.f10440c.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, ByteString byteString) throws IOException {
        ByteString byteString2 = ByteString.EMPTY;
        if (!(i == 0 && byteString == null)) {
            if (i != 0) {
                b.b(i);
            }
            c cVar = new c();
            cVar.writeShort(i);
            if (byteString != null) {
                cVar.a(byteString);
            }
            byteString2 = cVar.l();
        }
        try {
            b(8, byteString2);
        } finally {
            this.e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w a(int i, long j) {
        if (!this.h) {
            this.h = true;
            a aVar = this.g;
            aVar.o0 = i;
            aVar.p0 = j;
            aVar.q0 = true;
            aVar.r0 = false;
            return aVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    void a(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.e) {
            int i2 = 0;
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.f10441d.writeByte(i);
            if (this.f10438a) {
                i2 = 128;
            }
            if (j <= 125) {
                this.f10441d.writeByte(((int) j) | i2);
            } else if (j <= 65535) {
                this.f10441d.writeByte(i2 | 126);
                this.f10441d.writeShort((int) j);
            } else {
                this.f10441d.writeByte(i2 | m.f10251c);
                this.f10441d.writeLong(j);
            }
            if (this.f10438a) {
                this.f10439b.nextBytes(this.i);
                this.f10441d.write(this.i);
                if (j > 0) {
                    long H = this.f10441d.H();
                    this.f10441d.b(this.f, j);
                    this.f10441d.a(this.j);
                    this.j.n(H);
                    b.a(this.j, this.i);
                    this.j.close();
                }
            } else {
                this.f10441d.b(this.f, j);
            }
            this.f10440c.d();
            return;
        }
        throw new IOException("closed");
    }
}
