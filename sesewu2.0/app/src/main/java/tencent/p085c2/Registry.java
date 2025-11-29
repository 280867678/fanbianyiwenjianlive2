package tencent.p085c2;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p150e3.C1693b;
import tencent.p150e3.C1694c;
import tencent.p150e3.FactoryPools;
import tencent.p212g2.AbstractC2086d;
import tencent.p212g2.ResourceDecoder;
import tencent.p212g2.ResourceEncoder;
import tencent.p243h2.DataRewinder;
import tencent.p243h2.DataRewinderRegistry;
import tencent.p427n0.C3331e;
import tencent.p427n0.Pools;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.ModelLoaderRegistry;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p677v2.ResourceTranscoder;
import tencent.p677v2.TranscoderRegistry;
import tencent.p770y2.EncoderRegistry;
import tencent.p770y2.ImageHeaderParserRegistry;
import tencent.p770y2.LoadPathCache;
import tencent.p770y2.ModelToResourceClassCache;
import tencent.p770y2.ResourceDecoderRegistry;
import tencent.p770y2.ResourceEncoderRegistry;

/* renamed from: tencent.c2.h */
/* loaded from: classes.dex */
public class Registry {

    /* renamed from: a */
    public final ModelLoaderRegistry f6459a;

    /* renamed from: j */
    public final Pools<List<Throwable>> f6468j;

    /* renamed from: h */
    public final ModelToResourceClassCache f6466h = new ModelToResourceClassCache();

    /* renamed from: i */
    public final LoadPathCache f6467i = new LoadPathCache();

    /* renamed from: b */
    public final EncoderRegistry f6460b = new EncoderRegistry();

    /* renamed from: c */
    public final ResourceDecoderRegistry f6461c = new ResourceDecoderRegistry();

    /* renamed from: d */
    public final ResourceEncoderRegistry f6462d = new ResourceEncoderRegistry();

    /* renamed from: e */
    public final DataRewinderRegistry f6463e = new DataRewinderRegistry();

    /* renamed from: f */
    public final TranscoderRegistry f6464f = new TranscoderRegistry();

    /* renamed from: g */
    public final ImageHeaderParserRegistry f6465g = new ImageHeaderParserRegistry();

