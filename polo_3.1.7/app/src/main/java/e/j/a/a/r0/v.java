package e.j.a.a.r0;

import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.r0.u;
import e.j.a.a.r0.z;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.d;
import e.j.a.a.v0.j;
import e.j.a.a.v0.s;
import e.j.a.a.w0.e;
import java.io.IOException;

/* compiled from: ExtractorMediaSource.java */
/* loaded from: classes.dex */
public final class v extends n implements u.c {

    /* renamed from: g  reason: collision with root package name */
    public final Uri f10347g;

    /* renamed from: h  reason: collision with root package name */
    public final j.a f10348h;

    /* renamed from: i  reason: collision with root package name */
    public final e.j.a.a.m0.j f10349i;
    public final e.j.a.a.v0.v j;
    public final String k;
    public final int l;
    @Nullable
    public final Object m;
    public long n;
    public boolean o;
    @Nullable
    public a0 p;

    @Override // e.j.a.a.r0.z
    public void a() throws IOException {
    }

    @Override // e.j.a.a.r0.n
    public void a(e.j.a.a.j jVar, boolean z, @Nullable a0 a0Var) {
        this.p = a0Var;
        b(this.n, false);
    }

    @Override // e.j.a.a.r0.n
    public void b() {
    }

    public final void b(long j, boolean z) {
        this.n = j;
        this.o = z;
        a(new g0(this.n, this.o, false, this.m), (Object) null);
    }

    /* compiled from: ExtractorMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b implements e.j.a.a.r0.h0.b {

        /* renamed from: a  reason: collision with root package name */
        public final j.a f10350a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public e.j.a.a.m0.j f10351b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public String f10352c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public Object f10353d;

        /* renamed from: e  reason: collision with root package name */
        public e.j.a.a.v0.v f10354e = new s();

        /* renamed from: f  reason: collision with root package name */
        public int f10355f = 1048576;

        /* renamed from: g  reason: collision with root package name */
        public boolean f10356g;

        public b(j.a aVar) {
            this.f10350a = aVar;
        }

        public b a(e.j.a.a.m0.j jVar) {
            e.b(!this.f10356g);
            this.f10351b = jVar;
            return this;
        }

        public v a(Uri uri) {
            this.f10356g = true;
            if (this.f10351b == null) {
                this.f10351b = new e.j.a.a.m0.e();
            }
            return new v(uri, this.f10350a, this.f10351b, this.f10354e, this.f10352c, this.f10355f, this.f10353d);
        }
    }

    public v(Uri uri, j.a aVar, e.j.a.a.m0.j jVar, e.j.a.a.v0.v vVar, @Nullable String str, int i2, @Nullable Object obj) {
        this.f10347g = uri;
        this.f10348h = aVar;
        this.f10349i = jVar;
        this.j = vVar;
        this.k = str;
        this.l = i2;
        this.n = -9223372036854775807L;
        this.m = obj;
    }

    @Override // e.j.a.a.r0.z
    public y a(z.a aVar, d dVar) {
        j a2 = this.f10348h.a();
        a0 a0Var = this.p;
        if (a0Var != null) {
            a2.a(a0Var);
        }
        return new u(this.f10347g, a2, this.f10349i.a(), this.j, a(aVar), this, dVar, this.k, this.l);
    }

    @Override // e.j.a.a.r0.z
    public void a(y yVar) {
        ((u) yVar).o();
    }

    @Override // e.j.a.a.r0.u.c
    public void a(long j, boolean z) {
        if (j == -9223372036854775807L) {
            j = this.n;
        }
        if (this.n != j || this.o != z) {
            b(j, z);
        }
    }
}
