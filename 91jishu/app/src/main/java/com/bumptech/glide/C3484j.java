package com.bumptech.glide;

import com.bumptech.glide.load.AbstractC3498d;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.AbstractC3545m;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.AbstractC3505e;
import com.bumptech.glide.load.data.C3507f;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.C3625i;
import com.bumptech.glide.load.p274o.C3655t;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p278p.AbstractC3709o;
import com.bumptech.glide.load.p278p.C3710p;
import com.bumptech.glide.load.p280q.p286i.AbstractC3848e;
import com.bumptech.glide.load.p280q.p286i.C3849f;
import com.bumptech.glide.p290q.C3897a;
import com.bumptech.glide.p290q.C3899b;
import com.bumptech.glide.p290q.C3900c;
import com.bumptech.glide.p290q.C3901d;
import com.bumptech.glide.p290q.C3902e;
import com.bumptech.glide.p290q.C3904f;
import com.bumptech.glide.p295t.p296l.C3959a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p037k.AbstractC1078e;

/* renamed from: com.bumptech.glide.j */
/* loaded from: classes.dex */
public class C3484j {

    /* renamed from: a */
    private final C3710p f13991a;

    /* renamed from: j */
    private final AbstractC1078e<List<Throwable>> f14000j;

    /* renamed from: h */
    private final C3901d f13998h = new C3901d();

    /* renamed from: i */
    private final C3900c f13999i = new C3900c();

    /* renamed from: b */
    private final C3897a f13992b = new C3897a();

    /* renamed from: c */
    private final C3902e f13993c = new C3902e();

    /* renamed from: d */
    private final C3904f f13994d = new C3904f();

    /* renamed from: e */
    private final C3507f f13995e = new C3507f();

    /* renamed from: f */
    private final C3849f f13996f = new C3849f();

    /* renamed from: g */
    private final C3899b f13997g = new C3899b();

    /* renamed from: com.bumptech.glide.j$a */
    /* loaded from: classes.dex */
    public static class C3485a extends RuntimeException {
        public C3485a(String str) {
            super(str);
        }
    }

    /* renamed from: com.bumptech.glide.j$b */
    /* loaded from: classes.dex */
    public static final class C3486b extends C3485a {
        public C3486b() {
            super("Failed to find image header parser.");
        }
    }

    /* renamed from: com.bumptech.glide.j$c */
    /* loaded from: classes.dex */
    public static class C3487c extends C3485a {
        public C3487c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public C3487c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> C3487c(M m, List<AbstractC3707n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }
    }

