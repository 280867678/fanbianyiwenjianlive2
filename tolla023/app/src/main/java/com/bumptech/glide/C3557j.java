package com.bumptech.glide;

import com.bumptech.glide.load.AbstractC3571d;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.AbstractC3618m;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.AbstractC3578e;
import com.bumptech.glide.load.data.C3580f;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.C3698i;
import com.bumptech.glide.load.p279o.C3728t;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p283p.AbstractC3782o;
import com.bumptech.glide.load.p283p.C3783p;
import com.bumptech.glide.load.p285q.p291i.AbstractC3921e;
import com.bumptech.glide.load.p285q.p291i.C3922f;
import com.bumptech.glide.p295q.C3970a;
import com.bumptech.glide.p295q.C3972b;
import com.bumptech.glide.p295q.C3973c;
import com.bumptech.glide.p295q.C3974d;
import com.bumptech.glide.p295q.C3975e;
import com.bumptech.glide.p295q.C3977f;
import com.bumptech.glide.p300t.p301l.C4032a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p037k.AbstractC1086e;

/* renamed from: com.bumptech.glide.j */
/* loaded from: classes.dex */
public class C3557j {

    /* renamed from: a */
    private final C3783p f14164a;

    /* renamed from: j */
    private final AbstractC1086e<List<Throwable>> f14173j;

    /* renamed from: h */
    private final C3974d f14171h = new C3974d();

    /* renamed from: i */
    private final C3973c f14172i = new C3973c();

    /* renamed from: b */
    private final C3970a f14165b = new C3970a();

    /* renamed from: c */
    private final C3975e f14166c = new C3975e();

    /* renamed from: d */
    private final C3977f f14167d = new C3977f();

    /* renamed from: e */
    private final C3580f f14168e = new C3580f();

    /* renamed from: f */
    private final C3922f f14169f = new C3922f();

    /* renamed from: g */
    private final C3972b f14170g = new C3972b();

    /* renamed from: com.bumptech.glide.j$a */
    /* loaded from: classes.dex */
    public static class C3558a extends RuntimeException {
        public C3558a(String str) {
            super(str);
        }
    }

    /* renamed from: com.bumptech.glide.j$b */
    /* loaded from: classes.dex */
    public static final class C3559b extends C3558a {
        public C3559b() {
            super("Failed to find image header parser.");
        }
    }

    /* renamed from: com.bumptech.glide.j$c */
    /* loaded from: classes.dex */
    public static class C3560c extends C3558a {
        public C3560c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public C3560c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> C3560c(M m, List<AbstractC3780n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }
    }

