package com.bumptech.glide.load.p274o;

import com.bumptech.glide.C3444e;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.AbstractC3498d;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.AbstractC3545m;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.RunnableC3616h;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3578a;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p280q.C3756c;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.g */
/* loaded from: classes.dex */
public final class C3615g<Transcode> {

    /* renamed from: a */
    private final List<AbstractC3707n.C3708a<?>> f14220a = new ArrayList();

    /* renamed from: b */
    private final List<AbstractC3537g> f14221b = new ArrayList();

    /* renamed from: c */
    private C3444e f14222c;

    /* renamed from: d */
    private Object f14223d;

    /* renamed from: e */
    private int f14224e;

    /* renamed from: f */
    private int f14225f;

    /* renamed from: g */
    private Class<?> f14226g;

    /* renamed from: h */
    private RunnableC3616h.AbstractC3621e f14227h;

    /* renamed from: i */
    private C3542j f14228i;

    /* renamed from: j */
    private Map<Class<?>, AbstractC3546n<?>> f14229j;

    /* renamed from: k */
    private Class<Transcode> f14230k;

    /* renamed from: l */
    private boolean f14231l;

    /* renamed from: m */
    private boolean f14232m;

    /* renamed from: n */
    private AbstractC3537g f14233n;

    /* renamed from: o */
    private EnumC3448h f14234o;

    /* renamed from: p */
    private AbstractC3627j f14235p;

    /* renamed from: q */
    private boolean f14236q;

    /* renamed from: r */
    private boolean f14237r;

    /* renamed from: a */
    public void m13791a() {
        this.f14222c = null;
        this.f14223d = null;
        this.f14233n = null;
        this.f14226g = null;
        this.f14230k = null;
        this.f14228i = null;
        this.f14234o = null;
        this.f14229j = null;
        this.f14235p = null;
        this.f14220a.clear();
        this.f14231l = false;
        this.f14221b.clear();
        this.f14232m = false;
    }

    /* renamed from: b */
    public AbstractC3554b m13790b() {
        return this.f14222c.m14160b();
    }

    /* renamed from: c */
    public List<AbstractC3537g> m13789c() {
        if (!this.f14232m) {
            this.f14232m = true;
            this.f14221b.clear();
            List<AbstractC3707n.C3708a<?>> m13785g = m13785g();
            int size = m13785g.size();
            for (int i = 0; i < size; i++) {
                AbstractC3707n.C3708a<?> c3708a = m13785g.get(i);
                if (!this.f14221b.contains(c3708a.f14459a)) {
                    this.f14221b.add(c3708a.f14459a);
                }
                for (int i2 = 0; i2 < c3708a.f14460b.size(); i2++) {
                    if (!this.f14221b.contains(c3708a.f14460b.get(i2))) {
                        this.f14221b.add(c3708a.f14460b.get(i2));
                    }
                }
            }
        }
        return this.f14221b;
    }

    /* renamed from: d */
    public AbstractC3578a m13788d() {
        return this.f14227h.mo13712a();
    }

    /* renamed from: e */
    public AbstractC3627j m13787e() {
        return this.f14235p;
    }

    /* renamed from: f */
    public int m13786f() {
        return this.f14225f;
    }

    /* renamed from: g */
    public List<AbstractC3707n.C3708a<?>> m13785g() {
        if (!this.f14231l) {
            this.f14231l = true;
            this.f14220a.clear();
            List m14033i = this.f14222c.m14153i().m14033i(this.f14223d);
            int size = m14033i.size();
            for (int i = 0; i < size; i++) {
                AbstractC3707n.C3708a<?> mo7543b = ((AbstractC3707n) m14033i.get(i)).mo7543b(this.f14223d, this.f14224e, this.f14225f, this.f14228i);
                if (mo7543b != null) {
                    this.f14220a.add(mo7543b);
                }
            }
        }
        return this.f14220a;
    }

