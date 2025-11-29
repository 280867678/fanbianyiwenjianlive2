package d.b.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.j;
import a.b.a.k0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.stub.StubApp;
import d.b.a.r.c;
import d.b.a.r.h;
import d.b.a.r.i;
import d.b.a.r.m;
import d.b.a.r.n;
import d.b.a.r.p;
import d.b.a.u.g;
import d.b.a.u.l.f;
import java.io.File;
import java.net.URL;

/* compiled from: RequestManager.java */
/* loaded from: classes.dex */
public class l implements i, h<k<Drawable>> {

    /* renamed from: k  reason: collision with root package name */
    private static final g f6305k = g.b(Bitmap.class).M();
    private static final g l = g.b(d.b.a.q.r.g.c.class).M();
    private static final g m = g.b(d.b.a.q.p.i.DATA).a(i.LOW).b(true);

    /* renamed from: a  reason: collision with root package name */
    protected final d.b.a.c f6306a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f6307b;

    /* renamed from: c  reason: collision with root package name */
    final h f6308c;

    /* renamed from: d  reason: collision with root package name */
    private final n f6309d;

    /* renamed from: e  reason: collision with root package name */
    private final m f6310e;

    /* renamed from: f  reason: collision with root package name */
    private final p f6311f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f6312g;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f6313h;

    /* renamed from: i  reason: collision with root package name */
    private final d.b.a.r.c f6314i;

