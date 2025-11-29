package e.j.a.a.r0;

import android.support.annotation.Nullable;
import e.j.a.a.g0;
import e.j.a.a.j;
import e.j.a.a.r0.f0;
import e.j.a.a.r0.z;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.d;
import e.j.a.a.w0.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LoopingMediaSource.java */
/* loaded from: classes.dex */
public final class x extends p<Void> {
    public final z k;
    public final int l;
    public final Map<z.a, z.a> m;
    public final Map<y, z.a> n;

    /* compiled from: LoopingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class a extends w {
        public a(g0 g0Var) {
            super(g0Var);
        }

        @Override // e.j.a.a.g0
        public int a(int i2, int i3, boolean z) {
            int a2 = this.f10357b.a(i2, i3, z);
            return a2 == -1 ? a(z) : a2;
        }

        @Override // e.j.a.a.g0
        public int b(int i2, int i3, boolean z) {
            int b2 = this.f10357b.b(i2, i3, z);
            return b2 == -1 ? b(z) : b2;
        }
    }

    /* compiled from: LoopingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b extends m {

        /* renamed from: e  reason: collision with root package name */
        public final g0 f10358e;

        /* renamed from: f  reason: collision with root package name */
        public final int f10359f;

        /* renamed from: g  reason: collision with root package name */
        public final int f10360g;

        /* renamed from: h  reason: collision with root package name */
        public final int f10361h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(g0 g0Var, int i2) {
            super(false, new f0.a(i2));
            boolean z = false;
            this.f10358e = g0Var;
            this.f10359f = g0Var.a();
            this.f10360g = g0Var.b();
            this.f10361h = i2;
            int i3 = this.f10359f;
            if (i3 > 0) {
                e.b(i2 <= Integer.MAX_VALUE / i3 ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // e.j.a.a.g0
        public int a() {
            return this.f10359f * this.f10361h;
        }

        @Override // e.j.a.a.g0
        public int b() {
            return this.f10360g * this.f10361h;
        }

        @Override // e.j.a.a.r0.m
        public int c(int i2) {
            return i2 / this.f10360g;
        }

        @Override // e.j.a.a.r0.m
        public Object d(int i2) {
            return Integer.valueOf(i2);
        }

        @Override // e.j.a.a.r0.m
        public int e(int i2) {
            return i2 * this.f10359f;
        }

        @Override // e.j.a.a.r0.m
        public int f(int i2) {
            return i2 * this.f10360g;
        }

        @Override // e.j.a.a.r0.m
        public g0 g(int i2) {
            return this.f10358e;
        }

        @Override // e.j.a.a.r0.m
        public int b(int i2) {
            return i2 / this.f10359f;
        }

        @Override // e.j.a.a.r0.m
        public int b(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }
    }

    public x(z zVar) {
        this(zVar, Integer.MAX_VALUE);
    }

    public x(z zVar, int i2) {
        e.a(i2 > 0);
        this.k = zVar;
        this.l = i2;
        this.m = new HashMap();
        this.n = new HashMap();
    }

    @Override // e.j.a.a.r0.p, e.j.a.a.r0.n
    public void a(j jVar, boolean z, @Nullable a0 a0Var) {
        super.a(jVar, z, a0Var);
        a((x) null, this.k);
    }

    @Override // e.j.a.a.r0.z
    public y a(z.a aVar, d dVar) {
        if (this.l == Integer.MAX_VALUE) {
            return this.k.a(aVar, dVar);
        }
        z.a a2 = aVar.a(m.c(aVar.f10362a));
        this.m.put(a2, aVar);
        y a3 = this.k.a(a2, dVar);
        this.n.put(a3, a2);
        return a3;
    }

    @Override // e.j.a.a.r0.z
    public void a(y yVar) {
        this.k.a(yVar);
        z.a remove = this.n.remove(yVar);
        if (remove != null) {
            this.m.remove(remove);
        }
    }

    /* renamed from: a */
    public void b(Void r1, z zVar, g0 g0Var, @Nullable Object obj) {
        int i2 = this.l;
        a(i2 != Integer.MAX_VALUE ? new b(g0Var, i2) : new a(g0Var), obj);
    }

    @Nullable
    public z.a a(Void r2, z.a aVar) {
        return this.l != Integer.MAX_VALUE ? this.m.get(aVar) : aVar;
    }
}
