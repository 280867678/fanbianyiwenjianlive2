package g.k0.g;

import h.c;
import h.f;
import h.y;
import h.z;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: Relay.java */
/* loaded from: classes.dex */
final class b {

    /* renamed from: k  reason: collision with root package name */
    private static final int f11948k = 1;
    private static final int l = 2;
    static final f m = f.d("OkHttp cache v1\n");
    static final f n = f.d("OkHttp DIRTY :(\n");
    private static final long o = 32;

    /* renamed from: a  reason: collision with root package name */
    RandomAccessFile f11949a;

    /* renamed from: b  reason: collision with root package name */
    Thread f11950b;

    /* renamed from: c  reason: collision with root package name */
    y f11951c;

    /* renamed from: e  reason: collision with root package name */
    long f11953e;

    /* renamed from: f  reason: collision with root package name */
    boolean f11954f;

    /* renamed from: g  reason: collision with root package name */
    private final f f11955g;

    /* renamed from: i  reason: collision with root package name */
    final long f11957i;

    /* renamed from: j  reason: collision with root package name */
    int f11958j;

    /* renamed from: d  reason: collision with root package name */
    final c f11952d = new c();

    /* renamed from: h  reason: collision with root package name */
    final c f11956h = new c();

    /* compiled from: Relay.java */
    /* loaded from: classes.dex */
    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        private final z f11959a = new z();

        /* renamed from: b  reason: collision with root package name */
        private g.k0.g.a f11960b;

        /* renamed from: c  reason: collision with root package name */
        private long f11961c;

        a() {
            this.f11960b = new g.k0.g.a(b.this.f11949a.getChannel());
        }

        @Override // h.y
        public z U() {
            return this.f11959a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
            if (r5 != 2) goto L_0x0069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
            r2 = java.lang.Math.min(r23, r7 - r21.f11961c);
            r21.f11960b.a(r21.f11961c + g.k0.g.b.o, r22, r2);
            r21.f11961c += r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
            r5 = r21.f11962d.f11951c.c(r21.f11962d.f11952d, r21.f11962d.f11957i);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
            if (r5 != (-1)) goto L_0x0094;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
            r21.f11962d.a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
            r2 = r21.f11962d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
            r21.f11962d.f11950b = null;
            r21.f11962d.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
            r2 = java.lang.Math.min(r5, r23);
            r21.f11962d.f11952d.a(r22, 0, r2);
            r21.f11961c += r2;
            r21.f11960b.b(r7 + g.k0.g.b.o, r21.f11962d.f11952d.clone(), r5);
            r7 = r21.f11962d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
            monitor-enter(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
            r21.f11962d.f11956h.b(r21.f11962d.f11952d, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
            if (r21.f11962d.f11956h.A() <= r21.f11962d.f11957i) goto L_0x00ed;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d9, code lost:
            r21.f11962d.f11956h.skip(r21.f11962d.f11956h.A() - r21.f11962d.f11957i);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
            r21.f11962d.f11953e += r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
            monitor-exit(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
            r5 = r21.f11962d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
            r21.f11962d.f11950b = null;
            r21.f11962d.notifyAll();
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
            monitor-enter(r21.f11962d);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
            r21.f11962d.f11950b = null;
            r21.f11962d.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
            throw r0;
         */
        @Override // h.y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long c(h.c r22, long r23) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 324
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: g.k0.g.b.a.c(h.c, long):long");
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f11960b != null) {
                RandomAccessFile randomAccessFile = null;
                this.f11960b = null;
                synchronized (b.this) {
                    b bVar = b.this;
                    bVar.f11958j--;
                    if (b.this.f11958j == 0) {
                        randomAccessFile = b.this.f11949a;
                        b.this.f11949a = null;
                    }
                }
                if (randomAccessFile != null) {
                    g.k0.c.a(randomAccessFile);
                }
            }
        }
    }

    private b(RandomAccessFile randomAccessFile, y yVar, long j2, f fVar, long j3) {
        this.f11949a = randomAccessFile;
        this.f11951c = yVar;
        this.f11954f = yVar == null;
        this.f11953e = j2;
        this.f11955g = fVar;
        this.f11957i = j3;
    }

    public static b a(File file, y yVar, f fVar, long j2) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        b bVar = new b(randomAccessFile, yVar, 0L, fVar, j2);
        randomAccessFile.setLength(0L);
        bVar.a(n, -1L, -1L);
        return bVar;
    }

    private void b(long j2) throws IOException {
        c cVar = new c();
        cVar.a(this.f11955g);
        new g.k0.g.a(this.f11949a.getChannel()).b(o + j2, cVar, this.f11955g.j());
    }

    public y c() {
        synchronized (this) {
            if (this.f11949a == null) {
                return null;
            }
            this.f11958j++;
            return new a();
        }
    }

    public static b a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        g.k0.g.a aVar = new g.k0.g.a(randomAccessFile.getChannel());
        c cVar = new c();
        aVar.a(0L, cVar, o);
        if (cVar.e(m.j()).equals(m)) {
            long readLong = cVar.readLong();
            long readLong2 = cVar.readLong();
            c cVar2 = new c();
            aVar.a(readLong + o, cVar2, readLong2);
            return new b(randomAccessFile, null, readLong, cVar2.j(), 0L);
        }
        throw new IOException("unreadable cache file");
    }

    public f b() {
        return this.f11955g;
    }

    private void a(f fVar, long j2, long j3) throws IOException {
        c cVar = new c();
        cVar.a(fVar);
        cVar.writeLong(j2);
        cVar.writeLong(j3);
        if (cVar.A() == o) {
            new g.k0.g.a(this.f11949a.getChannel()).b(0L, cVar, o);
            return;
        }
        throw new IllegalArgumentException();
    }

    void a(long j2) throws IOException {
        b(j2);
        this.f11949a.getChannel().force(false);
        a(m, j2, this.f11955g.j());
        this.f11949a.getChannel().force(false);
        synchronized (this) {
            this.f11954f = true;
        }
        g.k0.c.a(this.f11951c);
        this.f11951c = null;
    }

    boolean a() {
        return this.f11949a == null;
    }
}
