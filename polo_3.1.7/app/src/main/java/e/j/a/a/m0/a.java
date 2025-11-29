package e.j.a.a.m0;

import android.support.annotation.Nullable;
import android.support.v4.media.session.PlaybackStateCompat;
import e.j.a.a.m0.o;
import e.j.a.a.w0.i0;
import java.io.IOException;

/* compiled from: BinarySearchSeeker.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public final C0091a f9175a;

    /* renamed from: b  reason: collision with root package name */
    public final g f9176b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public d f9177c;

    /* renamed from: d  reason: collision with root package name */
    public final int f9178d;

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0091a implements o {

        /* renamed from: a  reason: collision with root package name */
        public final e f9179a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9180b;

        /* renamed from: c  reason: collision with root package name */
        public final long f9181c;

        /* renamed from: d  reason: collision with root package name */
        public final long f9182d;

        /* renamed from: e  reason: collision with root package name */
        public final long f9183e;

        /* renamed from: f  reason: collision with root package name */
        public final long f9184f;

        /* renamed from: g  reason: collision with root package name */
        public final long f9185g;

        public C0091a(e eVar, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f9179a = eVar;
            this.f9180b = j;
            this.f9181c = j2;
            this.f9182d = j3;
            this.f9183e = j4;
            this.f9184f = j5;
            this.f9185g = j6;
        }

        @Override // e.j.a.a.m0.o
        public boolean b() {
            return true;
        }

        @Override // e.j.a.a.m0.o
        public o.a b(long j) {
            this.f9179a.a(j);
            return new o.a(new p(j, d.a(j, this.f9181c, this.f9182d, this.f9183e, this.f9184f, this.f9185g)));
        }

        @Override // e.j.a.a.m0.o
        public long c() {
            return this.f9180b;
        }

        public long c(long j) {
            this.f9179a.a(j);
            return j;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class b implements e {
        @Override // e.j.a.a.m0.a.e
        public long a(long j) {
            return j;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class c {
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final long f9186a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9187b;

        /* renamed from: c  reason: collision with root package name */
        public final long f9188c;

        /* renamed from: d  reason: collision with root package name */
        public long f9189d;

        /* renamed from: e  reason: collision with root package name */
        public long f9190e;

        /* renamed from: f  reason: collision with root package name */
        public long f9191f;

        /* renamed from: g  reason: collision with root package name */
        public long f9192g;

        /* renamed from: h  reason: collision with root package name */
        public long f9193h;

        public d(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f9186a = j;
            this.f9187b = j2;
            this.f9189d = j3;
            this.f9190e = j4;
            this.f9191f = j5;
            this.f9192g = j6;
            this.f9188c = j7;
            this.f9193h = a(j2, j3, j4, j5, j6, j7);
        }

        public final void f() {
            this.f9193h = a(this.f9187b, this.f9189d, this.f9190e, this.f9191f, this.f9192g, this.f9188c);
        }

        public final long c() {
            return this.f9193h;
        }

        public final long d() {
            return this.f9186a;
        }

        public final long e() {
            return this.f9187b;
        }

        public static long a(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
            return i0.b(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        public final long b() {
            return this.f9191f;
        }

        public final void b(long j, long j2) {
            this.f9189d = j;
            this.f9191f = j2;
            f();
        }

        public final long a() {
            return this.f9192g;
        }

        public final void a(long j, long j2) {
            this.f9190e = j;
            this.f9192g = j2;
            f();
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public interface e {
        long a(long j);
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: d  reason: collision with root package name */
        public static final f f9194d = new f(-3, -9223372036854775807L, -1);

        /* renamed from: a  reason: collision with root package name */
        public final int f9195a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9196b;

        /* renamed from: c  reason: collision with root package name */
        public final long f9197c;

        public f(int i2, long j, long j2) {
            this.f9195a = i2;
            this.f9196b = j;
            this.f9197c = j2;
        }

        public static f a(long j, long j2) {
            return new f(-1, j, j2);
        }

        public static f b(long j, long j2) {
            return new f(-2, j, j2);
        }

        public static f a(long j) {
            return new f(0, -9223372036854775807L, j);
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public interface g {
        f a(h hVar, long j, c cVar) throws IOException, InterruptedException;

        void a();
    }

    public a(e eVar, g gVar, long j, long j2, long j3, long j4, long j5, long j6, int i2) {
        this.f9176b = gVar;
        this.f9178d = i2;
        this.f9175a = new C0091a(eVar, j, j2, j3, j4, j5, j6);
    }

    public final o a() {
        return this.f9175a;
    }

    public final void b(long j) {
        d dVar = this.f9177c;
        if (dVar == null || dVar.d() != j) {
            this.f9177c = a(j);
        }
    }

    public void b(boolean z, long j) {
    }

    public int a(h hVar, n nVar, c cVar) throws InterruptedException, IOException {
        g gVar = this.f9176b;
        e.j.a.a.w0.e.a(gVar);
        g gVar2 = gVar;
        while (true) {
            d dVar = this.f9177c;
            e.j.a.a.w0.e.a(dVar);
            d dVar2 = dVar;
            long b2 = dVar2.b();
            long a2 = dVar2.a();
            long c2 = dVar2.c();
            if (a2 - b2 <= this.f9178d) {
                a(false, b2);
                return a(hVar, b2, nVar);
            } else if (!a(hVar, c2)) {
                return a(hVar, c2, nVar);
            } else {
                hVar.c();
                f a3 = gVar2.a(hVar, dVar2.e(), cVar);
                int i2 = a3.f9195a;
                if (i2 == -3) {
                    a(false, c2);
                    return a(hVar, c2, nVar);
                } else if (i2 == -2) {
                    dVar2.b(a3.f9196b, a3.f9197c);
                } else if (i2 == -1) {
                    dVar2.a(a3.f9196b, a3.f9197c);
                } else if (i2 == 0) {
                    a(true, a3.f9197c);
                    a(hVar, a3.f9197c);
                    return a(hVar, a3.f9197c, nVar);
                } else {
                    throw new IllegalStateException("Invalid case");
                }
            }
        }
    }

    public final boolean b() {
        return this.f9177c != null;
    }

    public d a(long j) {
        this.f9175a.c(j);
        return new d(j, j, this.f9175a.f9181c, this.f9175a.f9182d, this.f9175a.f9183e, this.f9175a.f9184f, this.f9175a.f9185g);
    }

    public final void a(boolean z, long j) {
        this.f9177c = null;
        this.f9176b.a();
        b(z, j);
    }

    public final boolean a(h hVar, long j) throws IOException, InterruptedException {
        long position = j - hVar.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        hVar.c((int) position);
        return true;
    }

    public final int a(h hVar, long j, n nVar) {
        if (j == hVar.getPosition()) {
            return 0;
        }
        nVar.f9239a = j;
        return 1;
    }
}
