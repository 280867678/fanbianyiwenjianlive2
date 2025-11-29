package okhttp3.internal.p528c;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.internal.C20026c;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20205x;

/* renamed from: okhttp3.internal.c.b */
/* loaded from: classes.dex */
final class C20030b {

    /* renamed from: a */
    static final ByteString f61696a = ByteString.encodeUtf8("OkHttp cache v1\n");

    /* renamed from: b */
    static final ByteString f61697b = ByteString.encodeUtf8("OkHttp DIRTY :(\n");

    /* renamed from: l */
    private static final int f61698l = 1;

    /* renamed from: m */
    private static final int f61699m = 2;

    /* renamed from: n */
    private static final long f61700n = 32;

    /* renamed from: c */
    RandomAccessFile f61701c;

    /* renamed from: d */
    Thread f61702d;

    /* renamed from: e */
    AbstractC20204w f61703e;

    /* renamed from: g */
    long f61705g;

    /* renamed from: h */
    boolean f61706h;

    /* renamed from: j */
    final long f61708j;

    /* renamed from: k */
    int f61709k;

    /* renamed from: o */
    private final ByteString f61710o;

    /* renamed from: f */
    final C20173c f61704f = new C20173c();

    /* renamed from: i */
    final C20173c f61707i = new C20173c();

    private C20030b(RandomAccessFile randomAccessFile, AbstractC20204w wVar, long j, ByteString byteString, long j2) {
        this.f61701c = randomAccessFile;
        this.f61703e = wVar;
        this.f61706h = wVar == null;
        this.f61705g = j;
        this.f61710o = byteString;
        this.f61708j = j2;
    }

    /* renamed from: a */
    public static C20030b m8296a(File file, AbstractC20204w wVar, ByteString byteString, long j) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        C20030b bVar = new C20030b(randomAccessFile, wVar, 0L, byteString, j);
        randomAccessFile.setLength(0L);
        bVar.m8295a(f61697b, -1L, -1L);
        return bVar;
    }

    /* renamed from: a */
    public static C20030b m8297a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        C20029a aVar = new C20029a(randomAccessFile.getChannel());
        C20173c cVar = new C20173c();
        aVar.m8300b(0L, cVar, 32L);
        if (cVar.mo7345d(f61696a.size()).equals(f61696a)) {
            long l = cVar.mo7335l();
            long l2 = cVar.mo7335l();
            C20173c cVar2 = new C20173c();
            aVar.m8300b(l + 32, cVar2, l2);
            return new C20030b(randomAccessFile, null, l, cVar2.mo7329r(), 0L);
        }
        throw new IOException("unreadable cache file");
    }

    /* renamed from: a */
    private void m8295a(ByteString byteString, long j, long j2) throws IOException {
        C20173c cVar = new C20173c();
        cVar.mo7376g(byteString);
        cVar.mo7366q(j);
        cVar.mo7366q(j2);
        if (cVar.m7488a() == 32) {
            new C20029a(this.f61701c.getChannel()).m8301a(0L, cVar, 32L);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    private void m8293b(long j) throws IOException {
        C20173c cVar = new C20173c();
        cVar.mo7376g(this.f61710o);
        new C20029a(this.f61701c.getChannel()).m8301a(32 + j, cVar, this.f61710o.size());
    }

    /* renamed from: a */
    void m8298a(long j) throws IOException {
        m8293b(j);
        this.f61701c.getChannel().force(false);
        m8295a(f61696a, j, this.f61710o.size());
        this.f61701c.getChannel().force(false);
        synchronized (this) {
            this.f61706h = true;
        }
        C20026c.m8336a(this.f61703e);
        this.f61703e = null;
    }

    /* renamed from: a */
    boolean m8299a() {
        return this.f61701c == null;
    }

    /* renamed from: b */
    public ByteString m8294b() {
        return this.f61710o;
    }

    /* renamed from: c */
    public AbstractC20204w m8292c() {
        synchronized (this) {
            if (this.f61701c == null) {
                return null;
            }
            this.f61709k++;
            return new C20031a();
        }
    }

    /* renamed from: okhttp3.internal.c.b$a */
    /* loaded from: classes.dex */
    class C20031a implements AbstractC20204w {

        /* renamed from: b */
        private final C20205x f61712b = new C20205x();

        /* renamed from: c */
        private C20029a f61713c;

        /* renamed from: d */
        private long f61714d;

        C20031a() {
            this.f61713c = new C20029a(C20030b.this.f61701c.getChannel());
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
            if (r5 != 2) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
            r2 = java.lang.Math.min(r23, r7 - r21.f61714d);
            r21.f61713c.m8300b(r21.f61714d + 32, r22, r2);
            r21.f61714d += r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
            r5 = r21.f61711a.f61703e.mo345b(r21.f61711a.f61704f, r21.f61711a.f61708j);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
            if (r5 != (-1)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
            r21.f61711a.m8298a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
            r2 = r21.f61711a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
            r21.f61711a.f61702d = null;
            r21.f61711a.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
            r2 = java.lang.Math.min(r5, r23);
            r21.f61711a.f61704f.m7473a(r22, 0, r2);
            r21.f61714d += r2;
            r21.f61713c.m8301a(r7 + 32, r21.f61711a.f61704f.clone(), r5);
            r7 = r21.f61711a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
            monitor-enter(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
            r21.f61711a.f61707i.write(r21.f61711a.f61704f, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
            if (r21.f61711a.f61707i.m7488a() <= r21.f61711a.f61708j) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d9, code lost:
            r21.f61711a.f61707i.mo7338i(r21.f61711a.f61707i.m7488a() - r21.f61711a.f61708j);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
            r21.f61711a.f61705g += r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
            monitor-exit(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
            r5 = r21.f61711a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
            r21.f61711a.f61702d = null;
            r21.f61711a.notifyAll();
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
            monitor-enter(r21.f61711a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
            r21.f61711a.f61702d = null;
            r21.f61711a.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
            throw r0;
         */
        @Override // okio.AbstractC20204w
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo345b(okio.C20173c r22, long r23) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 324
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p528c.C20030b.C20031a.mo345b(okio.c, long):long");
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return this.f61712b;
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f61713c != null) {
                RandomAccessFile randomAccessFile = null;
                this.f61713c = null;
                synchronized (C20030b.this) {
                    C20030b bVar = C20030b.this;
                    bVar.f61709k--;
                    if (C20030b.this.f61709k == 0) {
                        randomAccessFile = C20030b.this.f61701c;
                        C20030b.this.f61701c = null;
                    }
                }
                if (randomAccessFile != null) {
                    C20026c.m8336a(randomAccessFile);
                }
            }
        }
    }
}
