package okio;

import java.io.IOException;

/* renamed from: okio.q */
/* loaded from: classes2.dex */
public final class Pipe {

    /* renamed from: a */
    final long f33975a;

    /* renamed from: c */
    boolean f33977c;

    /* renamed from: d */
    boolean f33978d;

    /* renamed from: b */
    final C6525c f33976b = new C6525c();

    /* renamed from: e */
    private final Sink f33979e = new C6534a();

    /* renamed from: f */
    private final AbstractC6539x f33980f = new C6535b();

    public Pipe(long j) {
        if (j >= 1) {
            this.f33975a = j;
            return;
        }
        throw new IllegalArgumentException("maxBufferSize < 1: " + j);
    }

    /* renamed from: a */
    public final AbstractC6539x m695a() {
        return this.f33980f;
    }

    /* renamed from: b */
    public final Sink m694b() {
        return this.f33979e;
    }

    /* compiled from: Pipe.java */
    /* renamed from: okio.q$a */
    /* loaded from: classes2.dex */
    final class C6534a implements Sink {

        /* renamed from: a */
        final C6540y f33981a = new C6540y();

        C6534a() {
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C6525c cVar, long j) throws IOException {
            synchronized (Pipe.this.f33976b) {
                if (!Pipe.this.f33977c) {
                    while (j > 0) {
                        if (!Pipe.this.f33978d) {
                            long b = Pipe.this.f33975a - Pipe.this.f33976b.m777b();
                            if (b == 0) {
                                this.f33981a.m612a(Pipe.this.f33976b);
                            } else {
                                long min = Math.min(b, j);
                                Pipe.this.f33976b.mo615a_(cVar, min);
                                j -= min;
                                Pipe.this.f33976b.notifyAll();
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

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            synchronized (Pipe.this.f33976b) {
                if (Pipe.this.f33977c) {
                    throw new IllegalStateException("closed");
                } else if (Pipe.this.f33978d && Pipe.this.f33976b.m777b() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Pipe.this.f33976b) {
                if (!Pipe.this.f33977c) {
                    if (Pipe.this.f33978d && Pipe.this.f33976b.m777b() > 0) {
                        throw new IOException("source is closed");
                    }
                    Pipe.this.f33977c = true;
                    Pipe.this.f33976b.notifyAll();
                }
            }
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C6540y mo616a() {
            return this.f33981a;
        }
    }

    /* compiled from: Pipe.java */
    /* renamed from: okio.q$b */
    /* loaded from: classes2.dex */
    final class C6535b implements AbstractC6539x {

        /* renamed from: a */
        final C6540y f33983a = new C6540y();

        C6535b() {
        }

        @Override // okio.AbstractC6539x
        /* renamed from: a */
        public long mo613a(C6525c cVar, long j) throws IOException {
            synchronized (Pipe.this.f33976b) {
                if (!Pipe.this.f33978d) {
                    while (Pipe.this.f33976b.m777b() == 0) {
                        if (Pipe.this.f33977c) {
                            return -1L;
                        }
                        this.f33983a.m612a(Pipe.this.f33976b);
                    }
                    long a = Pipe.this.f33976b.mo613a(cVar, j);
                    Pipe.this.f33976b.notifyAll();
                    return a;
                }
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Pipe.this.f33976b) {
                Pipe.this.f33978d = true;
                Pipe.this.f33976b.notifyAll();
            }
        }

        @Override // okio.AbstractC6539x
        /* renamed from: a */
        public C6540y mo614a() {
            return this.f33983a;
        }
    }
}
