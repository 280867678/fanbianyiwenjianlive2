package okio;

import java.io.IOException;

/* compiled from: Pipe.java */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    final long f10579a;

    /* renamed from: c  reason: collision with root package name */
    boolean f10581c;

    /* renamed from: d  reason: collision with root package name */
    boolean f10582d;

    /* renamed from: b  reason: collision with root package name */
    final c f10580b = new c();
    private final w e = new a();
    private final x f = new b();

    /* compiled from: Pipe.java */
    /* loaded from: classes2.dex */
    final class a implements w {
        final y o0 = new y();

        a() {
        }

        @Override // okio.w
        public y a() {
            return this.o0;
        }

        @Override // okio.w
        public void b(c cVar, long j) throws IOException {
            synchronized (q.this.f10580b) {
                if (!q.this.f10581c) {
                    while (j > 0) {
                        if (!q.this.f10582d) {
                            long H = q.this.f10579a - q.this.f10580b.H();
                            if (H == 0) {
                                this.o0.a(q.this.f10580b);
                            } else {
                                long min = Math.min(H, j);
                                q.this.f10580b.b(cVar, min);
                                j -= min;
                                q.this.f10580b.notifyAll();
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

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (q.this.f10580b) {
                if (!q.this.f10581c) {
                    if (q.this.f10582d && q.this.f10580b.H() > 0) {
                        throw new IOException("source is closed");
                    }
                    q.this.f10581c = true;
                    q.this.f10580b.notifyAll();
                }
            }
        }

        @Override // okio.w, java.io.Flushable
        public void flush() throws IOException {
            synchronized (q.this.f10580b) {
                if (q.this.f10581c) {
                    throw new IllegalStateException("closed");
                } else if (q.this.f10582d && q.this.f10580b.H() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }
    }

    /* compiled from: Pipe.java */
    /* loaded from: classes2.dex */
    final class b implements x {
        final y o0 = new y();

        b() {
        }

        @Override // okio.x
        public y a() {
            return this.o0;
        }

        @Override // okio.x
        public long c(c cVar, long j) throws IOException {
            synchronized (q.this.f10580b) {
                if (!q.this.f10582d) {
                    while (q.this.f10580b.H() == 0) {
                        if (q.this.f10581c) {
                            return -1L;
                        }
                        this.o0.a(q.this.f10580b);
                    }
                    long c2 = q.this.f10580b.c(cVar, j);
                    q.this.f10580b.notifyAll();
                    return c2;
                }
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (q.this.f10580b) {
                q.this.f10582d = true;
                q.this.f10580b.notifyAll();
            }
        }
    }

    public q(long j) {
        if (j >= 1) {
            this.f10579a = j;
            return;
        }
        throw new IllegalArgumentException("maxBufferSize < 1: " + j);
    }

    public final w a() {
        return this.e;
    }

    public final x b() {
        return this.f;
    }
}
