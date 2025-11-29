package h;

import java.io.IOException;

/* compiled from: Pipe.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    final long f12521a;

    /* renamed from: c  reason: collision with root package name */
    boolean f12523c;

    /* renamed from: d  reason: collision with root package name */
    boolean f12524d;

    /* renamed from: b  reason: collision with root package name */
    final c f12522b = new c();

    /* renamed from: e  reason: collision with root package name */
    private final x f12525e = new a();

    /* renamed from: f  reason: collision with root package name */
    private final y f12526f = new b();

    /* compiled from: Pipe.java */
    /* loaded from: classes.dex */
    final class a implements x {

        /* renamed from: a  reason: collision with root package name */
        final z f12527a = new z();

        a() {
        }

        @Override // h.x
        public z U() {
            return this.f12527a;
        }

        @Override // h.x
        public void b(c cVar, long j2) throws IOException {
            synchronized (r.this.f12522b) {
                if (!r.this.f12523c) {
                    while (j2 > 0) {
                        if (!r.this.f12524d) {
                            long A = r.this.f12521a - r.this.f12522b.A();
                            if (A == 0) {
                                this.f12527a.a(r.this.f12522b);
                            } else {
                                long min = Math.min(A, j2);
                                r.this.f12522b.b(cVar, min);
                                j2 -= min;
                                r.this.f12522b.notifyAll();
                            }
                        } else {
                            throw new IOException("source is closed");
                        }
                    }
                } else {
                    throw new IllegalStateException("closed");
                }
            }
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (r.this.f12522b) {
                if (!r.this.f12523c) {
                    if (r.this.f12524d && r.this.f12522b.A() > 0) {
                        throw new IOException("source is closed");
                    }
                    r.this.f12523c = true;
                    r.this.f12522b.notifyAll();
                }
            }
        }

        @Override // h.x, java.io.Flushable
        public void flush() throws IOException {
            synchronized (r.this.f12522b) {
                if (r.this.f12523c) {
                    throw new IllegalStateException("closed");
                } else if (r.this.f12524d && r.this.f12522b.A() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }
    }

    /* compiled from: Pipe.java */
    /* loaded from: classes.dex */
    final class b implements y {

        /* renamed from: a  reason: collision with root package name */
        final z f12529a = new z();

        b() {
        }

        @Override // h.y
        public z U() {
            return this.f12529a;
        }

        @Override // h.y
        public long c(c cVar, long j2) throws IOException {
            synchronized (r.this.f12522b) {
                if (!r.this.f12524d) {
                    while (r.this.f12522b.A() == 0) {
                        if (r.this.f12523c) {
                            return -1L;
                        }
                        this.f12529a.a(r.this.f12522b);
                    }
                    long c2 = r.this.f12522b.c(cVar, j2);
                    r.this.f12522b.notifyAll();
                    return c2;
                }
                throw new IllegalStateException("closed");
            }
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (r.this.f12522b) {
                r.this.f12524d = true;
                r.this.f12522b.notifyAll();
            }
        }
    }

    public r(long j2) {
        if (j2 >= 1) {
            this.f12521a = j2;
            return;
        }
        throw new IllegalArgumentException("maxBufferSize < 1: " + j2);
    }

    public final x a() {
        return this.f12525e;
    }

    public final y b() {
        return this.f12526f;
    }
}
