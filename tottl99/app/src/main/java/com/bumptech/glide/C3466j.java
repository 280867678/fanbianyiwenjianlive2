package com.bumptech.glide;

import com.bumptech.glide.load.AbstractC3480d;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.AbstractC3527m;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.AbstractC3487e;
import com.bumptech.glide.load.data.C3489f;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.C3607i;
import com.bumptech.glide.load.p275o.C3637t;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p279p.AbstractC3691o;
import com.bumptech.glide.load.p279p.C3692p;
import com.bumptech.glide.load.p281q.p287i.AbstractC3830e;
import com.bumptech.glide.load.p281q.p287i.C3831f;
import com.bumptech.glide.p291q.C3879a;
import com.bumptech.glide.p291q.C3881b;
import com.bumptech.glide.p291q.C3882c;
import com.bumptech.glide.p291q.C3883d;
import com.bumptech.glide.p291q.C3884e;
import com.bumptech.glide.p291q.C3886f;
import com.bumptech.glide.p296t.p297l.C3941a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p037k.AbstractC1060e;

/* renamed from: com.bumptech.glide.j */
/* loaded from: classes.dex */
public class C3466j {

    /* renamed from: a */
    private final C3692p f13985a;

    /* renamed from: j */
    private final AbstractC1060e<List<Throwable>> f13994j;

    /* renamed from: h */
    private final C3883d f13992h = new C3883d();

    /* renamed from: i */
    private final C3882c f13993i = new C3882c();

    /* renamed from: b */
    private final C3879a f13986b = new C3879a();

    /* renamed from: c */
    private final C3884e f13987c = new C3884e();

    /* renamed from: d */
    private final C3886f f13988d = new C3886f();

    /* renamed from: e */
    private final C3489f f13989e = new C3489f();

    /* renamed from: f */
    private final C3831f f13990f = new C3831f();

    /* renamed from: g */
    private final C3881b f13991g = new C3881b();

    /* renamed from: com.bumptech.glide.j$a */
    /* loaded from: classes.dex */
    public static class C3467a extends RuntimeException {
        public C3467a(String str) {
            super(str);
        }
    }

    /* renamed from: com.bumptech.glide.j$b */
    /* loaded from: classes.dex */
    public static final class C3468b extends C3467a {
        public C3468b() {
            super("Failed to find image header parser.");
        }
    }

    /* renamed from: com.bumptech.glide.j$c */
    /* loaded from: classes.dex */
    public static class C3469c extends C3467a {
        public C3469c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public C3469c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> C3469c(M m, List<AbstractC3689n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }
    }

