package okhttp3.i0.f;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okio.ByteString;
import okio.c;
import okio.x;
import okio.y;

/* compiled from: Relay.java */
/* loaded from: classes2.dex */
final class b {
    private static final int k = 1;
    private static final int l = 2;
    static final ByteString m = ByteString.encodeUtf8("OkHttp cache v1\n");
    static final ByteString n = ByteString.encodeUtf8("OkHttp DIRTY :(\n");
    private static final long o = 32;

    /* renamed from: a  reason: collision with root package name */
    RandomAccessFile f10368a;

    /* renamed from: b  reason: collision with root package name */
    Thread f10369b;

    /* renamed from: c  reason: collision with root package name */
    x f10370c;
    long e;
    boolean f;
    private final ByteString g;
    final long i;
    int j;

    /* renamed from: d  reason: collision with root package name */
    final c f10371d = new c();
    final c h = new c();

    /* compiled from: Relay.java */
    /* loaded from: classes2.dex */
    class a implements x {
        private final y o0 = new y();
        private okhttp3.i0.f.a p0;
        private long q0;

        a() {
            this.p0 = new okhttp3.i0.f.a(b.this.f10368a.getChannel());
        }

        @Override // okio.x
        public y a() {
            return this.o0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
            if (r5 != 2) goto L_0x0069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
            r2 = java.lang.Math.min(r23, r7 - r21.q0);
            r21.p0.a(r21.q0 + 32, r22, r2);
            r21.q0 += r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
            r5 = r21.r0.f10370c.c(r21.r0.f10371d, r21.r0.i);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
            if (r5 != (-1)) goto L_0x0094;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
            r21.r0.a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
            r2 = r21.r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
            r21.r0.f10369b = null;
            r21.r0.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
            r2 = java.lang.Math.min(r5, r23);
            r21.r0.f10371d.a(r22, 0, r2);
            r21.q0 += r2;
            r21.p0.b(r7 + 32, r21.r0.f10371d.clone(), r5);
            r7 = r21.r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
            monitor-enter(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
            r21.r0.h.b(r21.r0.f10371d, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
            if (r21.r0.h.H() <= r21.r0.i) goto L_0x00ed;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d9, code lost:
            r21.r0.h.skip(r21.r0.h.H() - r21.r0.i);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
            r21.r0.e += r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
            monitor-exit(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
            r5 = r21.r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
            r21.r0.f10369b = null;
            r21.r0.notifyAll();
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
            monitor-enter(r21.r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
            r21.r0.f10369b = null;
            r21.r0.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
            throw r0;
         */
        @Override // okio.x
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long c(okio.c r22, long r23) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 322
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.i0.f.b.a.c(okio.c, long):long");
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.p0 != null) {
                RandomAccessFile randomAccessFile = null;
                this.p0 = null;
                synchronized (b.this) {
                    b bVar = b.this;
                    bVar.j--;
                    if (b.this.j == 0) {
                        randomAccessFile = b.this.f10368a;
                        b.this.f10368a = null;
                    }
                }
                if (randomAccessFile != null) {
                    okhttp3.i0.c.a(randomAccessFile);
                }
            }
        }
    }

    private b(RandomAccessFile randomAccessFile, x xVar, long j, ByteString byteString, long j2) {
        this.f10368a = randomAccessFile;
        this.f10370c = xVar;
        this.f = xVar == null;
        this.e = j;
        this.g = byteString;
        this.i = j2;
    }

    public static b a(File file, x xVar, ByteString byteString, long j) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        b bVar = new b(randomAccessFile, xVar, 0L, byteString, j);
        randomAccessFile.setLength(0L);
        bVar.a(n, -1L, -1L);
        return bVar;
    }

    private void b(long j) throws IOException {
        c cVar = new c();
        cVar.a(this.g);
        new okhttp3.i0.f.a(this.f10368a.getChannel()).b(32 + j, cVar, this.g.size());
    }

    public x c() {
        synchronized (this) {
            if (this.f10368a == null) {
                return null;
            }
            this.j++;
            return new a();
        }
    }

    public static b a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        okhttp3.i0.f.a aVar = new okhttp3.i0.f.a(randomAccessFile.getChannel());
        c cVar = new c();
        aVar.a(0L, cVar, 32L);
        if (cVar.e(m.size()).equals(m)) {
            long readLong = cVar.readLong();
            long readLong2 = cVar.readLong();
            c cVar2 = new c();
            aVar.a(readLong + 32, cVar2, readLong2);
            return new b(randomAccessFile, null, readLong, cVar2.l(), 0L);
        }
        throw new IOException("unreadable cache file");
    }

    public ByteString b() {
        return this.g;
    }

    private void a(ByteString byteString, long j, long j2) throws IOException {
        c cVar = new c();
        cVar.a(byteString);
        cVar.writeLong(j);
        cVar.writeLong(j2);
        if (cVar.H() == 32) {
            new okhttp3.i0.f.a(this.f10368a.getChannel()).b(0L, cVar, 32L);
            return;
        }
        throw new IllegalArgumentException();
    }

    void a(long j) throws IOException {
        b(j);
        this.f10368a.getChannel().force(false);
        a(m, j, this.g.size());
        this.f10368a.getChannel().force(false);
        synchronized (this) {
            this.f = true;
        }
        okhttp3.i0.c.a(this.f10370c);
        this.f10370c = null;
    }

    boolean a() {
        return this.f10368a == null;
    }
}
