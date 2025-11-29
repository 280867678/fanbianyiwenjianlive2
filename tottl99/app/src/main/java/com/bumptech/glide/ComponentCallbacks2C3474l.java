package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.p275o.AbstractC3609j;
import com.bumptech.glide.load.p281q.p286h.C3813c;
import com.bumptech.glide.manager.AbstractC3838c;
import com.bumptech.glide.manager.AbstractC3840d;
import com.bumptech.glide.manager.AbstractC3849l;
import com.bumptech.glide.manager.AbstractC3850m;
import com.bumptech.glide.manager.AbstractC3857q;
import com.bumptech.glide.manager.C3858r;
import com.bumptech.glide.manager.C3859s;
import com.bumptech.glide.p292r.AbstractC3890c;
import com.bumptech.glide.p292r.AbstractC3893e;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p292r.p293j.AbstractC3908i;
import com.bumptech.glide.p296t.C3939k;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.bumptech.glide.l */
/* loaded from: classes.dex */
public class ComponentCallbacks2C3474l implements ComponentCallbacks2, AbstractC3850m {

    /* renamed from: a */
    private static final C3894f f14012a = C3894f.m17277p0(Bitmap.class).mo13611O();

    /* renamed from: b */
    private static final C3894f f14013b = C3894f.m17277p0(C3813c.class).mo13611O();

    /* renamed from: c */
    private static final C3894f f14014c = C3894f.m17278q0(AbstractC3609j.f14282c).mo13619b0(EnumC3430h.LOW).mo13632i0(true);

    /* renamed from: d */
    protected final ComponentCallbacks2C3418c f14015d;

    /* renamed from: e */
    protected final Context f14016e;

    /* renamed from: f */
    final AbstractC3849l f14017f;

    /* renamed from: g */
    private final C3858r f14018g;

    /* renamed from: h */
    private final AbstractC3857q f14019h;

    /* renamed from: i */
    private final C3859s f14020i;

    /* renamed from: j */
    private final Runnable f14021j;

    /* renamed from: k */
    private final AbstractC3838c f14022k;

    /* renamed from: l */
    private final CopyOnWriteArrayList<AbstractC3893e<Object>> f14023l;

    /* renamed from: m */
    private C3894f f14024m;

