package okhttp3.internal.cache2;

import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* loaded from: classes3.dex */
public final class Relay {

    /* renamed from: a */
    public static final ByteString f41763a = ByteString.m2521d("OkHttp cache v1\n");

    /* renamed from: b */
    public static final ByteString f41764b = ByteString.m2521d("OkHttp DIRTY :(\n");

    /* renamed from: c */
    public RandomAccessFile f41765c;

    /* renamed from: d */
    public Thread f41766d;

    /* renamed from: e */
    public Source f41767e;

    /* renamed from: f */
    public final Buffer f41768f;

    /* renamed from: g */
    public long f41769g;

    /* renamed from: h */
    public boolean f41770h;

    /* renamed from: i */
    public final ByteString f41771i;

    /* renamed from: j */
    public final Buffer f41772j;

    /* renamed from: k */
    public final long f41773k;

    /* renamed from: l */
    public int f41774l;

    /* loaded from: classes3.dex */
    class RelaySource implements Source {

        /* renamed from: a */
        public final Timeout f41775a;

        /* renamed from: b */
        public FileOperator f41776b;

        /* renamed from: c */
        public long f41777c;
        public final /* synthetic */ Relay this$0;

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
            if (r5 != 2) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
            r2 = java.lang.Math.min(r23, r7 - r21.f41777c);
            r21.f41776b.m2985a(r21.f41777c + 32, r22, r2);
            r21.f41777c += r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
            r5 = r21.this$0.f41767e.mo225c(r21.this$0.f41768f, r21.this$0.f41773k);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
            if (r5 != (-1)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
            r21.this$0.m2983a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
            r2 = r21.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
            r21.this$0.f41766d = null;
            r21.this$0.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
            r2 = java.lang.Math.min(r5, r23);
            r21.this$0.f41768f.m2544a(r22, 0, r2);
            r21.f41777c += r2;
            r21.f41776b.m2984b(r7 + 32, r21.this$0.f41768f.clone(), r5);
            r7 = r21.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
            monitor-enter(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
            r21.this$0.f41772j.mo2430b(r21.this$0.f41768f, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
            if (r21.this$0.f41772j.size() <= r21.this$0.f41773k) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d9, code lost:
            r21.this$0.f41772j.skip(r21.this$0.f41772j.size() - r21.this$0.f41773k);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
            r21.this$0.f41769g += r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
            monitor-exit(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
            r5 = r21.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
            r21.this$0.f41766d = null;
            r21.this$0.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0101, code lost:
            monitor-exit(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0102, code lost:
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0109, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x010c, code lost:
            monitor-enter(r21.this$0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
            r21.this$0.f41766d = null;
            r21.this$0.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
            throw r0;
         */
        @Override // okio.Source
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo225c(okio.Buffer r22, long r23) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 322
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.Relay.RelaySource.mo225c(okio.Buffer, long):long");
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f41776b != null) {
                RandomAccessFile randomAccessFile = null;
                this.f41776b = null;
                synchronized (this.this$0) {
                    Relay relay = this.this$0;
                    relay.f41774l--;
                    if (this.this$0.f41774l == 0) {
                        randomAccessFile = this.this$0.f41765c;
                        this.this$0.f41765c = null;
                    }
                }
                if (randomAccessFile != null) {
                    Util.m3071a(randomAccessFile);
                }
            }
        }

        @Override // okio.Source
        /* renamed from: l */
        public Timeout mo2428l() {
            return this.f41775a;
        }
    }

    /* renamed from: a */
    public final void m2982a(ByteString byteString, long j, long j2) throws IOException {
        Buffer buffer = new Buffer();
        buffer.mo2485a(byteString);
        buffer.m2532k(j);
        buffer.m2532k(j2);
        if (buffer.size() == 32) {
            new FileOperator(this.f41765c.getChannel()).m2984b(0L, buffer, 32L);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    public final void m2981b(long j) throws IOException {
        Buffer buffer = new Buffer();
        buffer.mo2485a(this.f41771i);
        new FileOperator(this.f41765c.getChannel()).m2984b(32 + j, buffer, this.f41771i.mo2435h());
    }

    /* renamed from: a */
    public void m2983a(long j) throws IOException {
        m2981b(j);
        this.f41765c.getChannel().force(false);
        m2982a(f41763a, j, this.f41771i.mo2435h());
        this.f41765c.getChannel().force(false);
        synchronized (this) {
            this.f41770h = true;
        }
        Util.m3071a(this.f41767e);
        this.f41767e = null;
    }
}
