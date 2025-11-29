package okhttp3.internal.p348b;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.internal.C7516c;
import okio.AbstractC7607x;
import okio.ByteString;
import okio.C7593c;
import okio.C7608y;

/* renamed from: okhttp3.internal.b.b */
/* loaded from: classes2.dex */
final class Relay {

    /* renamed from: a */
    static final ByteString f36726a = ByteString.encodeUtf8("OkHttp cache v1\n");

    /* renamed from: b */
    static final ByteString f36727b = ByteString.encodeUtf8("OkHttp DIRTY :(\n");

    /* renamed from: l */
    private static final int f36728l = 1;

    /* renamed from: m */
    private static final int f36729m = 2;

    /* renamed from: n */
    private static final long f36730n = 32;

    /* renamed from: c */
    RandomAccessFile f36731c;

    /* renamed from: d */
    Thread f36732d;

    /* renamed from: e */
    AbstractC7607x f36733e;

    /* renamed from: g */
    long f36735g;

    /* renamed from: h */
    boolean f36736h;

    /* renamed from: j */
    final long f36738j;

    /* renamed from: k */
    int f36739k;

    /* renamed from: o */
    private final ByteString f36740o;

    /* renamed from: f */
    final C7593c f36734f = new C7593c();

    /* renamed from: i */
    final C7593c f36737i = new C7593c();

    private Relay(RandomAccessFile randomAccessFile, AbstractC7607x xVar, long j, ByteString byteString, long j2) {
        this.f36731c = randomAccessFile;
        this.f36733e = xVar;
        this.f36736h = xVar == null;
        this.f36735g = j;
        this.f36740o = byteString;
        this.f36738j = j2;
    }

    /* renamed from: a */
    public static Relay m1649a(File file, AbstractC7607x xVar, ByteString byteString, long j) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        Relay bVar = new Relay(randomAccessFile, xVar, 0L, byteString, j);
        randomAccessFile.setLength(0L);
        bVar.m1648a(f36727b, -1L, -1L);
        return bVar;
    }

    /* renamed from: a */
    public static Relay m1650a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        FileOperator aVar = new FileOperator(randomAccessFile.getChannel());
        C7593c cVar = new C7593c();
        aVar.m1653b(0L, cVar, 32L);
        if (cVar.mo651d(f36726a.size()).equals(f36726a)) {
            long m = cVar.mo641m();
            long m2 = cVar.mo641m();
            C7593c cVar2 = new C7593c();
            aVar.m1653b(m + 32, cVar2, m2);
            return new Relay(randomAccessFile, null, m, cVar2.mo635s(), 0L);
        }
        throw new IOException("unreadable cache file");
    }

    /* renamed from: a */
    private void m1648a(ByteString byteString, long j, long j2) throws IOException {
        C7593c cVar = new C7593c();
        cVar.mo682g(byteString);
        cVar.mo672q(j);
        cVar.mo672q(j2);
        if (cVar.m777b() == 32) {
            new FileOperator(this.f36731c.getChannel()).m1654a(0L, cVar, 32L);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    private void m1646b(long j) throws IOException {
        C7593c cVar = new C7593c();
        cVar.mo682g(this.f36740o);
        new FileOperator(this.f36731c.getChannel()).m1654a(32 + j, cVar, this.f36740o.size());
    }

    /* renamed from: a */
    void m1651a(long j) throws IOException {
        m1646b(j);
        this.f36731c.getChannel().force(false);
        m1648a(f36726a, j, this.f36740o.size());
        this.f36731c.getChannel().force(false);
        synchronized (this) {
            this.f36736h = true;
        }
        C7516c.m1641a(this.f36733e);
        this.f36733e = null;
    }

    /* renamed from: a */
    boolean m1652a() {
        return this.f36731c == null;
    }

    /* renamed from: b */
    public ByteString m1647b() {
        return this.f36740o;
    }

    /* renamed from: c */
    public AbstractC7607x m1645c() {
        synchronized (this) {
            if (this.f36731c == null) {
                return null;
            }
            this.f36739k++;
            return new C7515a();
        }
    }

    /* compiled from: Relay.java */
    /* renamed from: okhttp3.internal.b.b$a */
    /* loaded from: classes2.dex */
    class C7515a implements AbstractC7607x {

        /* renamed from: b */
        private final C7608y f36742b = new C7608y();

        /* renamed from: c */
        private FileOperator f36743c;

        /* renamed from: d */
        private long f36744d;

        C7515a() {
            this.f36743c = new FileOperator(Relay.this.f36731c.getChannel());
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
            if (r5 != 2) goto L_0x0069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
            r2 = java.lang.Math.min(r23, r7 - r21.f36744d);
            r21.f36743c.m1653b(r21.f36744d + 32, r22, r2);
            r21.f36744d += r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
            r5 = r21.f36741a.f36733e.mo613a(r21.f36741a.f36734f, r21.f36741a.f36738j);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
            if (r5 != (-1)) goto L_0x0094;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
            r21.f36741a.m1651a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
            r2 = r21.f36741a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
            r21.f36741a.f36732d = null;
            r21.f36741a.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
            r2 = java.lang.Math.min(r5, r23);
            r21.f36741a.f36734f.m780a(r22, 0, r2);
            r21.f36744d += r2;
            r21.f36743c.m1654a(r7 + 32, r21.f36741a.f36734f.clone(), r5);
            r7 = r21.f36741a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
            monitor-enter(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
            r21.f36741a.f36737i.mo615a_(r21.f36741a.f36734f, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
            if (r21.f36741a.f36737i.m777b() <= r21.f36741a.f36738j) goto L_0x00ed;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d9, code lost:
            r21.f36741a.f36737i.mo645i(r21.f36741a.f36737i.m777b() - r21.f36741a.f36738j);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
            r21.f36741a.f36735g += r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
            monitor-exit(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
            r5 = r21.f36741a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
            r21.f36741a.f36732d = null;
            r21.f36741a.notifyAll();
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
            monitor-enter(r21.f36741a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
            r21.f36741a.f36732d = null;
            r21.f36741a.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
            throw r0;
         */
        @Override // okio.AbstractC7607x
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo613a(okio.C7593c r22, long r23) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 322
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p348b.Relay.C7515a.mo613a(okio.c, long):long");
        }

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public C7608y mo614a() {
            return this.f36742b;
        }

        @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f36743c != null) {
                RandomAccessFile randomAccessFile = null;
                this.f36743c = null;
                synchronized (Relay.this) {
                    Relay bVar = Relay.this;
                    bVar.f36739k--;
                    if (Relay.this.f36739k == 0) {
                        randomAccessFile = Relay.this.f36731c;
                        Relay.this.f36731c = null;
                    }
                }
                if (randomAccessFile != null) {
                    C7516c.m1641a(randomAccessFile);
                }
            }
        }
    }
}