    /* renamed from: com.bumptech.glide.j$d */
    /* loaded from: classes.dex */
    public static class C3488d extends C3485a {
        public C3488d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* renamed from: com.bumptech.glide.j$e */
    /* loaded from: classes.dex */
    public static class C3489e extends C3485a {
        public C3489e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public C3484j() {
        AbstractC1078e<List<Throwable>> m12932e = C3959a.m12932e();
        this.f14000j = m12932e;
        this.f13991a = new C3710p(m12932e);
        m14020v(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    /* renamed from: f */
    private <Data, TResource, Transcode> List<C3625i<Data, TResource, Transcode>> m14036f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f13993c.m13135d(cls, cls2)) {
            for (Class cls5 : this.f13996f.m13336b(cls4, cls3)) {
                arrayList.add(new C3625i(cls, cls4, cls5, this.f13993c.m13137b(cls, cls4), this.f13996f.m13337a(cls4, cls5), this.f14000j));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public <Data> C3484j m14041a(Class<Data> cls, AbstractC3498d<Data> abstractC3498d) {
        this.f13992b.m13149a(cls, abstractC3498d);
        return this;
    }

    /* renamed from: b */
    public <TResource> C3484j m14040b(Class<TResource> cls, AbstractC3545m<TResource> abstractC3545m) {
        this.f13994d.m13131a(cls, abstractC3545m);
        return this;
    }

    /* renamed from: c */
    public <Data, TResource> C3484j m14039c(Class<Data> cls, Class<TResource> cls2, AbstractC3544l<Data, TResource> abstractC3544l) {
        m14037e("legacy_append", cls, cls2, abstractC3544l);
        return this;
    }

    /* renamed from: d */
    public <Model, Data> C3484j m14038d(Class<Model> cls, Class<Data> cls2, AbstractC3709o<Model, Data> abstractC3709o) {
        this.f13991a.m13601a(cls, cls2, abstractC3709o);
        return this;
    }

    /* renamed from: e */
    public <Data, TResource> C3484j m14037e(String str, Class<Data> cls, Class<TResource> cls2, AbstractC3544l<Data, TResource> abstractC3544l) {
        this.f13993c.m13138a(str, abstractC3544l, cls, cls2);
        return this;
    }

    /* renamed from: g */
    public List<ImageHeaderParser> m14035g() {
        List<ImageHeaderParser> m13145b = this.f13997g.m13145b();
        if (!m13145b.isEmpty()) {
            return m13145b;
        }
        throw new C3486b();
    }

    /* renamed from: h */
    public <Data, TResource, Transcode> C3655t<Data, TResource, Transcode> m14034h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C3655t<Data, TResource, Transcode> m13144a = this.f13999i.m13144a(cls, cls2, cls3);
        if (this.f13999i.m13142c(m13144a)) {
            return null;
        }
        if (m13144a == null) {
            List<C3625i<Data, TResource, Transcode>> m14036f = m14036f(cls, cls2, cls3);
            m13144a = m14036f.isEmpty() ? null : new C3655t<>(cls, cls2, cls3, m14036f, this.f14000j);
            this.f13999i.m13141d(cls, cls2, cls3, m13144a);
        }
        return m13144a;
    }

    /* renamed from: i */
    public <Model> List<AbstractC3707n<Model, ?>> m14033i(Model model) {
        return this.f13991a.m13598d(model);
    }

    /* renamed from: j */
    public <Model, TResource, Transcode> List<Class<?>> m14032j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> m13140a = this.f13998h.m13140a(cls, cls2, cls3);
        if (m13140a == null) {
            m13140a = new ArrayList<>();
            for (Class<?> cls4 : this.f13991a.m13599c(cls)) {
                for (Class<?> cls5 : this.f13993c.m13135d(cls4, cls2)) {
                    if (!this.f13996f.m13336b(cls5, cls3).isEmpty() && !m13140a.contains(cls5)) {
                        m13140a.add(cls5);
                    }
                }
            }
            this.f13998h.m13139b(cls, cls2, cls3, Collections.unmodifiableList(m13140a));
        }
        return m13140a;
    }

    /* renamed from: k */
    public <X> AbstractC3545m<X> m14031k(AbstractC3658v<X> abstractC3658v) {
        AbstractC3545m<X> m13130b = this.f13994d.m13130b(abstractC3658v.mo13369c());
        if (m13130b != null) {
            return m13130b;
        }
        throw new C3488d(abstractC3658v.mo13369c());
    }

    /* renamed from: l */
    public <X> AbstractC3505e<X> m14030l(X x) {
        return this.f13995e.m13985a(x);
    }

    /* renamed from: m */
    public <X> AbstractC3498d<X> m14029m(X x) {
        AbstractC3498d<X> m13148b = this.f13992b.m13148b(x.getClass());
        if (m13148b != null) {
            return m13148b;
        }
        throw new C3489e(x.getClass());
    }

    /* renamed from: n */
    public boolean m14028n(AbstractC3658v<?> abstractC3658v) {
        return this.f13994d.m13130b(abstractC3658v.mo13369c()) != null;
    }

    /* renamed from: o */
    public <TResource> C3484j m14027o(Class<TResource> cls, AbstractC3545m<TResource> abstractC3545m) {
        this.f13994d.m13129c(cls, abstractC3545m);
        return this;
    }

    /* renamed from: p */
    public <Data, TResource> C3484j m14026p(Class<Data> cls, Class<TResource> cls2, AbstractC3544l<Data, TResource> abstractC3544l) {
        m14024r("legacy_prepend_all", cls, cls2, abstractC3544l);
        return this;
    }

    /* renamed from: q */
    public <Model, Data> C3484j m14025q(Class<Model> cls, Class<Data> cls2, AbstractC3709o<Model, Data> abstractC3709o) {
        this.f13991a.m13596f(cls, cls2, abstractC3709o);
        return this;
    }

    /* renamed from: r */
    public <Data, TResource> C3484j m14024r(String str, Class<Data> cls, Class<TResource> cls2, AbstractC3544l<Data, TResource> abstractC3544l) {
        this.f13993c.m13134e(str, abstractC3544l, cls, cls2);
        return this;
    }

    /* renamed from: s */
    public C3484j m14023s(ImageHeaderParser imageHeaderParser) {
        this.f13997g.m13146a(imageHeaderParser);
        return this;
    }

    /* renamed from: t */
    public C3484j m14022t(AbstractC3505e.AbstractC3506a<?> abstractC3506a) {
        this.f13995e.m13984b(abstractC3506a);
        return this;
    }

    /* renamed from: u */
    public <TResource, Transcode> C3484j m14021u(Class<TResource> cls, Class<Transcode> cls2, AbstractC3848e<TResource, Transcode> abstractC3848e) {
        this.f13996f.m13335c(cls, cls2, abstractC3848e);
        return this;
    }

    /* renamed from: v */
    public final C3484j m14020v(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        for (String str : list) {
            arrayList.add(str);
        }
        arrayList.add("legacy_append");
        this.f13993c.m13133f(arrayList);
        return this;
    }
}
