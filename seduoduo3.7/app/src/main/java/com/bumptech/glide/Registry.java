package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.data.DataRewinderRegistry;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ModelLoaderRegistry;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.load.resource.transcode.TranscoderRegistry;
import com.bumptech.glide.provider.EncoderRegistry;
import com.bumptech.glide.provider.ImageHeaderParserRegistry;
import com.bumptech.glide.provider.LoadPathCache;
import com.bumptech.glide.provider.ModelToResourceClassCache;
import com.bumptech.glide.provider.ResourceDecoderRegistry;
import com.bumptech.glide.provider.ResourceEncoderRegistry;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class Registry {

    /* renamed from: h */
    public final ModelToResourceClassCache f11251h = new ModelToResourceClassCache();

    /* renamed from: i */
    public final LoadPathCache f11252i = new LoadPathCache();

    /* renamed from: j */
    public final Pools.Pool<List<Throwable>> f11253j = FactoryPools.m32042b();

    /* renamed from: a */
    public final ModelLoaderRegistry f11244a = new ModelLoaderRegistry(this.f11253j);

    /* renamed from: b */
    public final EncoderRegistry f11245b = new EncoderRegistry();

    /* renamed from: c */
    public final ResourceDecoderRegistry f11246c = new ResourceDecoderRegistry();

    /* renamed from: d */
    public final ResourceEncoderRegistry f11247d = new ResourceEncoderRegistry();

    /* renamed from: e */
    public final DataRewinderRegistry f11248e = new DataRewinderRegistry();

    /* renamed from: f */
    public final TranscoderRegistry f11249f = new TranscoderRegistry();

    /* renamed from: g */
    public final ImageHeaderParserRegistry f11250g = new ImageHeaderParserRegistry();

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

    public Registry() {
        m33162a(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    @NonNull
    /* renamed from: a */
    public <Data> Registry m33170a(@NonNull Class<Data> cls, @NonNull Encoder<Data> encoder) {
        this.f11245b.m32293a(cls, encoder);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Model, Data> Registry m33160b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<Model, Data> modelLoaderFactory) {
        this.f11244a.m32642b(cls, cls2, modelLoaderFactory);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <Model, Data> Registry m33157c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        this.f11244a.m32640c(cls, cls2, modelLoaderFactory);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Data, TResource> Registry m33168a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> resourceDecoder) {
        m33163a("legacy_append", cls, cls2, resourceDecoder);
        return this;
    }

    @Nullable
    /* renamed from: b */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m33159b(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> a = this.f11252i.m32288a(cls, cls2, cls3);
        if (this.f11252i.m32289a(a)) {
            return null;
        }
        if (a == null) {
            List<DecodePath<Data, TResource, Transcode>> a2 = m33165a(cls, cls2, cls3);
            a = a2.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, a2, this.f11253j);
            this.f11252i.m32287a(cls, cls2, cls3, a);
        }
        return a;
    }

    @NonNull
    /* renamed from: c */
    public <Model, TResource, Transcode> List<Class<?>> m33156c(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> a = this.f11251h.m32285a(cls, cls2, cls3);
        if (a == null) {
            a = new ArrayList<>();
            for (Class<?> cls4 : this.f11244a.m32647a((Class<?>) cls)) {
                for (Class<?> cls5 : this.f11246c.m32279b(cls4, cls2)) {
                    if (!this.f11249f.m32367b(cls5, cls3).isEmpty() && !a.contains(cls5)) {
                        a.add(cls5);
                    }
                }
            }
            this.f11251h.m32284a(cls, cls2, cls3, Collections.unmodifiableList(a));
        }
        return a;
    }

    @NonNull
    /* renamed from: a */
    public <Data, TResource> Registry m33163a(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> resourceDecoder) {
        this.f11246c.m32281a(str, resourceDecoder, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public final Registry m33162a(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        for (String str : list) {
            arrayList.add(str);
        }
        arrayList.add("legacy_append");
        this.f11246c.m32280a(arrayList);
        return this;
    }

    /* renamed from: b */
    public boolean m33161b(@NonNull Resource<?> resource) {
        return this.f11247d.m32277a(resource.mo32403b()) != null;
    }

    @NonNull
    /* renamed from: a */
    public <TResource> Registry m33169a(@NonNull Class<TResource> cls, @NonNull ResourceEncoder<TResource> resourceEncoder) {
        this.f11247d.m32276a(cls, resourceEncoder);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <X> DataRewinder<X> m33158b(@NonNull X x) {
        return this.f11248e.m33010a((DataRewinderRegistry) x);
    }

    @NonNull
    /* renamed from: a */
    public Registry m33172a(@NonNull DataRewinder.Factory<?> factory) {
        this.f11248e.m33011a(factory);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <TResource, Transcode> Registry m33166a(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull ResourceTranscoder<TResource, Transcode> resourceTranscoder) {
        this.f11249f.m32368a(cls, cls2, resourceTranscoder);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Registry m33173a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f11250g.m32290a(imageHeaderParser);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Model, Data> Registry m33167a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<Model, Data> modelLoaderFactory) {
        this.f11244a.m32646a(cls, cls2, modelLoaderFactory);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public final <Data, TResource, Transcode> List<DecodePath<Data, TResource, Transcode>> m33165a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f11246c.m32279b(cls, cls2)) {
            for (Class cls5 : this.f11249f.m32367b(cls4, cls3)) {
                arrayList.add(new DecodePath(cls, cls4, cls5, this.f11246c.m32283a(cls, cls4), this.f11249f.m32369a(cls4, cls5), this.f11253j));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: c */
    public <X> Encoder<X> m33155c(@NonNull X x) throws NoSourceEncoderAvailableException {
        Encoder<X> a = this.f11245b.m32294a(x.getClass());
        if (a != null) {
            return a;
        }
        throw new NoSourceEncoderAvailableException(x.getClass());
    }

    @NonNull
    /* renamed from: a */
    public <X> ResourceEncoder<X> m33171a(@NonNull Resource<X> resource) throws NoResultEncoderAvailableException {
        ResourceEncoder<X> a = this.f11247d.m32277a(resource.mo32403b());
        if (a != null) {
            return a;
        }
        throw new NoResultEncoderAvailableException(resource.mo32403b());
    }

    @NonNull
    /* renamed from: a */
    public <Model> List<ModelLoader<Model, ?>> m33164a(@NonNull Model model) {
        return this.f11244a.m32641b((ModelLoaderRegistry) model);
    }

    @NonNull
    /* renamed from: a */
    public List<ImageHeaderParser> m33174a() {
        List<ImageHeaderParser> a = this.f11250g.m32291a();
        if (!a.isEmpty()) {
            return a;
        }
        throw new NoImageHeaderParserException();
    }
}
