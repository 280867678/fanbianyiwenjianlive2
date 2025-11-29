package okhttp3.internal.p321b;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.internal.C6448c;
import okio.AbstractC6539x;
import okio.ByteString;
import okio.C6525c;
import okio.C6540y;

/* renamed from: okhttp3.internal.b.b */
/* loaded from: classes2.dex */
final class Relay {

    /* renamed from: a */
    static final ByteString f33208a = ByteString.encodeUtf8("OkHttp cache v1\n");

    /* renamed from: b */
    static final ByteString f33209b = ByteString.encodeUtf8("OkHttp DIRTY :(\n");

    /* renamed from: l */
    private static final int f33210l = 1;

    /* renamed from: m */
    private static final int f33211m = 2;

    /* renamed from: n */
    private static final long f33212n = 32;

    /* renamed from: c */
    RandomAccessFile f33213c;

    /* renamed from: d */
    Thread f33214d;

    /* renamed from: e */
    AbstractC6539x f33215e;

    /* renamed from: g */
    long f33217g;

    /* renamed from: h */
    boolean f33218h;

    /* renamed from: j */
    final long f33220j;

    /* renamed from: k */
    int f33221k;

    /* renamed from: o */
    private final ByteString f33222o;

    /* renamed from: f */
    final C6525c f33216f = new C6525c();

    /* renamed from: i */
    final C6525c f33219i = new C6525c();

    private Relay(RandomAccessFile randomAccessFile, AbstractC6539x xVar, long j, ByteString byteString, long j2) {
        this.f33213c = randomAccessFile;
        this.f33215e = xVar;
        this.f33218h = xVar == null;
        this.f33217g = j;
        this.f33222o = byteString;
        this.f33220j = j2;
    }

    /* renamed from: a */
    public static Relay m1649a(File file, AbstractC6539x xVar, ByteString byteString, long j) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        Relay bVar = new Relay(randomAccessFile, xVar, 0L, byteString, j);
        randomAccessFile.setLength(0L);
        bVar.m1648a(f33209b, -1L, -1L);
        return bVar;
    }

    /* renamed from: a */
    public static Relay m1650a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        FileOperator aVar = new FileOperator(randomAccessFile.getChannel());
        C6525c cVar = new C6525c();
        aVar.m1653b(0L, cVar, 32L);
        if (cVar.mo651d(f33208a.size()).equals(f33208a)) {
            long m = cVar.mo641m();
            long m2 = cVar.mo641m();
            C6525c cVar2 = new C6525c();
            aVar.m1653b(m + 32, cVar2, m2);
            return new Relay(randomAccessFile, null, m, cVar2.mo635s(), 0L);
        }
        throw new IOException("unreadable cache file");
    }

    /* renamed from: a */
    private void m1648a(ByteString byteString, long j, long j2) throws IOException {
        C6525c cVar = new C6525c();
        cVar.mo682g(byteString);
        cVar.mo672q(j);
        cVar.mo672q(j2);
        if (cVar.m777b() == 32) {
            new FileOperator(this.f33213c.getChannel()).m1654a(0L, cVar, 32L);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    private void m1646b(long j) throws IOException {
        C6525c cVar = new C6525c();
        cVar.mo682g(this.f33222o);
        new FileOperator(this.f33213c.getChannel()).m1654a(32 + j, cVar, this.f33222o.size());
    }

    /* renamed from: a */
    void m1651a(long j) throws IOException {
        m1646b(j);
        this.f33213c.getChannel().force(false);
        m1648a(f33208a, j, this.f33222o.size());
        this.f33213c.getChannel().force(false);
        synchronized (this) {
            this.f33218h = true;
        }
        C6448c.m1641a(this.f33215e);
        this.f33215e = null;
    }

    /* renamed from: a */
    boolean m1652a() {
        return this.f33213c == null;
    }

    /* renamed from: b */
    public ByteString m1647b() {
        return this.f33222o;
    }

    /* renamed from: c */
    public AbstractC6539x m1645c() {
        synchronized (this) {
            if (this.f33213c == null) {
                return null;
            }
            this.f33221k++;
            return new C6447a();
        }
    }

    /* compiled from: Relay.java */
    /* renamed from: okhttp3.internal.b.b$a */
    /* loaded from: classes2.dex */
    class C6447a implements AbstractC6539x {

        /* renamed from: b */
        private final C6540y f33224b = new C6540y();

        /* renamed from: c */
        private FileOperator f33225c;

        /* renamed from: d */
        private long f33226d;

        C6447a() {
            this.f33225c = new FileOperator(Relay.this.f33213c.getChannel());
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
            if (r5 != 2) goto L_0x0069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
            r2 = java.lang.Math.min(r23, r7 - r21.f33226d);
            r21.f33225c.m1653b(r21.f33226d + 32, r22, r2);
            r21.f33226d += r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
            r5 = r21.f33223a.f33215e.mo613a(r21.f33223a.f33216f, r21.f33223a.f33220j);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
            if (r5 != (-1)) goto L_0x0094;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
            r21.f33223a.m1651a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
            r2 = r21.f33223a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
            r21.f33223a.f33214d = null;
            r21.f33223a.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
            r2 = java.lang.Math.min(r5, r23);
            r21.f33223a.f33216f.m780a(r22, 0, r2);
            r21.f33226d += r2;
            r21.f33225c.m1654a(r7 + 32, r21.f33223a.f33216f.clone(), r5);
            r7 = r21.f33223a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
            monitor-enter(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
            r21.f33223a.f33219i.mo615a_(r21.f33223a.f33216f, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
            if (r21.f33223a.f33219i.m777b() <= r21.f33223a.f33220j) goto L_0x00ed;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d9, code lost:
            r21.f33223a.f33219i.mo645i(r21.f33223a.f33219i.m777b() - r21.f33223a.f33220j);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
            r21.f33223a.f33217g += r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
            monitor-exit(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
            r5 = r21.f33223a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
            r21.f33223a.f33214d = null;
            r21.f33223a.notifyAll();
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
            monitor-enter(r21.f33223a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
            r21.f33223a.f33214d = null;
            r21.f33223a.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
            throw r0;
         */
        @Override // okio.AbstractC6539x
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo613a(okio.C6525c r22, long r23) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 322
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p321b.Relay.C6447a.mo613a(okio.c, long):long");
        }

        @Override // okio.AbstractC6539x
        /* renamed from: a */
        public C6540y mo614a() {
            return this.f33224b;
        }

        @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f33225c != null) {
                RandomAccessFile randomAccessFile = null;
                this.f33225c = null;
                synchronized (Relay.this) {
                    Relay bVar = Relay.this;
                    bVar.f33221k--;
                    if (Relay.this.f33221k == 0) {
                        randomAccessFile = Relay.this.f33213c;
                        Relay.this.f33213c = null;
                    }
                }
                if (randomAccessFile != null) {
                    C6448c.m1641a(randomAccessFile);
                }
            }
        }
    }
}
