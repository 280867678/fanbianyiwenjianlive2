package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.p279o.AbstractC3700j;
import com.bumptech.glide.load.p285q.p290h.C3904c;
import com.bumptech.glide.manager.AbstractC3929c;
import com.bumptech.glide.manager.AbstractC3931d;
import com.bumptech.glide.manager.AbstractC3940l;
import com.bumptech.glide.manager.AbstractC3941m;
import com.bumptech.glide.manager.AbstractC3948q;
import com.bumptech.glide.manager.C3949r;
import com.bumptech.glide.manager.C3950s;
import com.bumptech.glide.p296r.AbstractC3981c;
import com.bumptech.glide.p296r.AbstractC3984e;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p296r.p297j.AbstractC3999i;
import com.bumptech.glide.p300t.C4030k;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.bumptech.glide.l */
/* loaded from: classes.dex */
public class ComponentCallbacks2C3565l implements ComponentCallbacks2, AbstractC3941m {

    /* renamed from: a */
    private static final C3985f f14191a = C3985f.m13993r0(Bitmap.class).mo8446Q();

    /* renamed from: b */
    private static final C3985f f14192b = C3985f.m13993r0(C3904c.class).mo8446Q();

    /* renamed from: c */
    private static final C3985f f14193c = C3985f.m13992s0(AbstractC3700j.f14461c).mo8405d0(EnumC3521h.LOW).mo8388k0(true);

    /* renamed from: d */
    protected final ComponentCallbacks2C3509c f14194d;

    /* renamed from: e */
    protected final Context f14195e;

    /* renamed from: f */
    final AbstractC3940l f14196f;

    /* renamed from: g */
    private final C3949r f14197g;

    /* renamed from: h */
    private final AbstractC3948q f14198h;

    /* renamed from: i */
    private final C3950s f14199i;

    /* renamed from: j */
    private final Runnable f14200j;

    /* renamed from: k */
    private final AbstractC3929c f14201k;

    /* renamed from: l */
    private final CopyOnWriteArrayList<AbstractC3984e<Object>> f14202l;

    /* renamed from: m */
    private C3985f f14203m;

