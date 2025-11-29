package e.j.a.a.m0.w;

import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.h;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: StreamReader.java */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public final e f9507a = new e();

    /* renamed from: b  reason: collision with root package name */
    public q f9508b;

    /* renamed from: c  reason: collision with root package name */
    public e.j.a.a.m0.i f9509c;

    /* renamed from: d  reason: collision with root package name */
    public g f9510d;

    /* renamed from: e  reason: collision with root package name */
    public long f9511e;

    /* renamed from: f  reason: collision with root package name */
    public long f9512f;

    /* renamed from: g  reason: collision with root package name */
    public long f9513g;

    /* renamed from: h  reason: collision with root package name */
    public int f9514h;

    /* renamed from: i  reason: collision with root package name */
    public int f9515i;
    public b j;
    public long k;
    public boolean l;
    public boolean m;

    /* compiled from: StreamReader.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public Format f9516a;

        /* renamed from: b  reason: collision with root package name */
        public g f9517b;
    }

    /* compiled from: StreamReader.java */
    /* loaded from: classes.dex */
    public static final class c implements g {
        public c() {
        }

        @Override // e.j.a.a.m0.w.g
        public long a(h hVar) throws IOException, InterruptedException {
            return -1L;
        }

        @Override // e.j.a.a.m0.w.g
        public long c(long j) {
            return 0L;
        }

        @Override // e.j.a.a.m0.w.g
        public o d() {
            return new o.b(-9223372036854775807L);
        }
    }

    public abstract long a(v vVar);

    public void a(e.j.a.a.m0.i iVar, q qVar) {
        this.f9509c = iVar;
        this.f9508b = qVar;
        a(true);
    }

    public abstract boolean a(v vVar, long j, b bVar) throws IOException, InterruptedException;

    public final int b(h hVar, n nVar) throws IOException, InterruptedException {
        long a2 = this.f9510d.a(hVar);
        if (a2 >= 0) {
            nVar.f9239a = a2;
            return 1;
        }
        if (a2 < -1) {
            c(-(a2 + 2));
        }
        if (!this.l) {
            this.f9509c.a(this.f9510d.d());
            this.l = true;
        }
        if (this.k > 0 || this.f9507a.a(hVar)) {
            this.k = 0L;
            v b2 = this.f9507a.b();
            long a3 = a(b2);
            if (a3 >= 0) {
                long j = this.f9513g;
                if (j + a3 >= this.f9511e) {
                    long a4 = a(j);
                    this.f9508b.a(b2, b2.d());
                    this.f9508b.a(a4, 1, b2.d(), 0, null);
                    this.f9511e = -1L;
                }
            }
            this.f9513g += a3;
            return 0;
        }
        this.f9514h = 3;
        return -1;
    }

    public void c(long j) {
        this.f9513g = j;
    }

    public void a(boolean z) {
        if (z) {
            this.j = new b();
            this.f9512f = 0L;
            this.f9514h = 0;
        } else {
            this.f9514h = 1;
        }
        this.f9511e = -1L;
        this.f9513g = 0L;
    }

    public final void a(long j, long j2) {
        this.f9507a.c();
        if (j == 0) {
            a(!this.l);
        } else if (this.f9514h != 0) {
            this.f9511e = this.f9510d.c(j2);
            this.f9514h = 2;
        }
    }

    public final int a(h hVar, n nVar) throws IOException, InterruptedException {
        int i2 = this.f9514h;
        if (i2 == 0) {
            return a(hVar);
        }
        if (i2 == 1) {
            hVar.c((int) this.f9512f);
            this.f9514h = 2;
            return 0;
        } else if (i2 == 2) {
            return b(hVar, nVar);
        } else {
            throw new IllegalStateException();
        }
    }

    public long b(long j) {
        return (this.f9515i * j) / 1000000;
    }

    public final int a(h hVar) throws IOException, InterruptedException {
        boolean z = true;
        while (z) {
            if (!this.f9507a.a(hVar)) {
                this.f9514h = 3;
                return -1;
            }
            this.k = hVar.getPosition() - this.f9512f;
            z = a(this.f9507a.b(), this.f9512f, this.j);
            if (z) {
                this.f9512f = hVar.getPosition();
            }
        }
        Format format = this.j.f9516a;
        this.f9515i = format.v;
        if (!this.m) {
            this.f9508b.a(format);
            this.m = true;
        }
        g gVar = this.j.f9517b;
        if (gVar != null) {
            this.f9510d = gVar;
        } else if (hVar.a() == -1) {
            this.f9510d = new c();
        } else {
            f a2 = this.f9507a.a();
            this.f9510d = new e.j.a.a.m0.w.b(this.f9512f, hVar.a(), this, a2.f9503e + a2.f9504f, a2.f9501c, (a2.f9500b & 4) != 0);
        }
        this.j = null;
        this.f9514h = 2;
        this.f9507a.d();
        return 0;
    }

    public long a(long j) {
        return (j * 1000000) / this.f9515i;
    }
}
