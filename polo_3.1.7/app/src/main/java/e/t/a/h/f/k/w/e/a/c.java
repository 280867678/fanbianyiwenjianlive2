package e.t.a.h.f.k.w.e.a;

import android.support.annotation.StyleRes;
import com.slzhibo.library.R$style;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import java.util.List;
import java.util.Set;

/* compiled from: SelectionSpec.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public Set<MimeType> f13638a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13639b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13640c;
    @StyleRes

    /* renamed from: d  reason: collision with root package name */
    public int f13641d;

    /* renamed from: e  reason: collision with root package name */
    public int f13642e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13643f;

    /* renamed from: g  reason: collision with root package name */
    public int f13644g;

    /* renamed from: h  reason: collision with root package name */
    public int f13645h;

    /* renamed from: i  reason: collision with root package name */
    public int f13646i;
    public List<e.t.a.h.f.k.w.d.a> j;
    public boolean k;
    public e.t.a.h.f.k.w.e.a.a l;
    public int m;
    public int n;
    public float o;
    public e.t.a.h.f.k.w.c.a p;
    public boolean q;
    public e.t.a.h.f.k.w.f.c r;
    public boolean s;
    public boolean t;
    public int u;
    public e.t.a.h.f.k.w.f.a v;

    /* compiled from: SelectionSpec.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final c f13647a = new c();
    }

    public static c f() {
        c g2 = g();
        g2.d();
        return g2;
    }

    public static c g() {
        return b.f13647a;
    }

    public boolean a() {
        return this.f13642e != -1;
    }

    public boolean b() {
        return this.f13640c && MimeType.ofImage().containsAll(this.f13638a);
    }

    public boolean c() {
        return this.f13640c && MimeType.ofVideo().containsAll(this.f13638a);
    }

    public final void d() {
        this.f13638a = null;
        this.f13639b = true;
        this.f13640c = false;
        this.f13641d = R$style.Matisse_Zhihu;
        this.f13642e = 0;
        this.f13643f = false;
        this.f13644g = 1;
        this.f13645h = 0;
        this.f13646i = 0;
        this.j = null;
        this.k = false;
        this.l = null;
        this.m = 3;
        this.n = 0;
        this.o = 0.5f;
        this.p = new e.t.a.h.f.k.w.c.b.a();
        this.q = true;
        this.s = false;
        this.t = false;
        this.u = Integer.MAX_VALUE;
    }

    public boolean e() {
        if (!this.f13643f) {
            if (this.f13644g == 1) {
                return true;
            }
            if (this.f13645h == 1 && this.f13646i == 1) {
                return true;
            }
        }
        return false;
    }

    public c() {
    }
}