    /* renamed from: n */
    private boolean f14025n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.l$a */
    /* loaded from: classes.dex */
    public class RunnableC3475a implements Runnable {
        RunnableC3475a() {
            ComponentCallbacks2C3474l.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C3474l componentCallbacks2C3474l = ComponentCallbacks2C3474l.this;
            componentCallbacks2C3474l.f14017f.mo13502a(componentCallbacks2C3474l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.l$b */
    /* loaded from: classes.dex */
    public class C3476b implements AbstractC3838c.AbstractC3839a {

        /* renamed from: a */
        private final C3858r f14027a;

        C3476b(C3858r c3858r) {
            ComponentCallbacks2C3474l.this = r1;
            this.f14027a = c3858r;
        }

        @Override // com.bumptech.glide.manager.AbstractC3838c.AbstractC3839a
        /* renamed from: a */
        public void mo12937a(boolean z) {
            if (z) {
                synchronized (ComponentCallbacks2C3474l.this) {
                    this.f14027a.mo13541f();
                }
            }
        }
    }

    public ComponentCallbacks2C3474l(ComponentCallbacks2C3418c componentCallbacks2C3418c, AbstractC3849l abstractC3849l, AbstractC3857q abstractC3857q, Context context) {
        this(componentCallbacks2C3418c, abstractC3849l, abstractC3857q, new C3858r(), componentCallbacks2C3418c.mo12716h(), context);
    }

    ComponentCallbacks2C3474l(ComponentCallbacks2C3418c componentCallbacks2C3418c, AbstractC3849l abstractC3849l, AbstractC3857q abstractC3857q, C3858r c3858r, AbstractC3840d abstractC3840d, Context context) {
        this.f14020i = new C3859s();
        RunnableC3475a runnableC3475a = new RunnableC3475a();
        this.f14021j = runnableC3475a;
        this.f14015d = componentCallbacks2C3418c;
        this.f14017f = abstractC3849l;
        this.f14019h = abstractC3857q;
        this.f14018g = c3858r;
        this.f14016e = context;
        AbstractC3838c mo13507a = abstractC3840d.mo13507a(context.getApplicationContext(), new C3476b(c3858r));
        this.f14022k = mo13507a;
        if (C3939k.m17457q()) {
            C3939k.m17461u(runnableC3475a);
        } else {
            abstractC3849l.mo13502a(this);
        }
        abstractC3849l.mo13502a(mo13507a);
        this.f14023l = new CopyOnWriteArrayList<>(componentCallbacks2C3418c.mo12718j().mo12738c());
        mo12910C(componentCallbacks2C3418c.mo12718j().mo12739d());
        componentCallbacks2C3418c.mo12724p(this);
    }

    /* renamed from: F */
    private void m15878F(AbstractC3908i<?> abstractC3908i) {
        boolean mo12912E = mo12912E(abstractC3908i);
        AbstractC3890c mo13681j = abstractC3908i.mo13681j();
        if (mo12912E || this.f14015d.mo12725q(abstractC3908i) || mo13681j == null) {
            return;
        }
        abstractC3908i.mo13680e(null);
        mo13681j.clear();
    }

    /* renamed from: A */
    public synchronized void mo12908A() {
        this.f14018g.mo13540e();
    }

    /* renamed from: B */
    public synchronized void mo12909B() {
        this.f14018g.mo13542g();
    }

    /* renamed from: C */
    public synchronized void mo12910C(C3894f c3894f) {
        this.f14024m = c3894f.clone().mo13618b();
    }

    /* renamed from: D */
    public synchronized void mo12911D(AbstractC3908i<?> abstractC3908i, AbstractC3890c abstractC3890c) {
        this.f14020i.mo13547m(abstractC3908i);
        this.f14018g.mo13543h(abstractC3890c);
    }

    /* renamed from: E */
    public synchronized boolean mo12912E(AbstractC3908i<?> abstractC3908i) {
        AbstractC3890c mo13681j = abstractC3908i.mo13681j();
        if (mo13681j == null) {
            return true;
        }
        if (!this.f14018g.mo13536a(mo13681j)) {
            return false;
        }
        this.f14020i.mo13548n(abstractC3908i);
        abstractC3908i.mo13680e(null);
        return true;
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: a */
    public synchronized void mo12913a() {
        mo12909B();
        this.f14020i.mo12913a();
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: b */
    public synchronized void mo12914b() {
        mo12908A();
        this.f14020i.mo12914b();
    }

    /* renamed from: f */
    public <ResourceType> C3472k<ResourceType> mo12915f(Class<ResourceType> cls) {
        return new C3472k<>(this.f14015d, this, cls, this.f14016e);
    }

    /* renamed from: h */
    public C3472k<Bitmap> mo12916h() {
        return mo12915f(Bitmap.class).mo12899a(f14012a);
    }

    /* renamed from: m */
    public C3472k<Drawable> mo12917m() {
        return mo12915f(Drawable.class);
    }

    /* renamed from: n */
    public C3472k<C3813c> mo12918n() {
        return mo12915f(C3813c.class).mo12899a(f14013b);
    }

    /* renamed from: o */
    public void mo12919o(AbstractC3908i<?> abstractC3908i) {
        if (abstractC3908i == null) {
            return;
        }
        m15878F(abstractC3908i);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    public synchronized void onDestroy() {
        this.f14020i.onDestroy();
        for (AbstractC3908i<?> abstractC3908i : this.f14020i.mo13546h()) {
            mo12919o(abstractC3908i);
        }
        this.f14020i.mo13545f();
        this.f14018g.mo13537b();
        this.f14017f.mo13503b(this);
        this.f14017f.mo13503b(this.f14022k);
        C3939k.m17462v(this.f14021j);
        this.f14015d.mo12727t(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i != 60 || !this.f14025n) {
            return;
        }
        mo12935z();
    }

    /* renamed from: p */
    public List<AbstractC3893e<Object>> mo12924p() {
        return this.f14023l;
    }

    /* renamed from: q */
    public synchronized C3894f mo12925q() {
        return this.f14024m;
    }

    /* renamed from: r */
    public <T> AbstractC3834m<?, T> mo12926r(Class<T> cls) {
        return this.f14015d.mo12718j().mo12740e(cls);
    }

    /* renamed from: s */
    public synchronized boolean mo12927s() {
        return this.f14018g.mo13538c();
    }

    /* renamed from: t */
    public C3472k<Drawable> mo12928t(Uri uri) {
        return mo12917m().mo12891B0(uri);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f14018g + ", treeNode=" + this.f14019h + "}";
    }

    /* renamed from: u */
    public C3472k<Drawable> mo12930u(File file) {
        return mo12917m().mo12892C0(file);
    }

    /* renamed from: v */
    public C3472k<Drawable> mo12931v(Integer num) {
        return mo12917m().mo12893D0(num);
    }

    /* renamed from: w */
    public C3472k<Drawable> mo12932w(Object obj) {
        return mo12917m().mo12894E0(obj);
    }

    /* renamed from: x */
    public C3472k<Drawable> mo12933x(String str) {
        return mo12917m().mo12895F0(str);
    }

    /* renamed from: y */
    public synchronized void mo12934y() {
        this.f14018g.mo13539d();
    }

    /* renamed from: z */
    public synchronized void mo12935z() {
        mo12934y();
        for (ComponentCallbacks2C3474l componentCallbacks2C3474l : this.f14019h.mo13500a()) {
            componentCallbacks2C3474l.mo12934y();
        }
    }
}
