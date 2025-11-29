package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.p274o.AbstractC3627j;
import com.bumptech.glide.load.p280q.p285h.C3831c;
import com.bumptech.glide.manager.AbstractC3856c;
import com.bumptech.glide.manager.AbstractC3858d;
import com.bumptech.glide.manager.AbstractC3867l;
import com.bumptech.glide.manager.AbstractC3868m;
import com.bumptech.glide.manager.AbstractC3875q;
import com.bumptech.glide.manager.C3876r;
import com.bumptech.glide.manager.C3877s;
import com.bumptech.glide.p291r.AbstractC3908c;
import com.bumptech.glide.p291r.AbstractC3911e;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p291r.p292j.AbstractC3926i;
import com.bumptech.glide.p295t.C3957k;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.bumptech.glide.l */
/* loaded from: classes.dex */
public class ComponentCallbacks2C3492l implements ComponentCallbacks2, AbstractC3868m {

    /* renamed from: a */
    private static final C3912f f14018a = C3912f.m13082p0(Bitmap.class).mo7633O();

    /* renamed from: b */
    private static final C3912f f14019b = C3912f.m13082p0(C3831c.class).mo7633O();

    /* renamed from: c */
    private static final C3912f f14020c = C3912f.m13081q0(AbstractC3627j.f14288c).mo7594b0(EnumC3448h.LOW).mo7576i0(true);

    /* renamed from: d */
    protected final ComponentCallbacks2C3436c f14021d;

    /* renamed from: e */
    protected final Context f14022e;

    /* renamed from: f */
    final AbstractC3867l f14023f;

    /* renamed from: g */
    private final C3876r f14024g;

    /* renamed from: h */
    private final AbstractC3875q f14025h;

    /* renamed from: i */
    private final C3877s f14026i;

    /* renamed from: j */
    private final Runnable f14027j;

    /* renamed from: k */
    private final AbstractC3856c f14028k;

    /* renamed from: l */
    private final CopyOnWriteArrayList<AbstractC3911e<Object>> f14029l;

    /* renamed from: m */
    private C3912f f14030m;

