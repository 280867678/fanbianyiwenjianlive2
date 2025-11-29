package com.bumptech.glide;

import android.support.p025v4.p033f.C0357k;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.p243a.DataRewinder;
import com.bumptech.glide.load.p243a.DataRewinderRegistry;
import com.bumptech.glide.load.p245b.DecodePath;
import com.bumptech.glide.load.p245b.LoadPath;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.load.p250c.ModelLoaderFactory;
import com.bumptech.glide.load.p250c.ModelLoaderRegistry;
import com.bumptech.glide.load.p252d.p258f.ResourceTranscoder;
import com.bumptech.glide.load.p252d.p258f.TranscoderRegistry;
import com.bumptech.glide.p236d.EncoderRegistry;
import com.bumptech.glide.p236d.ImageHeaderParserRegistry;
import com.bumptech.glide.p236d.LoadPathCache;
import com.bumptech.glide.p236d.ModelToResourceClassCache;
import com.bumptech.glide.p236d.ResourceDecoderRegistry;
import com.bumptech.glide.p236d.ResourceEncoderRegistry;
import com.bumptech.glide.p241g.p242a.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.h */
/* loaded from: classes.dex */
public class Registry {

    /* renamed from: h */
    private final ModelToResourceClassCache f13671h = new ModelToResourceClassCache();

    /* renamed from: i */
    private final LoadPathCache f13672i = new LoadPathCache();

    /* renamed from: j */
    private final C0357k.AbstractC0358a<List<Throwable>> f13673j = FactoryPools.m11255a();

    /* renamed from: a */
    private final ModelLoaderRegistry f13664a = new ModelLoaderRegistry(this.f13673j);

    /* renamed from: b */
    private final EncoderRegistry f13665b = new EncoderRegistry();

    /* renamed from: c */
    private final ResourceDecoderRegistry f13666c = new ResourceDecoderRegistry();

    /* renamed from: d */
    private final ResourceEncoderRegistry f13667d = new ResourceEncoderRegistry();

    /* renamed from: e */
    private final DataRewinderRegistry f13668e = new DataRewinderRegistry();

    /* renamed from: f */
    private final TranscoderRegistry f13669f = new TranscoderRegistry();

    /* renamed from: g */
    private final ImageHeaderParserRegistry f13670g = new ImageHeaderParserRegistry();

    public Registry() {
        m11176a(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    /* renamed from: a */
    public <Data> Registry m11184a(Class<Data> cls, Encoder<Data> dVar) {
        this.f13665b.m11449a(cls, dVar);
        return this;
    }

    /* renamed from: a */
    public <Data, TResource> Registry m11180a(Class<Data> cls, Class<TResource> cls2, ResourceDecoder<Data, TResource> kVar) {
        m11177a("legacy_append", cls, cls2, kVar);
        return this;
    }

    /* renamed from: a */
    public <Data, TResource> Registry m11177a(String str, Class<Data> cls, Class<TResource> cls2, ResourceDecoder<Data, TResource> kVar) {
        this.f13666c.m11437a(str, kVar, cls, cls2);
        return this;
    }

    /* renamed from: a */
    public final Registry m11176a(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        this.f13666c.m11436a(arrayList);
        return this;
    }

    /* renamed from: a */
    public <TResource> Registry m11183a(Class<TResource> cls, ResourceEncoder<TResource> lVar) {
        this.f13667d.m11432a(cls, lVar);
        return this;
    }

    /* renamed from: a */
    public Registry m11186a(DataRewinder.AbstractC2740a<?> aVar) {
        this.f13668e.m11095a(aVar);
        return this;
    }

    /* renamed from: a */
    public <TResource, Transcode> Registry m11181a(Class<TResource> cls, Class<Transcode> cls2, ResourceTranscoder<TResource, Transcode> eVar) {
        this.f13669f.m10495a(cls, cls2, eVar);
        return this;
    }

    /* renamed from: a */
    public Registry m11187a(ImageHeaderParser imageHeaderParser) {
        this.f13670g.m11446a(imageHeaderParser);
        return this;
    }

    /* renamed from: a */
    public <Model, Data> Registry m11182a(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<Model, Data> oVar) {
        this.f13664a.m10734a(cls, cls2, oVar);
        return this;
    }

    /* renamed from: a */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m11179a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> a = this.f13672i.m11444a(cls, cls2, cls3);
        if (this.f13672i.m11445a(a)) {
            return null;
        }
        if (a == null) {
            List<DecodePath<Data, TResource, Transcode>> c = m11172c(cls, cls2, cls3);
            a = c.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, c, this.f13673j);
            this.f13672i.m11443a(cls, cls2, cls3, a);
        }
        return a;
    }

