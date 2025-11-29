package okio;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class Pipe {

    /* renamed from: a */
    public final long f42226a;

    /* renamed from: b */
    public final Buffer f42227b;

    /* renamed from: c */
    public boolean f42228c;

    /* renamed from: d */
    public boolean f42229d;

    /* renamed from: e */
    public Sink f42230e;

    /* loaded from: classes3.dex */
    final class PipeSink implements Sink {

        /* renamed from: a */
        public final PushableTimeout f42231a;
        public final /* synthetic */ Pipe this$0;

        @Override // okio.Sink
        /* renamed from: b */
        public void mo2430b(Buffer buffer, long j) throws IOException {
            Sink sink;
            synchronized (this.this$0.f42227b) {
                if (!this.this$0.f42228c) {
                    while (true) {
                        if (j <= 0) {
                            sink = null;
                            break;
                        } else if (this.this$0.f42230e != null) {
                            sink = this.this$0.f42230e;
                            break;
                        } else if (!this.this$0.f42229d) {
                            long size = this.this$0.f42226a - this.this$0.f42227b.size();
                            if (size == 0) {
                                this.f42231a.m2425a(this.this$0.f42227b);
                            } else {
                                long min = Math.min(size, j);
                                this.this$0.f42227b.mo2430b(buffer, min);
                                j -= min;
                                this.this$0.f42227b.notifyAll();
                            }
                        } else {
                            throw new IOException("source is closed");
                        }
                    }
                } else {
                    throw new IllegalStateException("closed");
                }
            }
            if (sink != null) {
                this.f42231a.m2487a(sink.mo2429l());
                try {
                    sink.mo2430b(buffer, j);
                } finally {
                    this.f42231a.m2486g();
                }
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Sink sink;
            synchronized (this.this$0.f42227b) {
                if (!this.this$0.f42228c) {
                    if (this.this$0.f42230e != null) {
                        sink = this.this$0.f42230e;
                    } else {
                        if (this.this$0.f42229d && this.this$0.f42227b.size() > 0) {
                            throw new IOException("source is closed");
                        }
                        this.this$0.f42228c = true;
                        this.this$0.f42227b.notifyAll();
                        sink = null;
                    }
                    if (sink != null) {
                        this.f42231a.m2487a(sink.mo2429l());
                        try {
                            sink.close();
                        } finally {
                            this.f42231a.m2486g();
                        }
                    }
                }
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            Sink sink;
            synchronized (this.this$0.f42227b) {
                if (this.this$0.f42228c) {
                    throw new IllegalStateException("closed");
                } else if (this.this$0.f42230e != null) {
                    sink = this.this$0.f42230e;
                } else {
                    if (this.this$0.f42229d && this.this$0.f42227b.size() > 0) {
                        throw new IOException("source is closed");
                    }
                    sink = null;
                }
            }
            if (sink != null) {
                this.f42231a.m2487a(sink.mo2429l());
                try {
                    sink.flush();
                } finally {
                    this.f42231a.m2486g();
                }
            }
        }

        @Override // okio.Sink
        /* renamed from: l */
        public Timeout mo2429l() {
            return this.f42231a;
        }
    }

    /* loaded from: classes3.dex */
    final class PipeSource implements Source {

        /* renamed from: a */
        public final Timeout f42232a;
        public final /* synthetic */ Pipe this$0;

        @Override // okio.Source
        /* renamed from: c */
        public long mo225c(Buffer buffer, long j) throws IOException {
            synchronized (this.this$0.f42227b) {
                if (!this.this$0.f42229d) {
                    while (this.this$0.f42227b.size() == 0) {
                        if (this.this$0.f42228c) {
                            return -1L;
                        }
                        this.f42232a.m2425a(this.this$0.f42227b);
                    }
                    long c = this.this$0.f42227b.mo225c(buffer, j);
                    this.this$0.f42227b.notifyAll();
                    return c;
                }
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (this.this$0.f42227b) {
                this.this$0.f42229d = true;
                this.this$0.f42227b.notifyAll();
            }
        }

        @Override // okio.Source
        /* renamed from: l */
        public Timeout mo2428l() {
            return this.f42232a;
        }
    }
}
