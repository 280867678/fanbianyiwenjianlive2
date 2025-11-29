package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.n;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: DefaultOggSeeker.java */
/* loaded from: classes.dex */
final class a implements f {
    public static final int p = 72000;
    public static final int q = 100000;
    private static final int r = 30000;
    private static final int s = 0;
    private static final int t = 1;
    private static final int u = 2;
    private static final int v = 3;

    /* renamed from: d  reason: collision with root package name */
    private final e f4652d = new e();
    private final long e;
    private final long f;
    private final h g;
    private int h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;

    public a(long j, long j2, h hVar, int i, long j3) {
        com.google.android.exoplayer2.util.a.a(j >= 0 && j2 > j);
        this.g = hVar;
        this.e = j;
        this.f = j2;
        if (i == j2 - j) {
            this.i = j3;
            this.h = 3;
            return;
        }
        this.h = 0;
    }

    long b(f fVar) throws IOException, InterruptedException {
        c(fVar);
        this.f4652d.a();
        while ((this.f4652d.f4661b & 4) != 4 && fVar.getPosition() < this.f) {
            this.f4652d.a(fVar, false);
            e eVar = this.f4652d;
            fVar.c(eVar.h + eVar.i);
        }
        return this.f4652d.f4662c;
    }

    @Override // com.google.android.exoplayer2.e0.q.f
    public long a(f fVar) throws IOException, InterruptedException {
        int i = this.h;
        if (i == 0) {
            this.j = fVar.getPosition();
            this.h = 1;
            long j = this.f - 65307;
            if (j > this.j) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j2 = this.k;
                long j3 = 0;
                if (j2 != 0) {
                    long a2 = a(j2, fVar);
                    if (a2 >= 0) {
                        return a2;
                    }
                    j3 = a(fVar, this.k, -(a2 + 2));
                }
                this.h = 3;
                return -(j3 + 2);
            } else if (i == 3) {
                return -1L;
            } else {
                throw new IllegalStateException();
            }
        }
        this.i = b(fVar);
        this.h = 3;
        return this.j;
    }

    @Override // com.google.android.exoplayer2.e0.q.f
    public long c(long j) {
        int i = this.h;
        com.google.android.exoplayer2.util.a.a(i == 3 || i == 2);
        long j2 = 0;
        if (j != 0) {
            j2 = this.g.b(j);
        }
        this.k = j2;
        this.h = 2;
        a();
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultOggSeeker.java */
    /* loaded from: classes.dex */
    public class b implements m {
        private b() {
        }

        @Override // com.google.android.exoplayer2.e0.m
        public boolean a() {
            return true;
        }

        @Override // com.google.android.exoplayer2.e0.m
        public m.a b(long j) {
            if (j == 0) {
                return new m.a(new n(0L, a.this.e));
            }
            long b2 = a.this.g.b(j);
            a aVar = a.this;
            return new m.a(new n(j, aVar.a(aVar.e, b2, 30000L)));
        }

        @Override // com.google.android.exoplayer2.e0.m
        public long b() {
            return a.this.g.a(a.this.i);
        }
    }

    @Override // com.google.android.exoplayer2.e0.q.f
    public b c() {
        if (this.i != 0) {
            return new b();
        }
        return null;
    }

    void c(f fVar) throws IOException, InterruptedException {
        if (!a(fVar, this.f)) {
            throw new EOFException();
        }
    }

    public void a() {
        this.l = this.e;
        this.m = this.f;
        this.n = 0L;
        this.o = this.i;
    }

    public long a(long j, f fVar) throws IOException, InterruptedException {
        long j2 = 2;
        if (this.l == this.m) {
            return -(this.n + 2);
        }
        long position = fVar.getPosition();
        if (!a(fVar, this.m)) {
            long j3 = this.l;
            if (j3 != position) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f4652d.a(fVar, false);
        fVar.c();
        e eVar = this.f4652d;
        long j4 = j - eVar.f4662c;
        int i = eVar.h + eVar.i;
        int i2 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        if (i2 < 0 || j4 > 72000) {
            if (i2 < 0) {
                this.m = position;
                this.o = this.f4652d.f4662c;
            } else {
                long j5 = i;
                this.l = fVar.getPosition() + j5;
                this.n = this.f4652d.f4662c;
                if ((this.m - this.l) + j5 < 100000) {
                    fVar.c(i);
                    return -(this.n + 2);
                }
            }
            long j6 = this.m;
            long j7 = this.l;
            if (j6 - j7 < 100000) {
                this.m = j7;
                return j7;
            }
            long j8 = i;
            if (i2 > 0) {
                j2 = 1;
            }
            long position2 = fVar.getPosition() - (j8 * j2);
            long j9 = this.m;
            long j10 = this.l;
            return Math.min(Math.max(position2 + ((j4 * (j9 - j10)) / (this.o - this.n)), j10), this.m - 1);
        }
        fVar.c(i);
        return -(this.f4652d.f4662c + 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(long j, long j2, long j3) {
        long j4 = this.f;
        long j5 = this.e;
        long j6 = j + (((j2 * (j4 - j5)) / this.i) - j3);
        if (j6 < j5) {
            j6 = j5;
        }
        long j7 = this.f;
        return j6 >= j7 ? j7 - 1 : j6;
    }

    boolean a(f fVar, long j) throws IOException, InterruptedException {
        int i;
        long min = Math.min(j + 3, this.f);
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            int i2 = 0;
            if (fVar.getPosition() + length > min) {
                int position = (int) (min - fVar.getPosition());
                if (position < 4) {
                    return false;
                }
                length = position;
            }
            fVar.b(bArr, 0, length, false);
            while (true) {
                i = length - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        fVar.c(i2);
                        return true;
                    }
                    i2++;
                }
            }
            fVar.c(i);
        }
    }

    long a(f fVar, long j, long j2) throws IOException, InterruptedException {
        this.f4652d.a(fVar, false);
        while (true) {
            e eVar = this.f4652d;
            if (eVar.f4662c < j) {
                fVar.c(eVar.h + eVar.i);
                e eVar2 = this.f4652d;
                j2 = eVar2.f4662c;
                eVar2.a(fVar, false);
            } else {
                fVar.c();
                return j2;
            }
        }
    }
}
