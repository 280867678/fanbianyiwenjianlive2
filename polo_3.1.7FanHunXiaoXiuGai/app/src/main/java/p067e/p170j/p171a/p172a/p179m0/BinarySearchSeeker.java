package p067e.p170j.p171a.p172a.p179m0;

import android.support.annotation.Nullable;
import android.support.p001v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.a */
/* loaded from: classes.dex */
public abstract class BinarySearchSeeker {

    /* renamed from: a */
    public final C4402a f13803a;

    /* renamed from: b */
    public final AbstractC4408g f13804b;
    @Nullable

    /* renamed from: c */
    public C4405d f13805c;

    /* renamed from: d */
    public final int f13806d;

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$a */
    /* loaded from: classes.dex */
    public static class C4402a implements SeekMap {

        /* renamed from: a */
        public final AbstractC4406e f13807a;

        /* renamed from: b */
        public final long f13808b;

        /* renamed from: c */
        public final long f13809c;

        /* renamed from: d */
        public final long f13810d;

        /* renamed from: e */
        public final long f13811e;

        /* renamed from: f */
        public final long f13812f;

        /* renamed from: g */
        public final long f13813g;

        public C4402a(AbstractC4406e eVar, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f13807a = eVar;
            this.f13808b = j;
            this.f13809c = j2;
            this.f13810d = j3;
            this.f13811e = j4;
            this.f13812f = j5;
            this.f13813g = j6;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public boolean mo7802b() {
            return true;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public SeekMap.C4409a mo7801b(long j) {
            this.f13807a.mo8316a(j);
            return new SeekMap.C4409a(new SeekPoint(j, C4405d.m8330a(j, this.f13809c, this.f13810d, this.f13811e, this.f13812f, this.f13813g)));
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: c */
        public long mo7800c() {
            return this.f13808b;
        }

        /* renamed from: c */
        public long m8336c(long j) {
            this.f13807a.mo8316a(j);
            return j;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$b */
    /* loaded from: classes.dex */
    public static final class C4403b implements AbstractC4406e {
        @Override // p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker.AbstractC4406e
        /* renamed from: a */
        public long mo8316a(long j) {
            return j;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$c */
    /* loaded from: classes.dex */
    public static final class C4404c {
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$d */
    /* loaded from: classes.dex */
    public static class C4405d {

        /* renamed from: a */
        public final long f13814a;

        /* renamed from: b */
        public final long f13815b;

        /* renamed from: c */
        public final long f13816c;

        /* renamed from: d */
        public long f13817d;

        /* renamed from: e */
        public long f13818e;

        /* renamed from: f */
        public long f13819f;

        /* renamed from: g */
        public long f13820g;

        /* renamed from: h */
        public long f13821h;

        public C4405d(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f13814a = j;
            this.f13815b = j2;
            this.f13817d = j3;
            this.f13818e = j4;
            this.f13819f = j5;
            this.f13820g = j6;
            this.f13816c = j7;
            this.f13821h = m8330a(j2, j3, j4, j5, j6, j7);
        }

        /* renamed from: f */
        public final void m8317f() {
            this.f13821h = m8330a(this.f13815b, this.f13817d, this.f13818e, this.f13819f, this.f13820g, this.f13816c);
        }

        /* renamed from: c */
        public final long m8323c() {
            return this.f13821h;
        }

        /* renamed from: d */
        public final long m8321d() {
            return this.f13814a;
        }

        /* renamed from: e */
        public final long m8319e() {
            return this.f13815b;
        }

        /* renamed from: a */
        public static long m8330a(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
            return C4643i0.m6241b(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        /* renamed from: b */
        public final long m8327b() {
            return this.f13819f;
        }

        /* renamed from: b */
        public final void m8326b(long j, long j2) {
            this.f13817d = j;
            this.f13819f = j2;
            m8317f();
        }

        /* renamed from: a */
        public final long m8332a() {
            return this.f13820g;
        }

        /* renamed from: a */
        public final void m8331a(long j, long j2) {
            this.f13818e = j;
            this.f13820g = j2;
            m8317f();
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$e */
    /* loaded from: classes.dex */
    public interface AbstractC4406e {
        /* renamed from: a */
        long mo8316a(long j);
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$f */
    /* loaded from: classes.dex */
    public static final class C4407f {

        /* renamed from: d */
        public static final C4407f f13822d = new C4407f(-3, -9223372036854775807L, -1);

        /* renamed from: a */
        public final int f13823a;

        /* renamed from: b */
        public final long f13824b;

        /* renamed from: c */
        public final long f13825c;

        public C4407f(int i, long j, long j2) {
            this.f13823a = i;
            this.f13824b = j;
            this.f13825c = j2;
        }

        /* renamed from: a */
        public static C4407f m8314a(long j, long j2) {
            return new C4407f(-1, j, j2);
        }

        /* renamed from: b */
        public static C4407f m8312b(long j, long j2) {
            return new C4407f(-2, j, j2);
        }

        /* renamed from: a */
        public static C4407f m8315a(long j) {
            return new C4407f(0, -9223372036854775807L, j);
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.a$g */
    /* loaded from: classes.dex */
    public interface AbstractC4408g {
        /* renamed from: a */
        C4407f mo7835a(ExtractorInput hVar, long j, C4404c cVar) throws IOException, InterruptedException;

        /* renamed from: a */
        void mo7836a();
    }

    public BinarySearchSeeker(AbstractC4406e eVar, AbstractC4408g gVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f13804b = gVar;
        this.f13806d = i;
        this.f13803a = new C4402a(eVar, j, j2, j3, j4, j5, j6);
    }

    /* renamed from: a */
    public final SeekMap m8347a() {
        return this.f13803a;
    }

    /* renamed from: b */
    public final void m8340b(long j) {
        C4405d dVar = this.f13805c;
        if (dVar == null || dVar.m8321d() != j) {
            this.f13805c = m8346a(j);
        }
    }

    /* renamed from: b */
    public void m8339b(boolean z, long j) {
    }

    /* renamed from: a */
    public int m8343a(ExtractorInput hVar, PositionHolder nVar, C4404c cVar) throws InterruptedException, IOException {
        AbstractC4408g gVar = this.f13804b;
        Assertions.m6345a(gVar);
        AbstractC4408g gVar2 = gVar;
        while (true) {
            C4405d dVar = this.f13805c;
            Assertions.m6345a(dVar);
            C4405d dVar2 = dVar;
            long b = dVar2.m8327b();
            long a = dVar2.m8332a();
            long c = dVar2.m8323c();
            if (a - b <= this.f13806d) {
                m8342a(false, b);
                return m8344a(hVar, b, nVar);
            } else if (!m8345a(hVar, c)) {
                return m8344a(hVar, c, nVar);
            } else {
                hVar.mo8290c();
                C4407f a2 = gVar2.mo7835a(hVar, dVar2.m8319e(), cVar);
                int i = a2.f13823a;
                if (i == -3) {
                    m8342a(false, c);
                    return m8344a(hVar, c, nVar);
                } else if (i == -2) {
                    dVar2.m8326b(a2.f13824b, a2.f13825c);
                } else if (i == -1) {
                    dVar2.m8331a(a2.f13824b, a2.f13825c);
                } else if (i == 0) {
                    m8342a(true, a2.f13825c);
                    m8345a(hVar, a2.f13825c);
                    return m8344a(hVar, a2.f13825c, nVar);
                } else {
                    throw new IllegalStateException("Invalid case");
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m8341b() {
        return this.f13805c != null;
    }

    /* renamed from: a */
    public C4405d m8346a(long j) {
        this.f13803a.m8336c(j);
        return new C4405d(j, j, this.f13803a.f13809c, this.f13803a.f13810d, this.f13803a.f13811e, this.f13803a.f13812f, this.f13803a.f13813g);
    }

    /* renamed from: a */
    public final void m8342a(boolean z, long j) {
        this.f13805c = null;
        this.f13804b.mo7836a();
        m8339b(z, j);
    }

    /* renamed from: a */
    public final boolean m8345a(ExtractorInput hVar, long j) throws IOException, InterruptedException {
        long position = j - hVar.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        hVar.mo8289c((int) position);
        return true;
    }

    /* renamed from: a */
    public final int m8344a(ExtractorInput hVar, long j, PositionHolder nVar) {
        if (j == hVar.getPosition()) {
            return 0;
        }
        nVar.f13873a = j;
        return 1;
    }
}
