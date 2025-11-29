package com.bumptech.glide.load.p275o;

import com.bumptech.glide.C3426e;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.AbstractC3480d;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.AbstractC3527m;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.RunnableC3598h;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3560a;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p281q.C3738c;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.g */
/* loaded from: classes.dex */
public final class C3597g<Transcode> {

    /* renamed from: a */
    private final List<AbstractC3689n.C3690a<?>> f14214a = new ArrayList();

    /* renamed from: b */
    private final List<AbstractC3519g> f14215b = new ArrayList();

    /* renamed from: c */
    private C3426e f14216c;

    /* renamed from: d */
    private Object f14217d;

    /* renamed from: e */
    private int f14218e;

    /* renamed from: f */
    private int f14219f;

    /* renamed from: g */
    private Class<?> f14220g;

    /* renamed from: h */
    private RunnableC3598h.AbstractC3603e f14221h;

    /* renamed from: i */
    private C3524j f14222i;

    /* renamed from: j */
    private Map<Class<?>, AbstractC3528n<?>> f14223j;

    /* renamed from: k */
    private Class<Transcode> f14224k;

    /* renamed from: l */
    private boolean f14225l;

    /* renamed from: m */
    private boolean f14226m;

    /* renamed from: n */
    private AbstractC3519g f14227n;

    /* renamed from: o */
    private EnumC3430h f14228o;

    /* renamed from: p */
    private AbstractC3609j f14229p;

    /* renamed from: q */
    private boolean f14230q;

    /* renamed from: r */
    private boolean f14231r;

    /* renamed from: a */
    public void mo13134a() {
        this.f14216c = null;
        this.f14217d = null;
        this.f14227n = null;
        this.f14220g = null;
        this.f14224k = null;
        this.f14222i = null;
        this.f14228o = null;
        this.f14223j = null;
        this.f14229p = null;
        this.f14214a.clear();
        this.f14225l = false;
        this.f14215b.clear();
        this.f14226m = false;
    }

    /* renamed from: b */
    public AbstractC3536b mo13135b() {
        return this.f14216c.mo12737b();
    }

    /* renamed from: c */
    public List<AbstractC3519g> mo13136c() {
        if (!this.f14226m) {
            this.f14226m = true;
            this.f14215b.clear();
            List<AbstractC3689n.C3690a<?>> mo13140g = mo13140g();
            int size = mo13140g.size();
            for (int i = 0; i < size; i++) {
                AbstractC3689n.C3690a<?> c3690a = mo13140g.get(i);
                if (!this.f14215b.contains(c3690a.f14453a)) {
                    this.f14215b.add(c3690a.f14453a);
                }
                for (int i2 = 0; i2 < c3690a.f14454b.size(); i2++) {
                    if (!this.f14215b.contains(c3690a.f14454b.get(i2))) {
                        this.f14215b.add(c3690a.f14454b.get(i2));
                    }
                }
            }
        }
        return this.f14215b;
    }

    /* renamed from: d */
    public AbstractC3560a mo13137d() {
        return this.f14221h.mo13174a();
    }

    /* renamed from: e */
    public AbstractC3609j mo13138e() {
        return this.f14229p;
    }

    /* renamed from: f */
    public int mo13139f() {
        return this.f14219f;
    }

    /* renamed from: g */
    public List<AbstractC3689n.C3690a<?>> mo13140g() {
        if (!this.f14225l) {
            this.f14225l = true;
            this.f14214a.clear();
            List mo12877i = this.f14216c.mo12744i().mo12877i(this.f14217d);
            int size = mo12877i.size();
            for (int i = 0; i < size; i++) {
                AbstractC3689n.C3690a<?> mo13256b = ((AbstractC3689n) mo12877i.get(i)).mo13256b(this.f14217d, this.f14218e, this.f14219f, this.f14222i);
                if (mo13256b != null) {
                    this.f14214a.add(mo13256b);
                }
            }
        }
        return this.f14214a;
    }