    /* renamed from: n */
    private boolean f14031n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.l$a */
    /* loaded from: classes.dex */
    public class RunnableC3493a implements Runnable {
        RunnableC3493a() {
            ComponentCallbacks2C3492l.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C3492l componentCallbacks2C3492l = ComponentCallbacks2C3492l.this;
            componentCallbacks2C3492l.f14023f.mo13305a(componentCallbacks2C3492l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.l$b */
    /* loaded from: classes.dex */
    public class C3494b implements AbstractC3856c.AbstractC3857a {

        /* renamed from: a */
        private final C3876r f14033a;

        C3494b(C3876r c3876r) {
            ComponentCallbacks2C3492l.this = r1;
            this.f14033a = c3876r;
        }

        @Override // com.bumptech.glide.manager.AbstractC3856c.AbstractC3857a
        /* renamed from: a */
        public void mo13311a(boolean z) {
            if (z) {
                synchronized (ComponentCallbacks2C3492l.this) {
                    this.f14033a.m13262f();
                }
            }
        }
    }

    public ComponentCallbacks2C3492l(ComponentCallbacks2C3436c componentCallbacks2C3436c, AbstractC3867l abstractC3867l, AbstractC3875q abstractC3875q, Context context) {
        this(componentCallbacks2C3436c, abstractC3867l, abstractC3875q, new C3876r(), componentCallbacks2C3436c.m14185h(), context);
    }

    ComponentCallbacks2C3492l(ComponentCallbacks2C3436c componentCallbacks2C3436c, AbstractC3867l abstractC3867l, AbstractC3875q abstractC3875q, C3876r c3876r, AbstractC3858d abstractC3858d, Context context) {
        this.f14026i = new C3877s();
        RunnableC3493a runnableC3493a = new RunnableC3493a();
        this.f14027j = runnableC3493a;
        this.f14021d = componentCallbacks2C3436c;
        this.f14023f = abstractC3867l;
        this.f14025h = abstractC3875q;
        this.f14024g = c3876r;
        this.f14022e = context;
        AbstractC3856c mo13307a = abstractC3858d.mo13307a(context.getApplicationContext(), new C3494b(c3876r));
        this.f14028k = mo13307a;
        if (C3957k.m12943q()) {
            C3957k.m12939u(runnableC3493a);
        } else {
            abstractC3867l.mo13305a(this);
        }
        abstractC3867l.mo13305a(mo13307a);
        this.f14029l = new CopyOnWriteArrayList<>(componentCallbacks2C3436c.m14183j().m14159c());
        mo7566C(componentCallbacks2C3436c.m14183j().m14158d());
        componentCallbacks2C3436c.m14177p(this);
    }

    /* renamed from: F */
    private void m14001F(AbstractC3926i<?> abstractC3926i) {
        boolean m14002E = m14002E(abstractC3926i);
        AbstractC3908c mo13028j = abstractC3926i.mo13028j();
        if (m14002E || this.f14021d.m14176q(abstractC3926i) || mo13028j == null) {
            return;
        }
        abstractC3926i.mo13030e(null);
        mo13028j.clear();
    }

    /* renamed from: A */
    public synchronized void m14005A() {
        this.f14024g.m13263e();
    }

    /* renamed from: B */
    public synchronized void m14004B() {
        this.f14024g.m13261g();
    }

    /* renamed from: C */
    public synchronized void mo7566C(C3912f c3912f) {
        this.f14030m = c3912f.clone().mo7632b();
    }

    /* renamed from: D */
    public synchronized void m14003D(AbstractC3926i<?> abstractC3926i, AbstractC3908c abstractC3908c) {
        this.f14026i.m13257m(abstractC3926i);
        this.f14024g.m13260h(abstractC3908c);
    }

    /* renamed from: E */
    public synchronized boolean m14002E(AbstractC3926i<?> abstractC3926i) {
        AbstractC3908c mo13028j = abstractC3926i.mo13028j();
        if (mo13028j == null) {
            return true;
        }
        if (!this.f14024g.m13267a(mo13028j)) {
            return false;
        }
        this.f14026i.m13256n(abstractC3926i);
        abstractC3926i.mo13030e(null);
        return true;
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: a */
    public synchronized void mo13042a() {
        m14004B();
        this.f14026i.mo13042a();
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: b */
    public synchronized void mo13041b() {
        m14005A();
        this.f14026i.mo13041b();
    }

    /* renamed from: f */
    public <ResourceType> C3490k<ResourceType> mo7556f(Class<ResourceType> cls) {
        return new C3490k<>(this.f14021d, this, cls, this.f14022e);
    }

    /* renamed from: h */
    public C3490k<Bitmap> mo7555h() {
        return mo7556f(Bitmap.class).mo7597a(f14018a);
    }

    /* renamed from: m */
    public C3490k<Drawable> mo7554m() {
        return mo7556f(Drawable.class);
    }

    /* renamed from: n */
    public C3490k<C3831c> mo7553n() {
        return mo7556f(C3831c.class).mo7597a(f14019b);
    }

    /* renamed from: o */
    public void m14000o(AbstractC3926i<?> abstractC3926i) {
        if (abstractC3926i == null) {
            return;
        }
        m14001F(abstractC3926i);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    public synchronized void onDestroy() {
        this.f14026i.onDestroy();
        for (AbstractC3926i<?> abstractC3926i : this.f14026i.m13258h()) {
            m14000o(abstractC3926i);
        }
        this.f14026i.m13259f();
        this.f14024g.m13266b();
        this.f14023f.mo13304b(this);
        this.f14023f.mo13304b(this.f14028k);
        C3957k.m12938v(this.f14027j);
        this.f14021d.m14173t(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i != 60 || !this.f14031n) {
            return;
        }
        m13994z();
    }

    /* renamed from: p */
    public List<AbstractC3911e<Object>> m13999p() {
        return this.f14029l;
    }

    /* renamed from: q */
    public synchronized C3912f m13998q() {
        return this.f14030m;
    }

    /* renamed from: r */
    public <T> AbstractC3852m<?, T> m13997r(Class<T> cls) {
        return this.f14021d.m14183j().m14157e(cls);
    }

    /* renamed from: s */
    public synchronized boolean m13996s() {
        return this.f14024g.m13265c();
    }

    /* renamed from: t */
    public C3490k<Drawable> mo7552t(Uri uri) {
        return mo7554m().mo7622B0(uri);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f14024g + ", treeNode=" + this.f14025h + "}";
    }

    /* renamed from: u */
    public C3490k<Drawable> mo7551u(File file) {
        return mo7554m().mo7621C0(file);
    }

    /* renamed from: v */
    public C3490k<Drawable> mo7550v(Integer num) {
        return mo7554m().mo7620D0(num);
    }

    /* renamed from: w */
    public C3490k<Drawable> mo7549w(Object obj) {
        return mo7554m().mo7619E0(obj);
    }

    /* renamed from: x */
    public C3490k<Drawable> mo7548x(String str) {
        return mo7554m().mo7618F0(str);
    }

    /* renamed from: y */
    public synchronized void m13995y() {
        this.f14024g.m13264d();
    }

    /* renamed from: z */
    public synchronized void m13994z() {
        m13995y();
        for (ComponentCallbacks2C3492l componentCallbacks2C3492l : this.f14025h.mo13268a()) {
            componentCallbacks2C3492l.m13995y();
        }
    }
}