    /* renamed from: c */
    private <Data, TResource, Transcode> List<DecodePath<Data, TResource, Transcode>> m11172c(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f13666c.m11435b(cls, cls2)) {
            for (Class cls5 : this.f13669f.m10494b(cls4, cls3)) {
                arrayList.add(new DecodePath(cls, cls4, cls5, this.f13666c.m11439a(cls, cls4), this.f13669f.m10496a(cls4, cls5), this.f13673j));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public <Model, TResource, Transcode> List<Class<?>> m11174b(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> a = this.f13671h.m11441a(cls, cls2, cls3);
        if (a == null) {
            a = new ArrayList<>();
            for (Class<?> cls4 : this.f13664a.m10735a((Class<?>) cls)) {
                for (Class<?> cls5 : this.f13666c.m11435b(cls4, cls2)) {
                    if (!this.f13669f.m10494b(cls5, cls3).isEmpty() && !a.contains(cls5)) {
                        a.add(cls5);
                    }
                }
            }
            this.f13671h.m11440a(cls, cls2, cls3, Collections.unmodifiableList(a));
        }
        return a;
    }

    /* renamed from: a */
    public boolean m11185a(Resource<?> vVar) {
        return this.f13667d.m11433a(vVar.mo10529c()) != null;
    }

    /* renamed from: b */
    public <X> ResourceEncoder<X> m11175b(Resource<X> vVar) throws C2731d {
        ResourceEncoder<X> a = this.f13667d.m11433a(vVar.mo10529c());
        if (a != null) {
            return a;
        }
        throw new C2731d(vVar.mo10529c());
    }

    /* renamed from: a */
    public <X> Encoder<X> m11178a(X x) throws C2732e {
        Encoder<X> a = this.f13665b.m11450a(x.getClass());
        if (a != null) {
            return a;
        }
        throw new C2732e(x.getClass());
    }

    /* renamed from: b */
    public <X> DataRewinder<X> m11173b(X x) {
        return this.f13668e.m11094a((DataRewinderRegistry) x);
    }

    /* renamed from: c */
    public <Model> List<ModelLoader<Model, ?>> m11171c(Model model) {
        List<ModelLoader<Model, ?>> a = this.f13664a.m10733a((ModelLoaderRegistry) model);
        if (!a.isEmpty()) {
            return a;
        }
        throw new C2730c(model);
    }

    /* renamed from: a */
    public List<ImageHeaderParser> m11188a() {
        List<ImageHeaderParser> a = this.f13670g.m11447a();
        if (!a.isEmpty()) {
            return a;
        }
        throw new C2729b();
    }

    /* compiled from: Registry.java */
    /* renamed from: com.bumptech.glide.h$c */
    /* loaded from: classes.dex */
    public static class C2730c extends C2728a {
        public C2730c(Object obj) {
            super("Failed to find any ModelLoaders for model: " + obj);
        }

        public C2730c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: com.bumptech.glide.h$d */
    /* loaded from: classes.dex */
    public static class C2731d extends C2728a {
        public C2731d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: com.bumptech.glide.h$e */
    /* loaded from: classes.dex */
    public static class C2732e extends C2728a {
        public C2732e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: com.bumptech.glide.h$a */
    /* loaded from: classes.dex */
    public static class C2728a extends RuntimeException {
        public C2728a(String str) {
            super(str);
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: com.bumptech.glide.h$b */
    /* loaded from: classes.dex */
    public static final class C2729b extends C2728a {
        public C2729b() {
            super("Failed to find image header parser.");
        }
    }
}