    /* renamed from: n */
    private boolean f14204n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.l$a */
    /* loaded from: classes.dex */
    public class RunnableC3566a implements Runnable {
        RunnableC3566a() {
            ComponentCallbacks2C3565l.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C3565l componentCallbacks2C3565l = ComponentCallbacks2C3565l.this;
            componentCallbacks2C3565l.f14196f.mo14216a(componentCallbacks2C3565l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.l$b */
    /* loaded from: classes.dex */
    public class C3567b implements AbstractC3929c.AbstractC3930a {

        /* renamed from: a */
        private final C3949r f14206a;

        C3567b(C3949r c3949r) {
            ComponentCallbacks2C3565l.this = r1;
            this.f14206a = c3949r;
        }

        @Override // com.bumptech.glide.manager.AbstractC3929c.AbstractC3930a
        /* renamed from: a */
        public void mo14222a(boolean z) {
            if (z) {
                synchronized (ComponentCallbacks2C3565l.this) {
                    this.f14206a.m14173f();
                }
            }
        }
    }

    public ComponentCallbacks2C3565l(ComponentCallbacks2C3509c componentCallbacks2C3509c, AbstractC3940l abstractC3940l, AbstractC3948q abstractC3948q, Context context) {
        this(componentCallbacks2C3509c, abstractC3940l, abstractC3948q, new C3949r(), componentCallbacks2C3509c.m15096h(), context);
    }

    ComponentCallbacks2C3565l(ComponentCallbacks2C3509c componentCallbacks2C3509c, AbstractC3940l abstractC3940l, AbstractC3948q abstractC3948q, C3949r c3949r, AbstractC3931d abstractC3931d, Context context) {
        this.f14199i = new C3950s();
        RunnableC3566a runnableC3566a = new RunnableC3566a();
        this.f14200j = runnableC3566a;
        this.f14194d = componentCallbacks2C3509c;
        this.f14196f = abstractC3940l;
        this.f14198h = abstractC3948q;
        this.f14197g = c3949r;
        this.f14195e = context;
        AbstractC3929c mo14218a = abstractC3931d.mo14218a(context.getApplicationContext(), new C3567b(c3949r));
        this.f14201k = mo14218a;
        if (C4030k.m13854q()) {
            C4030k.m13850u(runnableC3566a);
        } else {
            abstractC3940l.mo14216a(this);
        }
        abstractC3940l.mo14216a(mo14218a);
        this.f14202l = new CopyOnWriteArrayList<>(componentCallbacks2C3509c.m15094j().m15070c());
        mo8376D(componentCallbacks2C3509c.m15094j().m15069d());
        componentCallbacks2C3509c.m15088p(this);
    }

    /* renamed from: G */
    private void m14912G(AbstractC3999i<?> abstractC3999i) {
        boolean m14913F = m14913F(abstractC3999i);
        AbstractC3981c mo13939j = abstractC3999i.mo13939j();
        if (m14913F || this.f14194d.m15087q(abstractC3999i) || mo13939j == null) {
            return;
        }
        abstractC3999i.mo13941e(null);
        mo13939j.clear();
    }

    /* renamed from: A */
    public synchronized void m14916A() {
        this.f14197g.m14174e();
    }

    /* renamed from: B */
    public synchronized void m14915B() {
        this.f14197g.m14172g();
    }

    /* renamed from: C */
    public synchronized ComponentCallbacks2C3565l mo8377C(C3985f c3985f) {
        mo8376D(c3985f);
        return this;
    }

    /* renamed from: D */
    public synchronized void mo8376D(C3985f c3985f) {
        this.f14203m = c3985f.clone().mo8444b();
    }

    /* renamed from: E */
    public synchronized void m14914E(AbstractC3999i<?> abstractC3999i, AbstractC3981c abstractC3981c) {
        this.f14199i.m14168m(abstractC3999i);
        this.f14197g.m14171h(abstractC3981c);
    }

    /* renamed from: F */
    public synchronized boolean m14913F(AbstractC3999i<?> abstractC3999i) {
        AbstractC3981c mo13939j = abstractC3999i.mo13939j();
        if (mo13939j == null) {
            return true;
        }
        if (!this.f14197g.m14178a(mo13939j)) {
            return false;
        }
        this.f14199i.m14167n(abstractC3999i);
        abstractC3999i.mo13941e(null);
        return true;
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: a */
    public synchronized void mo13953a() {
        m14916A();
        this.f14199i.mo13953a();
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: b */
    public synchronized void mo13952b() {
        m14915B();
        this.f14199i.mo13952b();
    }

    /* renamed from: f */
    public <ResourceType> C3563k<ResourceType> mo8365f(Class<ResourceType> cls) {
        return new C3563k<>(this.f14194d, this, cls, this.f14195e);
    }

    /* renamed from: h */
    public C3563k<Bitmap> mo8364h() {
        return mo8365f(Bitmap.class).mo8413a(f14191a);
    }

    /* renamed from: m */
    public C3563k<Drawable> mo8363m() {
        return mo8365f(Drawable.class);
    }

    /* renamed from: n */
    public C3563k<C3904c> mo8362n() {
        return mo8365f(C3904c.class).mo8413a(f14192b);
    }

    /* renamed from: o */
    public void m14911o(AbstractC3999i<?> abstractC3999i) {
        if (abstractC3999i == null) {
            return;
        }
        m14912G(abstractC3999i);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    public synchronized void onDestroy() {
        this.f14199i.onDestroy();
        for (AbstractC3999i<?> abstractC3999i : this.f14199i.m14169h()) {
            m14911o(abstractC3999i);
        }
        this.f14199i.m14170f();
        this.f14197g.m14177b();
        this.f14196f.mo14215b(this);
        this.f14196f.mo14215b(this.f14201k);
        C4030k.m13849v(this.f14200j);
        this.f14194d.m15084t(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i != 60 || !this.f14204n) {
            return;
        }
        m14905z();
    }

    /* renamed from: p */
    public List<AbstractC3984e<Object>> m14910p() {
        return this.f14202l;
    }

    /* renamed from: q */
    public synchronized C3985f m14909q() {
        return this.f14203m;
    }

    /* renamed from: r */
    public <T> AbstractC3925m<?, T> m14908r(Class<T> cls) {
        return this.f14194d.m15094j().m15068e(cls);
    }

    /* renamed from: s */
    public synchronized boolean m14907s() {
        return this.f14197g.m14176c();
    }

    /* renamed from: t */
    public C3563k<Drawable> mo8361t(Uri uri) {
        return mo8363m().mo8435D0(uri);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f14197g + ", treeNode=" + this.f14198h + "}";
    }

    /* renamed from: u */
    public C3563k<Drawable> mo8360u(File file) {
        return mo8363m().mo8434E0(file);
    }

    /* renamed from: v */
    public C3563k<Drawable> mo8359v(Integer num) {
        return mo8363m().mo8433F0(num);
    }

    /* renamed from: w */
    public C3563k<Drawable> mo8358w(Object obj) {
        return mo8363m().mo8432G0(obj);
    }

    /* renamed from: x */
    public C3563k<Drawable> mo8357x(String str) {
        return mo8363m().mo8431H0(str);
    }

    /* renamed from: y */
    public synchronized void m14906y() {
        this.f14197g.m14175d();
    }

    /* renamed from: z */
    public synchronized void m14905z() {
        m14906y();
        for (ComponentCallbacks2C3565l componentCallbacks2C3565l : this.f14198h.mo14179a()) {
            componentCallbacks2C3565l.m14906y();
        }
    }
}
