package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.p135a.DataRewinder;
import com.bumptech.glide.load.p135a.DataRewinderRegistry;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.ModelLoaderRegistry;
import com.bumptech.glide.load.resource.p147e.ResourceTranscoder;
import com.bumptech.glide.load.resource.p147e.TranscoderRegistry;
import com.bumptech.glide.p133c.EncoderRegistry;
import com.bumptech.glide.p133c.ImageHeaderParserRegistry;
import com.bumptech.glide.p133c.LoadPathCache;
import com.bumptech.glide.p133c.ModelToResourceClassCache;
import com.bumptech.glide.p133c.ResourceDecoderRegistry;
import com.bumptech.glide.p133c.ResourceEncoderRegistry;
import com.bumptech.glide.util.p150a.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class Registry {

    /* renamed from: a */
    public static final String f11166a = "Gif";

    /* renamed from: b */
    public static final String f11167b = "Bitmap";

    /* renamed from: c */
    public static final String f11168c = "BitmapDrawable";

    /* renamed from: d */
    private static final String f11169d = "legacy_prepend_all";

    /* renamed from: e */
    private static final String f11170e = "legacy_append";

    /* renamed from: m */
    private final ModelToResourceClassCache f11178m = new ModelToResourceClassCache();

    /* renamed from: n */
    private final LoadPathCache f11179n = new LoadPathCache();

    /* renamed from: o */
    private final C0414h.AbstractC0415a<List<Throwable>> f11180o = FactoryPools.m24246a();

    /* renamed from: f */
    private final ModelLoaderRegistry f11171f = new ModelLoaderRegistry(this.f11180o);

    /* renamed from: g */
    private final EncoderRegistry f11172g = new EncoderRegistry();

    /* renamed from: h */
    private final ResourceDecoderRegistry f11173h = new ResourceDecoderRegistry();

    /* renamed from: i */
    private final ResourceEncoderRegistry f11174i = new ResourceEncoderRegistry();

    /* renamed from: j */
    private final DataRewinderRegistry f11175j = new DataRewinderRegistry();

    /* renamed from: k */
    private final TranscoderRegistry f11176k = new TranscoderRegistry();

    /* renamed from: l */
    private final ImageHeaderParserRegistry f11177l = new ImageHeaderParserRegistry();

    public Registry() {
        m25617a(Arrays.asList(f11166a, f11167b, f11168c));
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public <Data> Registry m25625a(@NonNull Class<Data> cls, @NonNull Encoder<Data> aVar) {
        return m25615b(cls, aVar);
    }

    @NonNull
    /* renamed from: b */
    public <Data> Registry m25615b(@NonNull Class<Data> cls, @NonNull Encoder<Data> aVar) {
        this.f11172g.m25492a(cls, aVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <Data> Registry m25608c(@NonNull Class<Data> cls, @NonNull Encoder<Data> aVar) {
        this.f11172g.m25491b(cls, aVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Data, TResource> Registry m25622a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        m25618a(f11170e, cls, cls2, gVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Data, TResource> Registry m25618a(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        this.f11173h.m25478a(str, gVar, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Data, TResource> Registry m25612b(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        m25609b(f11169d, cls, cls2, gVar);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Data, TResource> Registry m25609b(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        this.f11173h.m25475b(str, gVar, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public final Registry m25617a(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.add(0, f11169d);
        arrayList.add(f11170e);
        this.f11173h.m25477a(arrayList);
        return this;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public <TResource> Registry m25624a(@NonNull Class<TResource> cls, @NonNull ResourceEncoder<TResource> hVar) {
        return m25614b((Class) cls, (ResourceEncoder) hVar);
    }

    @NonNull
    /* renamed from: b */
    public <TResource> Registry m25614b(@NonNull Class<TResource> cls, @NonNull ResourceEncoder<TResource> hVar) {
        this.f11174i.m25472a(cls, hVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <TResource> Registry m25607c(@NonNull Class<TResource> cls, @NonNull ResourceEncoder<TResource> hVar) {
        this.f11174i.m25471b(cls, hVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Registry m25627a(@NonNull DataRewinder.AbstractC1761a<?> aVar) {
        this.f11175j.m25302a(aVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <TResource, Transcode> Registry m25621a(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull ResourceTranscoder<TResource, Transcode> eVar) {
        this.f11176k.m24529a(cls, cls2, eVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Registry m25628a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f11177l.m25488a(imageHeaderParser);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Model, Data> Registry m25623a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<Model, Data> oVar) {
        this.f11171f.m25186a(cls, cls2, oVar);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Model, Data> Registry m25613b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<Model, Data> oVar) {
        this.f11171f.m25181b(cls, cls2, oVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <Model, Data> Registry m25606c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        this.f11171f.m25179c(cls, cls2, oVar);
        return this;
    }

    @Nullable
    /* renamed from: a */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m25620a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> a = this.f11179n.m25486a(cls, cls2, cls3);
        if (this.f11179n.m25487a(a)) {
            return null;
        }
        if (a == null) {
            List<DecodePath<Data, TResource, Transcode>> c = m25605c(cls, cls2, cls3);
            a = c.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, c, this.f11180o);
            this.f11179n.m25485a(cls, cls2, cls3, a);
        }
        return a;
    }

    @NonNull
    /* renamed from: c */
    private <Data, TResource, Transcode> List<DecodePath<Data, TResource, Transcode>> m25605c(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f11173h.m25476b(cls, cls2)) {
            for (Class cls5 : this.f11176k.m24528b(cls4, cls3)) {
                arrayList.add(new DecodePath(cls, cls4, cls5, this.f11173h.m25480a(cls, cls4), this.f11176k.m24530a(cls4, cls5), this.f11180o));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: b */
    public <Model, TResource, Transcode> List<Class<?>> m25611b(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> a = this.f11178m.m25482a(cls, cls2, cls3);
        if (a == null) {
            a = new ArrayList<>();
            for (Class<?> cls4 : this.f11171f.m25188a((Class<?>) cls)) {
                for (Class<?> cls5 : this.f11173h.m25476b(cls4, cls2)) {
                    if (!this.f11176k.m24528b(cls5, cls3).isEmpty() && !a.contains(cls5)) {
                        a.add(cls5);
                    }
                }
            }
            this.f11178m.m25481a(cls, cls2, cls3, Collections.unmodifiableList(a));
        }
        return a;
    }

    /* renamed from: a */
    public boolean m25626a(@NonNull Resource<?> uVar) {
        return this.f11174i.m25473a(uVar.mo24568c()) != null;
    }

    @NonNull
    /* renamed from: b */
    public <X> ResourceEncoder<X> m25616b(@NonNull Resource<X> uVar) throws NoResultEncoderAvailableException {
        ResourceEncoder<X> a = this.f11174i.m25473a(uVar.mo24568c());
        if (a != null) {
            return a;
        }
        throw new NoResultEncoderAvailableException(uVar.mo24568c());
    }

    @NonNull
    /* renamed from: a */
    public <X> Encoder<X> m25619a(@NonNull X x) throws NoSourceEncoderAvailableException {
        Encoder<X> a = this.f11172g.m25493a(x.getClass());
        if (a != null) {
            return a;
        }
        throw new NoSourceEncoderAvailableException(x.getClass());
    }

    @NonNull
    /* renamed from: b */
    public <X> DataRewinder<X> m25610b(@NonNull X x) {
        return this.f11175j.m25301a((DataRewinderRegistry) x);
    }

    @NonNull
    /* renamed from: c */
    public <Model> List<ModelLoader<Model, ?>> m25604c(@NonNull Model model) {
        return this.f11171f.m25185a((ModelLoaderRegistry) model);
    }

    @NonNull
    /* renamed from: a */
    public List<ImageHeaderParser> m25629a() {
        List<ImageHeaderParser> a = this.f11177l.m25489a();
        if (!a.isEmpty()) {
            return a;
        }
        throw new NoImageHeaderParserException();
    }

    /* loaded from: classes.dex */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<ModelLoader<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* loaded from: classes.dex */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* loaded from: classes.dex */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    /* loaded from: classes.dex */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }
}
