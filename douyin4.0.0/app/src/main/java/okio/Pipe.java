package okio;

import java.io.IOException;

/* renamed from: okio.q */
/* loaded from: classes2.dex */
public final class Pipe {

    /* renamed from: a */
    final long f37493a;

    /* renamed from: c */
    boolean f37495c;

    /* renamed from: d */
    boolean f37496d;

    /* renamed from: b */
    final C7593c f37494b = new C7593c();

    /* renamed from: e */
    private final Sink f37497e = new C7602a();

    /* renamed from: f */
    private final AbstractC7607x f37498f = new C7603b();

    public Pipe(long j) {
        if (j >= 1) {
            this.f37493a = j;
            return;
        }
        throw new IllegalArgumentException("maxBufferSize < 1: " + j);
    }

    /* renamed from: a */
    public final AbstractC7607x m695a() {
        return this.f37498f;
    }

    /* renamed from: b */
    public final Sink m694b() {
        return this.f37497e;
    }

    /* compiled from: Pipe.java */
    /* renamed from: okio.q$a */
    /* loaded from: classes2.dex */
    final class C7602a implements Sink {

        /* renamed from: a */
        final C7608y f37499a = new C7608y();

        C7602a() {
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C7593c cVar, long j) throws IOException {
            synchronized (Pipe.this.f37494b) {
                if (!Pipe.this.f37495c) {
                    while (j > 0) {
                        if (!Pipe.this.f37496d) {
                            long b = Pipe.this.f37493a - Pipe.this.f37494b.m777b();
                            if (b == 0) {
                                this.f37499a.m612a(Pipe.this.f37494b);
                            } else {
                                long min = Math.min(b, j);
                                Pipe.this.f37494b.mo615a_(cVar, min);
                                j -= min;
                                Pipe.this.f37494b.notifyAll();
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
            synchronized (Pipe.this.f37494b) {
                if (Pipe.this.f37495c) {
                    throw new IllegalStateException("closed");
                } else if (Pipe.this.f37496d && Pipe.this.f37494b.m777b() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Pipe.this.f37494b) {
                if (!Pipe.this.f37495c) {
                    if (Pipe.this.f37496d && Pipe.this.f37494b.m777b() > 0) {
                        throw new IOException("source is closed");
                    }
                    Pipe.this.f37495c = true;
                    Pipe.this.f37494b.notifyAll();
                }
            }
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C7608y mo616a() {
            return this.f37499a;
        }
    }

    /* compiled from: Pipe.java */
    /* renamed from: okio.q$b */
    /* loaded from: classes2.dex */
    final class C7603b implements AbstractC7607x {

        /* renamed from: a */
        final C7608y f37501a = new C7608y();

        C7603b() {
        }

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(C7593c cVar, long j) throws IOException {
            synchronized (Pipe.this.f37494b) {
                if (!Pipe.this.f37496d) {
                    while (Pipe.this.f37494b.m777b() == 0) {
                        if (Pipe.this.f37495c) {
                            return -1L;
                        }
                        this.f37501a.m612a(Pipe.this.f37494b);
                    }
                    long a = Pipe.this.f37494b.mo613a(cVar, j);
                    Pipe.this.f37494b.notifyAll();
                    return a;
                }
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Pipe.this.f37494b) {
                Pipe.this.f37496d = true;
                Pipe.this.f37494b.notifyAll();
            }
        }

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public C7608y mo614a() {
            return this.f37501a;
        }
    }
}