    /* compiled from: Registry.java */
    /* renamed from: tencent.c2.h$a */
    /* loaded from: classes.dex */
    public static class C1231a extends RuntimeException {
        public C1231a(String str) {
            super(str);
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: tencent.c2.h$b */
    /* loaded from: classes.dex */
    public static final class C1232b extends C1231a {
        public C1232b() {
            super("Failed to find image header parser.");
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: tencent.c2.h$c */
    /* loaded from: classes.dex */
    public static class C1233c extends C1231a {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C1233c(java.lang.Object r2) {
            /*
                r1 = this;
                java.lang.String r0 = "Failed to find any ModelLoaders registered for model class: "
                java.lang.StringBuilder r0 = tencent.p583s1.outline.m3646T(r0)
                java.lang.Class r2 = r2.getClass()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p085c2.Registry.C1233c.<init>(java.lang.Object):void");
        }

        public <M> C1233c(M m, List<ModelLoader<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public C1233c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: tencent.c2.h$d */
    /* loaded from: classes.dex */
    public static class C1234d extends C1231a {
        public C1234d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: tencent.c2.h$e */
    /* loaded from: classes.dex */
    public static class C1235e extends C1231a {
        public C1235e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        FactoryPools.C1690c cVar = new FactoryPools.C1690c(new C3331e(20), new C1693b(), new C1694c());
        this.f6468j = cVar;
        this.f6459a = new ModelLoaderRegistry(cVar);
        List<String> asList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        for (String str : asList) {
            arrayList.add(str);
        }
        arrayList.add("legacy_append");
        ResourceDecoderRegistry eVar = this.f6461c;
        synchronized (eVar) {
            ArrayList arrayList2 = new ArrayList(eVar.f26254a);
            eVar.f26254a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.f26254a.add((String) it.next());
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (!arrayList.contains(str2)) {
                    eVar.f26254a.add(str2);
                }
            }
        }
    }

    /* renamed from: a */
    public <Data> Registry m9548a(Class<Data> cls, AbstractC2086d<Data> dVar) {
        EncoderRegistry aVar = this.f6460b;
        synchronized (aVar) {
            aVar.f26245a.add(new EncoderRegistry.C6934a<>(cls, dVar));
        }
        return this;
    }

    /* renamed from: b */
    public <TResource> Registry m9547b(Class<TResource> cls, ResourceEncoder<TResource> rVar) {
        ResourceEncoderRegistry fVar = this.f6462d;
        synchronized (fVar) {
            fVar.f26259a.add(new ResourceEncoderRegistry.C6936a<>(cls, rVar));
        }
        return this;
    }

    /* renamed from: c */
    public <Model, Data> Registry m9546c(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<Model, Data> oVar) {
        ModelLoaderRegistry pVar = this.f6459a;
        synchronized (pVar) {
            pVar.f14225a.m6884a(cls, cls2, oVar);
            pVar.f14226b.f14227a.clear();
        }
        return this;
    }

    /* renamed from: d */
    public <Data, TResource> Registry m9545d(String str, Class<Data> cls, Class<TResource> cls2, ResourceDecoder<Data, TResource> qVar) {
        ResourceDecoderRegistry eVar = this.f6461c;
        synchronized (eVar) {
            eVar.m760a(str).add(new ResourceDecoderRegistry.C6935a<>(cls, cls2, qVar));
        }
        return this;
    }

    /* renamed from: e */
    public List<ImageHeaderParser> m9544e() {
        List<ImageHeaderParser> list;
        ImageHeaderParserRegistry bVar = this.f6465g;
        synchronized (bVar) {
            list = bVar.f26248a;
        }
        if (!list.isEmpty()) {
            return list;
        }
        throw new C1232b();
    }

    /* renamed from: f */
    public <Model> List<ModelLoader<Model, ?>> m9543f(Model model) {
        List<ModelLoader<?, ?>> list;
        ModelLoaderRegistry pVar = this.f6459a;
        Objects.requireNonNull(pVar);
        Class<?> cls = model.getClass();
        synchronized (pVar) {
            ModelLoaderRegistry.C3365a.C3366a<?> aVar = pVar.f14226b.f14227a.get(cls);
            list = aVar == null ? null : aVar.f14228a;
            if (list == null) {
                list = Collections.unmodifiableList(pVar.f14225a.m6881d(cls));
                if (pVar.f14226b.f14227a.put(cls, new ModelLoaderRegistry.C3365a.C3366a<>(list)) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            List<ModelLoader<Model, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                ModelLoader<?, ?> nVar = list.get(i);
                if (nVar.mo98b(model)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(nVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new C1233c(model, (List<ModelLoader<Model, ?>>) list);
        }
        throw new C1233c(model);
    }

    /* renamed from: g */
    public <Model, Data> Registry m9542g(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<Model, Data> oVar) {
        ModelLoaderRegistry pVar = this.f6459a;
        synchronized (pVar) {
            MultiModelLoaderFactory rVar = pVar.f14225a;
            synchronized (rVar) {
                rVar.f14240a.add(0, new MultiModelLoaderFactory.C3369b<>(cls, cls2, oVar));
            }
            pVar.f14226b.f14227a.clear();
        }
        return this;
    }

    /* renamed from: h */
    public Registry m9541h(DataRewinder.AbstractC2223a<?> aVar) {
        DataRewinderRegistry fVar = this.f6463e;
        synchronized (fVar) {
            fVar.f10058a.put(aVar.mo4442a(), aVar);
        }
        return this;
    }

    /* renamed from: i */
    public <TResource, Transcode> Registry m9540i(Class<TResource> cls, Class<Transcode> cls2, ResourceTranscoder<TResource, Transcode> eVar) {
        TranscoderRegistry fVar = this.f6464f;
        synchronized (fVar) {
            fVar.f21692a.add(new TranscoderRegistry.C5710a<>(cls, cls2, eVar));
        }
        return this;
    }

    /* renamed from: j */
    public <Model, Data> Registry m9539j(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        List<ModelLoaderFactory<? extends Model, ? extends Data>> f;
        ModelLoaderRegistry pVar = this.f6459a;
        synchronized (pVar) {
            MultiModelLoaderFactory rVar = pVar.f14225a;
            synchronized (rVar) {
                f = rVar.m6879f(cls, cls2);
                rVar.m6884a(cls, cls2, oVar);
            }
            Iterator it = ((ArrayList) f).iterator();
            while (it.hasNext()) {
                ((ModelLoaderFactory) it.next()).mo96c();
            }
            pVar.f14226b.f14227a.clear();
        }
        return this;
    }
}