    /* renamed from: com.bumptech.glide.j$d */
    /* loaded from: classes.dex */
    public static class C3561d extends C3558a {
        public C3561d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* renamed from: com.bumptech.glide.j$e */
    /* loaded from: classes.dex */
    public static class C3562e extends C3558a {
        public C3562e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public C3557j() {
        AbstractC1086e<List<Throwable>> m13843e = C4032a.m13843e();
        this.f14173j = m13843e;
        this.f14164a = new C3783p(m13843e);
        m14931v(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    /* renamed from: f */
    private <Data, TResource, Transcode> List<C3698i<Data, TResource, Transcode>> m14947f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f14166c.m14046d(cls, cls2)) {
            for (Class cls5 : this.f14169f.m14247b(cls4, cls3)) {
                arrayList.add(new C3698i(cls, cls4, cls5, this.f14166c.m14048b(cls, cls4), this.f14169f.m14248a(cls4, cls5), this.f14173j));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public <Data> C3557j m14952a(Class<Data> cls, AbstractC3571d<Data> abstractC3571d) {
        this.f14165b.m14060a(cls, abstractC3571d);
        return this;
    }

    /* renamed from: b */
    public <TResource> C3557j m14951b(Class<TResource> cls, AbstractC3618m<TResource> abstractC3618m) {
        this.f14167d.m14042a(cls, abstractC3618m);
        return this;
    }

    /* renamed from: c */
    public <Data, TResource> C3557j m14950c(Class<Data> cls, Class<TResource> cls2, AbstractC3617l<Data, TResource> abstractC3617l) {
        m14948e("legacy_append", cls, cls2, abstractC3617l);
        return this;
    }

    /* renamed from: d */
    public <Model, Data> C3557j m14949d(Class<Model> cls, Class<Data> cls2, AbstractC3782o<Model, Data> abstractC3782o) {
        this.f14164a.m14512a(cls, cls2, abstractC3782o);
        return this;
    }

    /* renamed from: e */
    public <Data, TResource> C3557j m14948e(String str, Class<Data> cls, Class<TResource> cls2, AbstractC3617l<Data, TResource> abstractC3617l) {
        this.f14166c.m14049a(str, abstractC3617l, cls, cls2);
        return this;
    }

    /* renamed from: g */
    public List<ImageHeaderParser> m14946g() {
        List<ImageHeaderParser> m14056b = this.f14170g.m14056b();
        if (!m14056b.isEmpty()) {
            return m14056b;
        }
        throw new C3559b();
    }

    /* renamed from: h */
    public <Data, TResource, Transcode> C3728t<Data, TResource, Transcode> m14945h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C3728t<Data, TResource, Transcode> m14055a = this.f14172i.m14055a(cls, cls2, cls3);
        if (this.f14172i.m14053c(m14055a)) {
            return null;
        }
        if (m14055a == null) {
            List<C3698i<Data, TResource, Transcode>> m14947f = m14947f(cls, cls2, cls3);
            m14055a = m14947f.isEmpty() ? null : new C3728t<>(cls, cls2, cls3, m14947f, this.f14173j);
            this.f14172i.m14052d(cls, cls2, cls3, m14055a);
        }
        return m14055a;
    }

    /* renamed from: i */
    public <Model> List<AbstractC3780n<Model, ?>> m14944i(Model model) {
        return this.f14164a.m14509d(model);
    }

    /* renamed from: j */
    public <Model, TResource, Transcode> List<Class<?>> m14943j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> m14051a = this.f14171h.m14051a(cls, cls2, cls3);
        if (m14051a == null) {
            m14051a = new ArrayList<>();
            for (Class<?> cls4 : this.f14164a.m14510c(cls)) {
                for (Class<?> cls5 : this.f14166c.m14046d(cls4, cls2)) {
                    if (!this.f14169f.m14247b(cls5, cls3).isEmpty() && !m14051a.contains(cls5)) {
                        m14051a.add(cls5);
                    }
                }
            }
            this.f14171h.m14050b(cls, cls2, cls3, Collections.unmodifiableList(m14051a));
        }
        return m14051a;
    }

    /* renamed from: k */
    public <X> AbstractC3618m<X> m14942k(AbstractC3731v<X> abstractC3731v) {
        AbstractC3618m<X> m14041b = this.f14167d.m14041b(abstractC3731v.mo14280c());
        if (m14041b != null) {
            return m14041b;
        }
        throw new C3561d(abstractC3731v.mo14280c());
    }

    /* renamed from: l */
    public <X> AbstractC3578e<X> m14941l(X x) {
        return this.f14168e.m14896a(x);
    }

    /* renamed from: m */
    public <X> AbstractC3571d<X> m14940m(X x) {
        AbstractC3571d<X> m14059b = this.f14165b.m14059b(x.getClass());
        if (m14059b != null) {
            return m14059b;
        }
        throw new C3562e(x.getClass());
    }

    /* renamed from: n */
    public boolean m14939n(AbstractC3731v<?> abstractC3731v) {
        return this.f14167d.m14041b(abstractC3731v.mo14280c()) != null;
    }

    /* renamed from: o */
    public <TResource> C3557j m14938o(Class<TResource> cls, AbstractC3618m<TResource> abstractC3618m) {
        this.f14167d.m14040c(cls, abstractC3618m);
        return this;
    }

    /* renamed from: p */
    public <Data, TResource> C3557j m14937p(Class<Data> cls, Class<TResource> cls2, AbstractC3617l<Data, TResource> abstractC3617l) {
        m14935r("legacy_prepend_all", cls, cls2, abstractC3617l);
        return this;
    }

    /* renamed from: q */
    public <Model, Data> C3557j m14936q(Class<Model> cls, Class<Data> cls2, AbstractC3782o<Model, Data> abstractC3782o) {
        this.f14164a.m14507f(cls, cls2, abstractC3782o);
        return this;
    }

    /* renamed from: r */
    public <Data, TResource> C3557j m14935r(String str, Class<Data> cls, Class<TResource> cls2, AbstractC3617l<Data, TResource> abstractC3617l) {
        this.f14166c.m14045e(str, abstractC3617l, cls, cls2);
        return this;
    }

    /* renamed from: s */
    public C3557j m14934s(ImageHeaderParser imageHeaderParser) {
        this.f14170g.m14057a(imageHeaderParser);
        return this;
    }

    /* renamed from: t */
    public C3557j m14933t(AbstractC3578e.AbstractC3579a<?> abstractC3579a) {
        this.f14168e.m14895b(abstractC3579a);
        return this;
    }

    /* renamed from: u */
    public <TResource, Transcode> C3557j m14932u(Class<TResource> cls, Class<Transcode> cls2, AbstractC3921e<TResource, Transcode> abstractC3921e) {
        this.f14169f.m14246c(cls, cls2, abstractC3921e);
        return this;
    }

    /* renamed from: v */
    public final C3557j m14931v(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        for (String str : list) {
            arrayList.add(str);
        }
        arrayList.add("legacy_append");
        this.f14166c.m14044f(arrayList);
        return this;
    }
}
