package okio;

import java.io.IOException;

/* renamed from: okio.q */
/* loaded from: classes.dex */
public final class C20194q {

    /* renamed from: a */
    final long f62442a;

    /* renamed from: c */
    boolean f62444c;

    /* renamed from: d */
    boolean f62445d;

    /* renamed from: b */
    final C20173c f62443b = new C20173c();

    /* renamed from: e */
    private final AbstractC20203v f62446e = new C20195a();

    /* renamed from: f */
    private final AbstractC20204w f62447f = new C20196b();

    public C20194q(long j) {
        if (j >= 1) {
            this.f62442a = j;
            return;
        }
        throw new IllegalArgumentException("maxBufferSize < 1: " + j);
    }

    /* renamed from: a */
    public final AbstractC20204w m7389a() {
        return this.f62447f;
    }

    /* renamed from: b */
    public final AbstractC20203v m7388b() {
        return this.f62446e;
    }

    /* renamed from: okio.q$a */
    /* loaded from: classes.dex */
    final class C20195a implements AbstractC20203v {

        /* renamed from: a */
        final C20205x f62448a = new C20205x();

        C20195a() {
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            synchronized (C20194q.this.f62443b) {
                if (!C20194q.this.f62444c) {
                    while (j > 0) {
                        if (!C20194q.this.f62445d) {
                            long a = C20194q.this.f62442a - C20194q.this.f62443b.m7488a();
                            if (a == 0) {
                                this.f62448a.m7311a(C20194q.this.f62443b);
                            } else {
                                long min = Math.min(a, j);
                                C20194q.this.f62443b.write(cVar, min);
                                j -= min;
                                C20194q.this.f62443b.notifyAll();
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

        @Override // okio.AbstractC20203v, java.io.Flushable
        public void flush() throws IOException {
            synchronized (C20194q.this.f62443b) {
                if (C20194q.this.f62444c) {
                    throw new IllegalStateException("closed");
                } else if (C20194q.this.f62445d && C20194q.this.f62443b.m7488a() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (C20194q.this.f62443b) {
                if (!C20194q.this.f62444c) {
                    if (C20194q.this.f62445d && C20194q.this.f62443b.m7488a() > 0) {
                        throw new IOException("source is closed");
                    }
                    C20194q.this.f62444c = true;
                    C20194q.this.f62443b.notifyAll();
                }
            }
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return this.f62448a;
        }
    }

    /* renamed from: okio.q$b */
    /* loaded from: classes.dex */
    final class C20196b implements AbstractC20204w {

        /* renamed from: a */
        final C20205x f62450a = new C20205x();

        C20196b() {
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            synchronized (C20194q.this.f62443b) {
                if (!C20194q.this.f62445d) {
                    while (C20194q.this.f62443b.m7488a() == 0) {
                        if (C20194q.this.f62444c) {
                            return -1L;
                        }
                        this.f62450a.m7311a(C20194q.this.f62443b);
                    }
                    long b = C20194q.this.f62443b.mo345b(cVar, j);
                    C20194q.this.f62443b.notifyAll();
                    return b;
                }
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (C20194q.this.f62443b) {
                C20194q.this.f62445d = true;
                C20194q.this.f62443b.notifyAll();
            }
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return this.f62450a;
        }
    }
}
