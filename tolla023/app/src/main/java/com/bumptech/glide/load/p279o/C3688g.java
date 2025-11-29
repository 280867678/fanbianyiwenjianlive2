package com.bumptech.glide.load.p279o;

import com.bumptech.glide.C3517e;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.AbstractC3571d;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.AbstractC3618m;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.RunnableC3689h;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3651a;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p285q.C3829c;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.g */
/* loaded from: classes.dex */
public final class C3688g<Transcode> {

    /* renamed from: a */
    private final List<AbstractC3780n.C3781a<?>> f14393a = new ArrayList();

    /* renamed from: b */
    private final List<AbstractC3610g> f14394b = new ArrayList();

    /* renamed from: c */
    private C3517e f14395c;

    /* renamed from: d */
    private Object f14396d;

    /* renamed from: e */
    private int f14397e;

    /* renamed from: f */
    private int f14398f;

    /* renamed from: g */
    private Class<?> f14399g;

    /* renamed from: h */
    private RunnableC3689h.AbstractC3694e f14400h;

    /* renamed from: i */
    private C3615j f14401i;

    /* renamed from: j */
    private Map<Class<?>, AbstractC3619n<?>> f14402j;

    /* renamed from: k */
    private Class<Transcode> f14403k;

    /* renamed from: l */
    private boolean f14404l;

    /* renamed from: m */
    private boolean f14405m;

    /* renamed from: n */
    private AbstractC3610g f14406n;

    /* renamed from: o */
    private EnumC3521h f14407o;

    /* renamed from: p */
    private AbstractC3700j f14408p;

    /* renamed from: q */
    private boolean f14409q;

    /* renamed from: r */
    private boolean f14410r;

    /* renamed from: a */
    public void m14702a() {
        this.f14395c = null;
        this.f14396d = null;
        this.f14406n = null;
        this.f14399g = null;
        this.f14403k = null;
        this.f14401i = null;
        this.f14407o = null;
        this.f14402j = null;
        this.f14408p = null;
        this.f14393a.clear();
        this.f14404l = false;
        this.f14394b.clear();
        this.f14405m = false;
    }

    /* renamed from: b */
    public AbstractC3627b m14701b() {
        return this.f14395c.m15071b();
    }

    /* renamed from: c */
    public List<AbstractC3610g> m14700c() {
        if (!this.f14405m) {
            this.f14405m = true;
            this.f14394b.clear();
            List<AbstractC3780n.C3781a<?>> m14696g = m14696g();
            int size = m14696g.size();
            for (int i = 0; i < size; i++) {
                AbstractC3780n.C3781a<?> c3781a = m14696g.get(i);
                if (!this.f14394b.contains(c3781a.f14632a)) {
                    this.f14394b.add(c3781a.f14632a);
                }
                for (int i2 = 0; i2 < c3781a.f14633b.size(); i2++) {
                    if (!this.f14394b.contains(c3781a.f14633b.get(i2))) {
                        this.f14394b.add(c3781a.f14633b.get(i2));
                    }
                }
            }
        }
        return this.f14394b;
    }

    /* renamed from: d */
    public AbstractC3651a m14699d() {
        return this.f14400h.mo14623a();
    }

    /* renamed from: e */
    public AbstractC3700j m14698e() {
        return this.f14408p;
    }

    /* renamed from: f */
    public int m14697f() {
        return this.f14398f;
    }

    /* renamed from: g */
    public List<AbstractC3780n.C3781a<?>> m14696g() {
        if (!this.f14404l) {
            this.f14404l = true;
            this.f14393a.clear();
            List m14944i = this.f14395c.m15064i().m14944i(this.f14396d);
            int size = m14944i.size();
            for (int i = 0; i < size; i++) {
                AbstractC3780n.C3781a<?> mo8352b = ((AbstractC3780n) m14944i.get(i)).mo8352b(this.f14396d, this.f14397e, this.f14398f, this.f14401i);
                if (mo8352b != null) {
                    this.f14393a.add(mo8352b);
                }
            }
        }
        return this.f14393a;
    }