    /* renamed from: h */
    public <Data> C3637t<Data, ?, Transcode> mo13141h(Class<Data> cls) {
        return this.f14216c.mo12744i().mo12876h(cls, this.f14220g, this.f14224k);
    }

    /* renamed from: i */
    public Class<?> mo13142i() {
        return this.f14217d.getClass();
    }

    /* renamed from: j */
    public List<AbstractC3689n<File, ?>> mo13143j(File file) {
        return this.f14216c.mo12744i().mo12877i(file);
    }

    /* renamed from: k */
    public C3524j mo13144k() {
        return this.f14222i;
    }

    /* renamed from: l */
    public EnumC3430h mo13145l() {
        return this.f14228o;
    }

    /* renamed from: m */
    public List<Class<?>> mo13146m() {
        return this.f14216c.mo12744i().mo12878j(this.f14217d.getClass(), this.f14220g, this.f14224k);
    }

    /* renamed from: n */
    public <Z> AbstractC3527m<Z> mo13147n(AbstractC3640v<Z> abstractC3640v) {
        return this.f14216c.mo12744i().mo12879k(abstractC3640v);
    }

    /* renamed from: o */
    public AbstractC3519g mo13148o() {
        return this.f14227n;
    }

    /* renamed from: p */
    public <X> AbstractC3480d<X> mo13149p(X x) {
        return this.f14216c.mo12744i().mo12881m(x);
    }

    /* renamed from: q */
    public Class<?> mo13150q() {
        return (Class<Transcode>) this.f14224k;
    }

    /* renamed from: r */
    public <Z> AbstractC3528n<Z> mo13151r(Class<Z> cls) {
        AbstractC3528n<Z> abstractC3528n = (AbstractC3528n<Z>) this.f14223j.get(cls);
        if (abstractC3528n == null) {
            Iterator<Map.Entry<Class<?>, AbstractC3528n<?>>> it = this.f14223j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, AbstractC3528n<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    abstractC3528n = (AbstractC3528n<Z>) next.getValue();
                    break;
                }
            }
        }
        if (abstractC3528n == null) {
            if (!this.f14223j.isEmpty() || !this.f14230q) {
                return C3738c.m16640b();
            }
            throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        }
        return abstractC3528n;
    }

    /* renamed from: s */
    public int mo13152s() {
        return this.f14218e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public boolean mo13153t(Class<?> cls) {
        return mo13141h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public <R> void mo13154u(C3426e c3426e, Object obj, AbstractC3519g abstractC3519g, int i, int i2, AbstractC3609j abstractC3609j, Class<?> cls, Class<R> cls2, EnumC3430h enumC3430h, C3524j c3524j, Map<Class<?>, AbstractC3528n<?>> map, boolean z, boolean z2, RunnableC3598h.AbstractC3603e abstractC3603e) {
        this.f14216c = c3426e;
        this.f14217d = obj;
        this.f14227n = abstractC3519g;
        this.f14218e = i;
        this.f14219f = i2;
        this.f14229p = abstractC3609j;
        this.f14220g = cls;
        this.f14221h = abstractC3603e;
        this.f14224k = cls2;
        this.f14228o = enumC3430h;
        this.f14222i = c3524j;
        this.f14223j = map;
        this.f14230q = z;
        this.f14231r = z2;
    }

    /* renamed from: v */
    public boolean mo13155v(AbstractC3640v<?> abstractC3640v) {
        return this.f14216c.mo12744i().mo12882n(abstractC3640v);
    }

    /* renamed from: w */
    public boolean mo13156w() {
        return this.f14231r;
    }

    /* renamed from: x */
    public boolean mo13157x(AbstractC3519g abstractC3519g) {
        List<AbstractC3689n.C3690a<?>> mo13140g = mo13140g();
        int size = mo13140g.size();
        for (int i = 0; i < size; i++) {
            if (mo13140g.get(i).f14453a.equals(abstractC3519g)) {
                return true;
            }
        }
        return false;
    }
}
