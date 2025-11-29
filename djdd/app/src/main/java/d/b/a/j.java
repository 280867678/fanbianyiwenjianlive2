package d.b.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.v.l.p;
import d.b.a.q.l;
import d.b.a.q.m;
import d.b.a.q.o.e;
import d.b.a.q.p.h;
import d.b.a.q.p.s;
import d.b.a.q.p.u;
import d.b.a.q.q.n;
import d.b.a.q.q.o;
import d.b.a.t.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: Registry.java */
/* loaded from: classes.dex */
public class j {
    public static final String BUCKET_BITMAP = "Bitmap";
    public static final String BUCKET_BITMAP_DRAWABLE = "BitmapDrawable";
    public static final String BUCKET_GIF = "Gif";

    /* renamed from: k  reason: collision with root package name */
    private static final String f6279k = "legacy_prepend_all";
    private static final String l = "legacy_append";

    /* renamed from: h  reason: collision with root package name */
    private final d.b.a.t.d f6287h = new d.b.a.t.d();

    /* renamed from: i  reason: collision with root package name */
    private final d.b.a.t.c f6288i = new d.b.a.t.c();

    /* renamed from: j  reason: collision with root package name */
    private final p.a<List<Throwable>> f6289j = d.b.a.w.n.a.b();

    /* renamed from: a  reason: collision with root package name */
    private final d.b.a.q.q.p f6280a = new d.b.a.q.q.p(this.f6289j);

    /* renamed from: b  reason: collision with root package name */
    private final d.b.a.t.a f6281b = new d.b.a.t.a();

    /* renamed from: c  reason: collision with root package name */
    private final d.b.a.t.e f6282c = new d.b.a.t.e();

    /* renamed from: d  reason: collision with root package name */
    private final f f6283d = new f();

    /* renamed from: e  reason: collision with root package name */
    private final d.b.a.q.o.f f6284e = new d.b.a.q.o.f();

    /* renamed from: f  reason: collision with root package name */
    private final d.b.a.q.r.h.f f6285f = new d.b.a.q.r.h.f();

    /* renamed from: g  reason: collision with root package name */
    private final d.b.a.t.b f6286g = new d.b.a.t.b();

    /* compiled from: Registry.java */
    /* loaded from: classes.dex */
    public static class a extends RuntimeException {
        public a(@g0 String str) {
            super(str);
        }
    }

    /* compiled from: Registry.java */
    /* loaded from: classes.dex */
    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    /* compiled from: Registry.java */
    /* loaded from: classes.dex */
    public static class c extends a {
        public c(@g0 Object obj) {
            super("Failed to find any ModelLoaders for model: " + obj);
        }