    /* renamed from: h */
    public <Data> C3728t<Data, ?, Transcode> m14695h(Class<Data> cls) {
        return this.f14395c.m15064i().m14945h(cls, this.f14399g, this.f14403k);
    }

    /* renamed from: i */
    public Class<?> m14694i() {
        return this.f14396d.getClass();
    }

    /* renamed from: j */
    public List<AbstractC3780n<File, ?>> m14693j(File file) {
        return this.f14395c.m15064i().m14944i(file);
    }

    /* renamed from: k */
    public C3615j m14692k() {
        return this.f14401i;
    }

    /* renamed from: l */
    public EnumC3521h m14691l() {
        return this.f14407o;
    }

    /* renamed from: m */
    public List<Class<?>> m14690m() {
        return this.f14395c.m15064i().m14943j(this.f14396d.getClass(), this.f14399g, this.f14403k);
    }

    /* renamed from: n */
    public <Z> AbstractC3618m<Z> m14689n(AbstractC3731v<Z> abstractC3731v) {
        return this.f14395c.m15064i().m14942k(abstractC3731v);
    }

    /* renamed from: o */
    public AbstractC3610g m14688o() {
        return this.f14406n;
    }

    /* renamed from: p */
    public <X> AbstractC3571d<X> m14687p(X x) {
        return this.f14395c.m15064i().m14940m(x);
    }

    /* renamed from: q */
    public Class<?> m14686q() {
        return (Class<Transcode>) this.f14403k;
    }

    /* renamed from: r */
    public <Z> AbstractC3619n<Z> m14685r(Class<Z> cls) {
        AbstractC3619n<Z> abstractC3619n = (AbstractC3619n<Z>) this.f14402j.get(cls);
        if (abstractC3619n == null) {
            Iterator<Map.Entry<Class<?>, AbstractC3619n<?>>> it = this.f14402j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, AbstractC3619n<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    abstractC3619n = (AbstractC3619n<Z>) next.getValue();
                    break;
                }
            }
        }
        if (abstractC3619n == null) {
            if (!this.f14402j.isEmpty() || !this.f14409q) {
                return C3829c.m14457b();
            }
            throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        }
        return abstractC3619n;
    }

    /* renamed from: s */
    public int m14684s() {
        return this.f14397e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public boolean m14683t(Class<?> cls) {
        return m14695h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public <R> void m14682u(C3517e c3517e, Object obj, AbstractC3610g abstractC3610g, int i, int i2, AbstractC3700j abstractC3700j, Class<?> cls, Class<R> cls2, EnumC3521h enumC3521h, C3615j c3615j, Map<Class<?>, AbstractC3619n<?>> map, boolean z, boolean z2, RunnableC3689h.AbstractC3694e abstractC3694e) {
        this.f14395c = c3517e;
        this.f14396d = obj;
        this.f14406n = abstractC3610g;
        this.f14397e = i;
        this.f14398f = i2;
        this.f14408p = abstractC3700j;
        this.f14399g = cls;
        this.f14400h = abstractC3694e;
        this.f14403k = cls2;
        this.f14407o = enumC3521h;
        this.f14401i = c3615j;
        this.f14402j = map;
        this.f14409q = z;
        this.f14410r = z2;
    }

    /* renamed from: v */
    public boolean m14681v(AbstractC3731v<?> abstractC3731v) {
        return this.f14395c.m15064i().m14939n(abstractC3731v);
    }

    /* renamed from: w */
    public boolean m14680w() {
        return this.f14410r;
    }

    /* renamed from: x */
    public boolean m14679x(AbstractC3610g abstractC3610g) {
        List<AbstractC3780n.C3781a<?>> m14696g = m14696g();
        int size = m14696g.size();
        for (int i = 0; i < size; i++) {
            if (m14696g.get(i).f14632a.equals(abstractC3610g)) {
                return true;
            }
        }
        return false;
    }
}