    /* renamed from: h */
    public <Data> C3655t<Data, ?, Transcode> m13784h(Class<Data> cls) {
        return this.f14222c.m14153i().m14034h(cls, this.f14226g, this.f14230k);
    }

    /* renamed from: i */
    public Class<?> m13783i() {
        return this.f14223d.getClass();
    }

    /* renamed from: j */
    public List<AbstractC3707n<File, ?>> m13782j(File file) {
        return this.f14222c.m14153i().m14033i(file);
    }

    /* renamed from: k */
    public C3542j m13781k() {
        return this.f14228i;
    }

    /* renamed from: l */
    public EnumC3448h m13780l() {
        return this.f14234o;
    }

    /* renamed from: m */
    public List<Class<?>> m13779m() {
        return this.f14222c.m14153i().m14032j(this.f14223d.getClass(), this.f14226g, this.f14230k);
    }

    /* renamed from: n */
    public <Z> AbstractC3545m<Z> m13778n(AbstractC3658v<Z> abstractC3658v) {
        return this.f14222c.m14153i().m14031k(abstractC3658v);
    }

    /* renamed from: o */
    public AbstractC3537g m13777o() {
        return this.f14233n;
    }

    /* renamed from: p */
    public <X> AbstractC3498d<X> m13776p(X x) {
        return this.f14222c.m14153i().m14029m(x);
    }

    /* renamed from: q */
    public Class<?> m13775q() {
        return (Class<Transcode>) this.f14230k;
    }

    /* renamed from: r */
    public <Z> AbstractC3546n<Z> m13774r(Class<Z> cls) {
        AbstractC3546n<Z> abstractC3546n = (AbstractC3546n<Z>) this.f14229j.get(cls);
        if (abstractC3546n == null) {
            Iterator<Map.Entry<Class<?>, AbstractC3546n<?>>> it = this.f14229j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, AbstractC3546n<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    abstractC3546n = (AbstractC3546n<Z>) next.getValue();
                    break;
                }
            }
        }
        if (abstractC3546n == null) {
            if (!this.f14229j.isEmpty() || !this.f14236q) {
                return C3756c.m13546b();
            }
            throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        }
        return abstractC3546n;
    }

    /* renamed from: s */
    public int m13773s() {
        return this.f14224e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public boolean m13772t(Class<?> cls) {
        return m13784h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public <R> void m13771u(C3444e c3444e, Object obj, AbstractC3537g abstractC3537g, int i, int i2, AbstractC3627j abstractC3627j, Class<?> cls, Class<R> cls2, EnumC3448h enumC3448h, C3542j c3542j, Map<Class<?>, AbstractC3546n<?>> map, boolean z, boolean z2, RunnableC3616h.AbstractC3621e abstractC3621e) {
        this.f14222c = c3444e;
        this.f14223d = obj;
        this.f14233n = abstractC3537g;
        this.f14224e = i;
        this.f14225f = i2;
        this.f14235p = abstractC3627j;
        this.f14226g = cls;
        this.f14227h = abstractC3621e;
        this.f14230k = cls2;
        this.f14234o = enumC3448h;
        this.f14228i = c3542j;
        this.f14229j = map;
        this.f14236q = z;
        this.f14237r = z2;
    }

    /* renamed from: v */
    public boolean m13770v(AbstractC3658v<?> abstractC3658v) {
        return this.f14222c.m14153i().m14028n(abstractC3658v);
    }

    /* renamed from: w */
    public boolean m13769w() {
        return this.f14237r;
    }

    /* renamed from: x */
    public boolean m13768x(AbstractC3537g abstractC3537g) {
        List<AbstractC3707n.C3708a<?>> m13785g = m13785g();
        int size = m13785g.size();
        for (int i = 0; i < size; i++) {
            if (m13785g.get(i).f14459a.equals(abstractC3537g)) {
                return true;
            }
        }
        return false;
    }
}
