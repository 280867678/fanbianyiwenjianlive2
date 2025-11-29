package g.k0.p;

import e.a.a.c.b;
import h.c;
import h.f;
import h.x;
import h.z;
import java.io.IOException;
import java.util.Random;

/* compiled from: WebSocketWriter.java */
/* loaded from: classes.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    final boolean f12323a;

    /* renamed from: b  reason: collision with root package name */
    final Random f12324b;

    /* renamed from: c  reason: collision with root package name */
    final h.d f12325c;

    /* renamed from: d  reason: collision with root package name */
    final c f12326d;

    /* renamed from: e  reason: collision with root package name */
    boolean f12327e;

    /* renamed from: f  reason: collision with root package name */
    final c f12328f = new c();

    /* renamed from: g  reason: collision with root package name */
    final a f12329g = new a();

    /* renamed from: h  reason: collision with root package name */
    boolean f12330h;

    /* renamed from: i  reason: collision with root package name */
    private final byte[] f12331i;

    /* renamed from: j  reason: collision with root package name */
    private final c.C0340c f12332j;

    /* compiled from: WebSocketWriter.java */
    /* loaded from: classes.dex */
    final class a implements x {

        /* renamed from: a  reason: collision with root package name */
        int f12333a;

        /* renamed from: b  reason: collision with root package name */
        long f12334b;

        /* renamed from: c  reason: collision with root package name */
        boolean f12335c;

        /* renamed from: d  reason: collision with root package name */
        boolean f12336d;

        a() {
        }

        @Override // h.x
        public z U() {
            return d.this.f12325c.U();
        }

        @Override // h.x
        public void b(c cVar, long j2) throws IOException {
            if (!this.f12336d) {
                d.this.f12328f.b(cVar, j2);
                boolean z = this.f12335c && this.f12334b != -1 && d.this.f12328f.A() > this.f12334b - 8192;
                long s = d.this.f12328f.s();
                if (s > 0 && !z) {
                    d.this.a(this.f12333a, s, this.f12335c, false);
                    this.f12335c = false;
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f12336d) {
                d dVar = d.this;
                dVar.a(this.f12333a, dVar.f12328f.A(), this.f12335c, true);
                this.f12336d = true;
                d.this.f12330h = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // h.x, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f12336d) {
                d dVar = d.this;
                dVar.a(this.f12333a, dVar.f12328f.A(), this.f12335c, false);
                this.f12335c = false;
                return;
            }
            throw new IOException("closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(boolean z, h.d dVar, Random random) {
        if (dVar == null) {
            throw new NullPointerException("sink == null");
        } else if (random != null) {
            this.f12323a = z;
            this.f12325c = dVar;
            this.f12326d = dVar.a();
            this.f12324b = random;
            c.C0340c cVar = null;
            this.f12331i = z ? new byte[4] : null;
            this.f12332j = z ? new c.C0340c() : cVar;
        } else {
            throw new NullPointerException("random == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(f fVar) throws IOException {
        b(9, fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(f fVar) throws IOException {
        b(10, fVar);
    }

    private void b(int i2, f fVar) throws IOException {
        if (!this.f12327e) {
            int j2 = fVar.j();
            if (j2 <= 125) {
                this.f12326d.writeByte(i2 | b.FILTER_TYPE_DUPLICATE_MERGE);
                if (this.f12323a) {
                    this.f12326d.writeByte(j2 | b.FILTER_TYPE_DUPLICATE_MERGE);
                    this.f12324b.nextBytes(this.f12331i);
                    this.f12326d.write(this.f12331i);
                    if (j2 > 0) {
                        long A = this.f12326d.A();
                        this.f12326d.a(fVar);
                        this.f12326d.a(this.f12332j);
                        this.f12332j.k(A);
                        b.a(this.f12332j, this.f12331i);
                        this.f12332j.close();
                    }
                } else {
                    this.f12326d.writeByte(j2);
                    this.f12326d.a(fVar);
                }
                this.f12325c.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, f fVar) throws IOException {
        f fVar2 = f.EMPTY;
        if (!(i2 == 0 && fVar == null)) {
            if (i2 != 0) {
                b.b(i2);
            }
            c cVar = new c();
            cVar.writeShort(i2);
            if (fVar != null) {
                cVar.a(fVar);
            }
            fVar2 = cVar.j();
        }
        try {
            b(8, fVar2);
        } finally {
            this.f12327e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x a(int i2, long j2) {
        if (!this.f12330h) {
            this.f12330h = true;
            a aVar = this.f12329g;
            aVar.f12333a = i2;
            aVar.f12334b = j2;
            aVar.f12335c = true;
            aVar.f12336d = false;
            return aVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    void a(int i2, long j2, boolean z, boolean z2) throws IOException {
        if (!this.f12327e) {
            int i3 = 0;
            if (!z) {
                i2 = 0;
            }
            if (z2) {
                i2 |= b.FILTER_TYPE_DUPLICATE_MERGE;
            }
            this.f12326d.writeByte(i2);
            if (this.f12323a) {
                i3 = b.FILTER_TYPE_DUPLICATE_MERGE;
            }
            if (j2 <= 125) {
                this.f12326d.writeByte(((int) j2) | i3);
            } else if (j2 <= 65535) {
                this.f12326d.writeByte(i3 | 126);
                this.f12326d.writeShort((int) j2);
            } else {
                this.f12326d.writeByte(i3 | 127);
                this.f12326d.writeLong(j2);
            }
            if (this.f12323a) {
                this.f12324b.nextBytes(this.f12331i);
                this.f12326d.write(this.f12331i);
                if (j2 > 0) {
                    long A = this.f12326d.A();
                    this.f12326d.b(this.f12328f, j2);
                    this.f12326d.a(this.f12332j);
                    this.f12332j.k(A);
                    b.a(this.f12332j, this.f12331i);
                    this.f12332j.close();
                }
            } else {
                this.f12326d.b(this.f12328f, j2);
            }
            this.f12325c.b();
            return;
        }
        throw new IOException("closed");
    }
}