    /* renamed from: com.bumptech.glide.j$d */
    /* loaded from: classes.dex */
    public static class C3470d extends C3467a {
        public C3470d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* renamed from: com.bumptech.glide.j$e */
    /* loaded from: classes.dex */
    public static class C3471e extends C3467a {
        public C3471e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public C3466j() {
        AbstractC1060e<List<Throwable>> m17468e = C3941a.m17468e();
        this.f13994j = m17468e;
        this.f13985a = new C3692p(m17468e);
        mo12890v(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    /* renamed from: f */
    private <Data, TResource, Transcode> List<C3607i<Data, TResource, Transcode>> m15831f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f13987c.mo13591d(cls, cls2)) {
            for (Class cls5 : this.f13990f.mo13487b(cls4, cls3)) {
                arrayList.add(new C3607i(cls, cls4, cls5, this.f13987c.mo13590b(cls, cls4), this.f13990f.mo13486a(cls4, cls5), this.f13994j));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public <Data> C3466j mo12870a(Class<Data> cls, AbstractC3480d<Data> abstractC3480d) {
        this.f13986b.mo13579a(cls, abstractC3480d);
        return this;
    }

    /* renamed from: b */
    public <TResource> C3466j mo12871b(Class<TResource> cls, AbstractC3527m<TResource> abstractC3527m) {
        this.f13988d.mo13595a(cls, abstractC3527m);
        return this;
    }

    /* renamed from: c */
    public <Data, TResource> C3466j mo12872c(Class<Data> cls, Class<TResource> cls2, AbstractC3526l<Data, TResource> abstractC3526l) {
        mo12874e("legacy_append", cls, cls2, abstractC3526l);
        return this;
    }

    /* renamed from: d */
    public <Model, Data> C3466j mo12873d(Class<Model> cls, Class<Data> cls2, AbstractC3691o<Model, Data> abstractC3691o) {
        this.f13985a.mo13307a(cls, cls2, abstractC3691o);
        return this;
    }

    /* renamed from: e */
    public <Data, TResource> C3466j mo12874e(String str, Class<Data> cls, Class<TResource> cls2, AbstractC3526l<Data, TResource> abstractC3526l) {
        this.f13987c.mo13589a(str, abstractC3526l, cls, cls2);
        return this;
    }

    /* renamed from: g */
    public List<ImageHeaderParser> mo12875g() {
        List<ImageHeaderParser> mo13583b = this.f13991g.mo13583b();
        if (!mo13583b.isEmpty()) {
            return mo13583b;
        }
        throw new C3468b();
    }

    /* renamed from: h */
    public <Data, TResource, Transcode> C3637t<Data, TResource, Transcode> mo12876h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C3637t<Data, TResource, Transcode> mo13584a = this.f13993i.mo13584a(cls, cls2, cls3);
        if (this.f13993i.mo13585c(mo13584a)) {
            return null;
        }
        if (mo13584a == null) {
            List<C3607i<Data, TResource, Transcode>> m15831f = m15831f(cls, cls2, cls3);
            mo13584a = m15831f.isEmpty() ? null : new C3637t<>(cls, cls2, cls3, m15831f, this.f13994j);
            this.f13993i.mo13586d(cls, cls2, cls3, mo13584a);
        }
        return mo13584a;
    }

    /* renamed from: i */
    public <Model> List<AbstractC3689n<Model, ?>> mo12877i(Model model) {
        return this.f13985a.mo13309d(model);
    }

    /* renamed from: j */
    public <Model, TResource, Transcode> List<Class<?>> mo12878j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> mo13587a = this.f13992h.mo13587a(cls, cls2, cls3);
        if (mo13587a == null) {
            mo13587a = new ArrayList<>();
            for (Class<?> cls4 : this.f13985a.mo13308c(cls)) {
                for (Class<?> cls5 : this.f13987c.mo13591d(cls4, cls2)) {
                    if (!this.f13990f.mo13487b(cls5, cls3).isEmpty() && !mo13587a.contains(cls5)) {
                        mo13587a.add(cls5);
                    }
                }
            }
            this.f13992h.mo13588b(cls, cls2, cls3, Collections.unmodifiableList(mo13587a));
        }
        return mo13587a;
    }

    /* renamed from: k */
    public <X> AbstractC3527m<X> mo12879k(AbstractC3640v<X> abstractC3640v) {
        AbstractC3527m<X> mo13596b = this.f13988d.mo13596b(abstractC3640v.mo6930c());
        if (mo13596b != null) {
            return mo13596b;
        }
        throw new C3470d(abstractC3640v.mo6930c());
    }

    /* renamed from: l */
    public <X> AbstractC3487e<X> mo12880l(X x) {
        return this.f13989e.mo12967a(x);
    }

    /* renamed from: m */
    public <X> AbstractC3480d<X> mo12881m(X x) {
        AbstractC3480d<X> mo13580b = this.f13986b.mo13580b(x.getClass());
        if (mo13580b != null) {
            return mo13580b;
        }
        throw new C3471e(x.getClass());
    }

    /* renamed from: n */
    public boolean mo12882n(AbstractC3640v<?> abstractC3640v) {
        return this.f13988d.mo13596b(abstractC3640v.mo6930c()) != null;
    }

    /* renamed from: o */
    public <TResource> C3466j mo12883o(Class<TResource> cls, AbstractC3527m<TResource> abstractC3527m) {
        this.f13988d.mo13597c(cls, abstractC3527m);
        return this;
    }

    /* renamed from: p */
    public <Data, TResource> C3466j mo12884p(Class<Data> cls, Class<TResource> cls2, AbstractC3526l<Data, TResource> abstractC3526l) {
        mo12886r("legacy_prepend_all", cls, cls2, abstractC3526l);
        return this;
    }

    /* renamed from: q */
    public <Model, Data> C3466j mo12885q(Class<Model> cls, Class<Data> cls2, AbstractC3691o<Model, Data> abstractC3691o) {
        this.f13985a.mo13310f(cls, cls2, abstractC3691o);
        return this;
    }

    /* renamed from: r */
    public <Data, TResource> C3466j mo12886r(String str, Class<Data> cls, Class<TResource> cls2, AbstractC3526l<Data, TResource> abstractC3526l) {
        this.f13987c.mo13592e(str, abstractC3526l, cls, cls2);
        return this;
    }

    /* renamed from: s */
    public C3466j mo12887s(ImageHeaderParser imageHeaderParser) {
        this.f13991g.mo13582a(imageHeaderParser);
        return this;
    }

    /* renamed from: t */
    public C3466j mo12888t(AbstractC3487e.AbstractC3488a<?> abstractC3488a) {
        this.f13989e.mo12968b(abstractC3488a);
        return this;
    }

    /* renamed from: u */
    public <TResource, Transcode> C3466j mo12889u(Class<TResource> cls, Class<Transcode> cls2, AbstractC3830e<TResource, Transcode> abstractC3830e) {
        this.f13990f.mo13488c(cls, cls2, abstractC3830e);
        return this;
    }

    /* renamed from: v */
    public final C3466j mo12890v(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        for (String str : list) {
            arrayList.add(str);
        }
        arrayList.add("legacy_append");
        this.f13987c.mo13593f(arrayList);
        return this;
    }
}