    /* renamed from: j  reason: collision with root package name */
    private g f6315j;

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            lVar.f6308c.a(lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.b.a.u.k.n f6317a;

        b(d.b.a.u.k.n nVar) {
            this.f6317a = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.a(this.f6317a);
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    private static class c extends d.b.a.u.k.p<View, Object> {
        c(@g0 View view) {
            super(view);
        }

        @Override // d.b.a.u.k.n
        public void a(@g0 Object obj, @h0 f<? super Object> fVar) {
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    private static class d implements c.a {

        /* renamed from: a  reason: collision with root package name */
        private final n f6319a;

        d(@g0 n nVar) {
            this.f6319a = nVar;
        }

        @Override // d.b.a.r.c.a
        public void a(boolean z) {
            if (z) {
                this.f6319a.e();
            }
        }
    }

    public l(@g0 d.b.a.c cVar, @g0 h hVar, @g0 m mVar, @g0 Context context) {
        this(cVar, hVar, mVar, new n(), cVar.e(), context);
    }

    @g0
    public l b(@g0 g gVar) {
        c(gVar);
        return this;
    }

    protected void c(@g0 g gVar) {
        this.f6315j = gVar.clone().a();
    }

    @g0
    @j
    public k<Drawable> e() {
        return a(Drawable.class);
    }

    @g0
    @j
    public k<File> f() {
        return a(File.class).a(g.e(true));
    }

    @g0
    @j
    public k<d.b.a.q.r.g.c> g() {
        return a(d.b.a.q.r.g.c.class).a(l);
    }

    @g0
    @j
    public k<File> h() {
        return a(File.class).a(m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g i() {
        return this.f6315j;
    }

    public boolean j() {
        d.b.a.w.l.b();
        return this.f6309d.b();
    }

    public void k() {
        d.b.a.w.l.b();
        this.f6309d.c();
    }

    public void l() {
        d.b.a.w.l.b();
        this.f6309d.d();
    }

    public void m() {
        d.b.a.w.l.b();
        l();
        for (l lVar : this.f6310e.a()) {
            lVar.l();
        }
    }

    public void n() {
        d.b.a.w.l.b();
        this.f6309d.f();
    }

    public void o() {
        d.b.a.w.l.b();
        n();
        for (l lVar : this.f6310e.a()) {
            lVar.n();
        }
    }

    @Override // d.b.a.r.i
    public void onDestroy() {
        this.f6311f.onDestroy();
        for (d.b.a.u.k.n<?> nVar : this.f6311f.e()) {
            a(nVar);
        }
        this.f6311f.d();
        this.f6309d.a();
        this.f6308c.b(this);
        this.f6308c.b(this.f6314i);
        this.f6313h.removeCallbacks(this.f6312g);
        this.f6306a.b(this);
    }

    public String toString() {
        return super.toString() + "{tracker=" + this.f6309d + ", treeNode=" + this.f6310e + "}";
    }

    private void c(@g0 d.b.a.u.k.n<?> nVar) {
        if (!b(nVar) && !this.f6306a.a(nVar) && nVar.c() != null) {
            d.b.a.u.c c2 = nVar.c();
            nVar.a((d.b.a.u.c) null);
            c2.clear();
        }
    }

    private void d(@g0 g gVar) {
        this.f6315j = this.f6315j.a(gVar);
    }

    @Override // d.b.a.r.i
    public void b() {
        n();
        this.f6311f.b();
    }

    @g0
    @j
    public k<Bitmap> d() {
        return a(Bitmap.class).a(f6305k);
    }

    l(d.b.a.c cVar, h hVar, m mVar, n nVar, d.b.a.r.d dVar, Context context) {
        this.f6311f = new p();
        this.f6312g = new a();
        this.f6313h = new Handler(Looper.getMainLooper());
        this.f6306a = cVar;
        this.f6308c = hVar;
        this.f6310e = mVar;
        this.f6309d = nVar;
        this.f6307b = context;
        this.f6314i = dVar.a(StubApp.getOrigApplicationContext(context.getApplicationContext()), new d(nVar));
        if (d.b.a.w.l.c()) {
            this.f6313h.post(this.f6312g);
        } else {
            hVar.a(this);
        }
        hVar.a(this.f6314i);
        c(cVar.g().b());
        cVar.a(this);
    }

    @g0
    @j
    public k<File> b(@h0 Object obj) {
        return h().a(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> d(@h0 Drawable drawable) {
        return e().d(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(@g0 d.b.a.u.k.n<?> nVar) {
        d.b.a.u.c c2 = nVar.c();
        if (c2 == null) {
            return true;
        }
        if (!this.f6309d.b(c2)) {
            return false;
        }
        this.f6311f.b(nVar);
        nVar.a((d.b.a.u.c) null);
        return true;
    }

    @g0
    public l a(@g0 g gVar) {
        d(gVar);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public <T> m<?, T> b(Class<T> cls) {
        return this.f6306a.g().a(cls);
    }

    @Override // d.b.a.r.i
    public void a() {
        l();
        this.f6311f.a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> a(@h0 Bitmap bitmap) {
        return e().a(bitmap);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> a(@h0 String str) {
        return e().a(str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> a(@h0 Uri uri) {
        return e().a(uri);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> a(@h0 File file) {
        return e().a(file);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> a(@h0 @a.b.a.p @k0 Integer num) {
        return e().a(num);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @j
    @Deprecated
    public k<Drawable> a(@h0 URL url) {
        return e().a(url);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> a(@h0 byte[] bArr) {
        return e().a(bArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.h
    @g0
    @j
    public k<Drawable> a(@h0 Object obj) {
        return e().a(obj);
    }

    @g0
    @j
    public <ResourceType> k<ResourceType> a(@g0 Class<ResourceType> cls) {
        return new k<>(this.f6306a, this, cls, this.f6307b);
    }

    public void a(@g0 View view) {
        a((d.b.a.u.k.n<?>) new c(view));
    }

    public void a(@h0 d.b.a.u.k.n<?> nVar) {
        if (nVar != null) {
            if (d.b.a.w.l.d()) {
                c(nVar);
            } else {
                this.f6313h.post(new b(nVar));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@g0 d.b.a.u.k.n<?> nVar, @g0 d.b.a.u.c cVar) {
        this.f6311f.a(nVar);
        this.f6309d.c(cVar);
    }
}
