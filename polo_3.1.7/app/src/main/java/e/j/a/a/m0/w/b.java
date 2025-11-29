package e.j.a.a.m0.w;

import e.j.a.a.m0.h;
import e.j.a.a.m0.o;
import e.j.a.a.m0.p;
import e.j.a.a.w0.e;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: DefaultOggSeeker.java */
/* loaded from: classes.dex */
public final class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final f f9475a = new f();

    /* renamed from: b  reason: collision with root package name */
    public final long f9476b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9477c;

    /* renamed from: d  reason: collision with root package name */
    public final i f9478d;

    /* renamed from: e  reason: collision with root package name */
    public int f9479e;

    /* renamed from: f  reason: collision with root package name */
    public long f9480f;

    /* renamed from: g  reason: collision with root package name */
    public long f9481g;

    /* renamed from: h  reason: collision with root package name */
    public long f9482h;

    /* renamed from: i  reason: collision with root package name */
    public long f9483i;
    public long j;
    public long k;
    public long l;

    /* compiled from: DefaultOggSeeker.java */
    /* renamed from: e.j.a.a.m0.w.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0094b implements o {
        public C0094b() {
        }

        @Override // e.j.a.a.m0.o
        public o.a b(long j) {
            if (j == 0) {
                return new o.a(new p(0L, b.this.f9476b));
            }
            long b2 = b.this.f9478d.b(j);
            b bVar = b.this;
            return new o.a(new p(j, bVar.a(bVar.f9476b, b2, 30000L)));
        }

        @Override // e.j.a.a.m0.o
        public boolean b() {
            return true;
        }

        @Override // e.j.a.a.m0.o
        public long c() {
            return b.this.f9478d.a(b.this.f9480f);
        }
    }

    public b(long j, long j2, i iVar, long j3, long j4, boolean z) {
        e.a(j >= 0 && j2 > j);
        this.f9478d = iVar;
        this.f9476b = j;
        this.f9477c = j2;
        if (j3 == j2 - j || z) {
            this.f9480f = j4;
            this.f9479e = 3;
            return;
        }
        this.f9479e = 0;
    }

    public long b(h hVar) throws IOException, InterruptedException {
        c(hVar);
        this.f9475a.a();
        while ((this.f9475a.f9500b & 4) != 4 && hVar.getPosition() < this.f9477c) {
            this.f9475a.a(hVar, false);
            f fVar = this.f9475a;
            hVar.c(fVar.f9503e + fVar.f9504f);
        }
        return this.f9475a.f9501c;
    }

    @Override // e.j.a.a.m0.w.g
    public long c(long j) {
        int i2 = this.f9479e;
        e.a(i2 == 3 || i2 == 2);
        long j2 = 0;
        if (j != 0) {
            j2 = this.f9478d.b(j);
        }
        this.f9482h = j2;
        this.f9479e = 2;
        a();
        return this.f9482h;
    }

    @Override // e.j.a.a.m0.w.g
    public C0094b d() {
        if (this.f9480f != 0) {
            return new C0094b();
        }
        return null;
    }

    @Override // e.j.a.a.m0.w.g
    public long a(h hVar) throws IOException, InterruptedException {
        int i2 = this.f9479e;
        if (i2 == 0) {
            this.f9481g = hVar.getPosition();
            this.f9479e = 1;
            long j = this.f9477c - 65307;
            if (j > this.f9481g) {
                return j;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                long j2 = this.f9482h;
                long j3 = 0;
                if (j2 != 0) {
                    long a2 = a(j2, hVar);
                    if (a2 >= 0) {
                        return a2;
                    }
                    j3 = a(hVar, this.f9482h, -(a2 + 2));
                }
                this.f9479e = 3;
                return -(j3 + 2);
            } else if (i2 == 3) {
                return -1L;
            } else {
                throw new IllegalStateException();
            }
        }
        this.f9480f = b(hVar);
        this.f9479e = 3;
        return this.f9481g;
    }

    public void c(h hVar) throws IOException, InterruptedException {
        if (!a(hVar, this.f9477c)) {
            throw new EOFException();
        }
    }

    public void a() {
        this.f9483i = this.f9476b;
        this.j = this.f9477c;
        this.k = 0L;
        this.l = this.f9480f;
    }

    public long a(long j, h hVar) throws IOException, InterruptedException {
        long j2 = 2;
        if (this.f9483i == this.j) {
            return -(this.k + 2);
        }
        long position = hVar.getPosition();
        if (!a(hVar, this.j)) {
            long j3 = this.f9483i;
            if (j3 != position) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f9475a.a(hVar, false);
        hVar.c();
        f fVar = this.f9475a;
        long j4 = j - fVar.f9501c;
        int i2 = fVar.f9503e + fVar.f9504f;
        if (j4 < 0 || j4 > 72000) {
            if (j4 < 0) {
                this.j = position;
                this.l = this.f9475a.f9501c;
            } else {
                long j5 = i2;
                this.f9483i = hVar.getPosition() + j5;
                this.k = this.f9475a.f9501c;
                if ((this.j - this.f9483i) + j5 < 100000) {
                    hVar.c(i2);
                    return -(this.k + 2);
                }
            }
            long j6 = this.j;
            long j7 = this.f9483i;
            if (j6 - j7 < 100000) {
                this.j = j7;
                return j7;
            }
            long j8 = i2;
            if (j4 > 0) {
                j2 = 1;
            }
            long j9 = j8 * j2;
            long j10 = this.j;
            long j11 = this.f9483i;
            return Math.min(Math.max((hVar.getPosition() - j9) + ((j4 * (j10 - j11)) / (this.l - this.k)), j11), this.j - 1);
        }
        hVar.c(i2);
        return -(this.f9475a.f9501c + 2);
    }

    public final long a(long j, long j2, long j3) {
        long j4 = this.f9477c;
        long j5 = this.f9476b;
        long j6 = j + (((j2 * (j4 - j5)) / this.f9480f) - j3);
        if (j6 < j5) {
            j6 = j5;
        }
        long j7 = this.f9477c;
        return j6 >= j7 ? j7 - 1 : j6;
    }

    public boolean a(h hVar, long j) throws IOException, InterruptedException {
        int i2;
        long min = Math.min(j + 3, this.f9477c);
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            int i3 = 0;
            if (hVar.getPosition() + length > min) {
                int position = (int) (min - hVar.getPosition());
                if (position < 4) {
                    return false;
                }
                length = position;
            }
            hVar.b(bArr, 0, length, false);
            while (true) {
                i2 = length - 3;
                if (i3 < i2) {
                    if (bArr[i3] == 79 && bArr[i3 + 1] == 103 && bArr[i3 + 2] == 103 && bArr[i3 + 3] == 83) {
                        hVar.c(i3);
                        return true;
                    }
                    i3++;
                }
            }
            hVar.c(i2);
        }
    }

    public long a(h hVar, long j, long j2) throws IOException, InterruptedException {
        this.f9475a.a(hVar, false);
        while (true) {
            f fVar = this.f9475a;
            if (fVar.f9501c < j) {
                hVar.c(fVar.f9503e + fVar.f9504f);
                f fVar2 = this.f9475a;
                j2 = fVar2.f9501c;
                fVar2.a(hVar, false);
            } else {
                hVar.c();
                return j2;
            }
        }
    }
}