        public c(@g0 Class<?> cls, @g0 Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* compiled from: Registry.java */
    /* loaded from: classes.dex */
    public static class d extends a {
        public d(@g0 Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* compiled from: Registry.java */
    /* loaded from: classes.dex */
    public static class e extends a {
        public e(@g0 Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public j() {
        a(Arrays.asList(BUCKET_GIF, BUCKET_BITMAP, BUCKET_BITMAP_DRAWABLE));
    }

    @g0
    public <Data> j a(@g0 Class<Data> cls, @g0 d.b.a.q.d<Data> dVar) {
        this.f6281b.a(cls, dVar);
        return this;
    }

    @g0
    public <Data> j b(@g0 Class<Data> cls, @g0 d.b.a.q.d<Data> dVar) {
        this.f6281b.b(cls, dVar);
        return this;
    }

    @g0
    @Deprecated
    public <Data> j c(@g0 Class<Data> cls, @g0 d.b.a.q.d<Data> dVar) {
        return a(cls, dVar);
    }

    @g0
    public <Data, TResource> j a(@g0 Class<Data> cls, @g0 Class<TResource> cls2, @g0 l<Data, TResource> lVar) {
        a(l, cls, cls2, lVar);
        return this;
    }

    @g0
    public <Data, TResource> j b(@g0 Class<Data> cls, @g0 Class<TResource> cls2, @g0 l<Data, TResource> lVar) {
        b(f6279k, cls, cls2, lVar);
        return this;
    }

    @g0
    @Deprecated
    public <TResource> j c(@g0 Class<TResource> cls, @g0 m<TResource> mVar) {
        return a((Class) cls, (m) mVar);
    }

    @g0
    public <Data, TResource> j a(@g0 String str, @g0 Class<Data> cls, @g0 Class<TResource> cls2, @g0 l<Data, TResource> lVar) {
        this.f6282c.a(str, lVar, cls, cls2);
        return this;
    }

    @g0
    public <Data, TResource> j b(@g0 String str, @g0 Class<Data> cls, @g0 Class<TResource> cls2, @g0 l<Data, TResource> lVar) {
        this.f6282c.b(str, lVar, cls, cls2);
        return this;
    }

    @g0
    public <Model, Data> j c(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
        this.f6280a.c(cls, cls2, oVar);
        return this;
    }

    @g0
    private <Data, TResource, Transcode> List<h<Data, TResource, Transcode>> c(@g0 Class<Data> cls, @g0 Class<TResource> cls2, @g0 Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f6282c.b(cls, cls2)) {
            for (Class cls5 : this.f6285f.b(cls4, cls3)) {
                arrayList.add(new h(cls, cls4, cls5, this.f6282c.a(cls, cls4), this.f6285f.a(cls4, cls5), this.f6289j));
            }
        }
        return arrayList;
    }

    @g0
    public final j a(@g0 List<String> list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, f6279k);
        arrayList.add(l);
        this.f6282c.a(arrayList);
        return this;
    }

    @g0
    public <TResource> j b(@g0 Class<TResource> cls, @g0 m<TResource> mVar) {
        this.f6283d.b(cls, mVar);
        return this;
    }

    @g0
    public <Model, Data> j b(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<Model, Data> oVar) {
        this.f6280a.b(cls, cls2, oVar);
        return this;
    }

    @g0
    public <Model, TResource, Transcode> List<Class<?>> b(@g0 Class<Model> cls, @g0 Class<TResource> cls2, @g0 Class<Transcode> cls3) {
        List<Class<?>> a2 = this.f6287h.a(cls, cls2);
        if (a2 == null) {
            a2 = new ArrayList<>();
            for (Class<?> cls4 : this.f6280a.a((Class<?>) cls)) {
                for (Class<?> cls5 : this.f6282c.b(cls4, cls2)) {
                    if (!this.f6285f.b(cls5, cls3).isEmpty() && !a2.contains(cls5)) {
                        a2.add(cls5);
                    }
                }
            }
            this.f6287h.a(cls, cls2, Collections.unmodifiableList(a2));
        }
        return a2;
    }

    @g0
    public <TResource> j a(@g0 Class<TResource> cls, @g0 m<TResource> mVar) {
        this.f6283d.a(cls, mVar);
        return this;
    }

    @g0
    public j a(@g0 e.a<?> aVar) {
        this.f6284e.a(aVar);
        return this;
    }

    @g0
    public <TResource, Transcode> j a(@g0 Class<TResource> cls, @g0 Class<Transcode> cls2, @g0 d.b.a.q.r.h.e<TResource, Transcode> eVar) {
        this.f6285f.a(cls, cls2, eVar);
        return this;
    }

    @g0
    public j a(@g0 d.b.a.q.f fVar) {
        this.f6286g.a(fVar);
        return this;
    }

    @g0
    public <Model, Data> j a(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<Model, Data> oVar) {
        this.f6280a.a(cls, cls2, oVar);
        return this;
    }

    @h0
    public <Data, TResource, Transcode> s<Data, TResource, Transcode> a(@g0 Class<Data> cls, @g0 Class<TResource> cls2, @g0 Class<Transcode> cls3) {
        s<Data, TResource, Transcode> a2 = this.f6288i.a(cls, cls2, cls3);
        if (this.f6288i.a(a2)) {
            return null;
        }
        if (a2 == null) {
            List<h<Data, TResource, Transcode>> c2 = c(cls, cls2, cls3);
            a2 = c2.isEmpty() ? null : new s<>(cls, cls2, cls3, c2, this.f6289j);
            this.f6288i.a(cls, cls2, cls3, a2);
        }
        return a2;
    }

    @g0
    public <X> d.b.a.q.d<X> c(@g0 X x) throws e {
        d.b.a.q.d<X> a2 = this.f6281b.a(x.getClass());
        if (a2 != null) {
            return a2;
        }
        throw new e(x.getClass());
    }

    @g0
    public <X> m<X> a(@g0 u<X> uVar) throws d {
        m<X> a2 = this.f6283d.a(uVar.c());
        if (a2 != null) {
            return a2;
        }
        throw new d(uVar.c());
    }

    public boolean b(@g0 u<?> uVar) {
        return this.f6283d.a(uVar.c()) != null;
    }

    @g0
    public <X> d.b.a.q.o.e<X> b(@g0 X x) {
        return this.f6284e.a((d.b.a.q.o.f) x);
    }

    @g0
    public <Model> List<n<Model, ?>> a(@g0 Model model) {
        List<n<Model, ?>> a2 = this.f6280a.a((d.b.a.q.q.p) model);
        if (!a2.isEmpty()) {
            return a2;
        }
        throw new c(model);
    }

    @g0
    public List<d.b.a.q.f> a() {
        List<d.b.a.q.f> a2 = this.f6286g.a();
        if (!a2.isEmpty()) {
            return a2;
        }
        throw new b();
    }
}
