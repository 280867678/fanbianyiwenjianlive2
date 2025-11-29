package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.p142a.DataRewinder;
import com.bumptech.glide.load.p142a.DataRewinderRegistry;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.ModelLoaderRegistry;
import com.bumptech.glide.load.resource.p154e.ResourceTranscoder;
import com.bumptech.glide.load.resource.p154e.TranscoderRegistry;
import com.bumptech.glide.p140c.EncoderRegistry;
import com.bumptech.glide.p140c.ImageHeaderParserRegistry;
import com.bumptech.glide.p140c.LoadPathCache;
import com.bumptech.glide.p140c.ModelToResourceClassCache;
import com.bumptech.glide.p140c.ResourceDecoderRegistry;
import com.bumptech.glide.p140c.ResourceEncoderRegistry;
import com.bumptech.glide.util.p157a.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class Registry {

    /* renamed from: a */
    public static final String f12910a = "Gif";

    /* renamed from: b */
    public static final String f12911b = "Bitmap";

    /* renamed from: c */
    public static final String f12912c = "BitmapDrawable";

    /* renamed from: d */
    private static final String f12913d = "legacy_prepend_all";

    /* renamed from: e */
    private static final String f12914e = "legacy_append";

    /* renamed from: m */
    private final ModelToResourceClassCache f12922m = new ModelToResourceClassCache();

    /* renamed from: n */
    private final LoadPathCache f12923n = new LoadPathCache();

    /* renamed from: o */
    private final C0534h.AbstractC0535a<List<Throwable>> f12924o = FactoryPools.m27379a();

    /* renamed from: f */
    private final ModelLoaderRegistry f12915f = new ModelLoaderRegistry(this.f12924o);

    /* renamed from: g */
    private final EncoderRegistry f12916g = new EncoderRegistry();

    /* renamed from: h */
    private final ResourceDecoderRegistry f12917h = new ResourceDecoderRegistry();

    /* renamed from: i */
    private final ResourceEncoderRegistry f12918i = new ResourceEncoderRegistry();

    /* renamed from: j */
    private final DataRewinderRegistry f12919j = new DataRewinderRegistry();

    /* renamed from: k */
    private final TranscoderRegistry f12920k = new TranscoderRegistry();

    /* renamed from: l */
    private final ImageHeaderParserRegistry f12921l = new ImageHeaderParserRegistry();

    public Registry() {
        m28750a(Arrays.asList(f12910a, f12911b, f12912c));
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public <Data> Registry m28758a(@NonNull Class<Data> cls, @NonNull Encoder<Data> aVar) {
        return m28748b(cls, aVar);
    }

    @NonNull
    /* renamed from: b */
    public <Data> Registry m28748b(@NonNull Class<Data> cls, @NonNull Encoder<Data> aVar) {
        this.f12916g.m28625a(cls, aVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <Data> Registry m28741c(@NonNull Class<Data> cls, @NonNull Encoder<Data> aVar) {
        this.f12916g.m28624b(cls, aVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Data, TResource> Registry m28755a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        m28751a(f12914e, cls, cls2, gVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Data, TResource> Registry m28751a(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        this.f12917h.m28611a(str, gVar, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Data, TResource> Registry m28745b(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        m28742b(f12913d, cls, cls2, gVar);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Data, TResource> Registry m28742b(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull ResourceDecoder<Data, TResource> gVar) {
        this.f12917h.m28608b(str, gVar, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public final Registry m28750a(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.add(0, f12913d);
        arrayList.add(f12914e);
        this.f12917h.m28610a(arrayList);
        return this;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public <TResource> Registry m28757a(@NonNull Class<TResource> cls, @NonNull ResourceEncoder<TResource> hVar) {
        return m28747b((Class) cls, (ResourceEncoder) hVar);
    }

    @NonNull
    /* renamed from: b */
    public <TResource> Registry m28747b(@NonNull Class<TResource> cls, @NonNull ResourceEncoder<TResource> hVar) {
        this.f12918i.m28605a(cls, hVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <TResource> Registry m28740c(@NonNull Class<TResource> cls, @NonNull ResourceEncoder<TResource> hVar) {
        this.f12918i.m28604b(cls, hVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Registry m28760a(@NonNull DataRewinder.AbstractC2045a<?> aVar) {
        this.f12919j.m28435a(aVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <TResource, Transcode> Registry m28754a(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull ResourceTranscoder<TResource, Transcode> eVar) {
        this.f12920k.m27662a(cls, cls2, eVar);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Registry m28761a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f12921l.m28621a(imageHeaderParser);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public <Model, Data> Registry m28756a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<Model, Data> oVar) {
        this.f12915f.m28319a(cls, cls2, oVar);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Model, Data> Registry m28746b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<Model, Data> oVar) {
        this.f12915f.m28314b(cls, cls2, oVar);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <Model, Data> Registry m28739c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        this.f12915f.m28312c(cls, cls2, oVar);
        return this;
    }

    @Nullable
    /* renamed from: a */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m28753a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> a = this.f12923n.m28619a(cls, cls2, cls3);
        if (this.f12923n.m28620a(a)) {
            return null;
        }
        if (a == null) {
            List<DecodePath<Data, TResource, Transcode>> c = m28738c(cls, cls2, cls3);
            a = c.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, c, this.f12924o);
            this.f12923n.m28618a(cls, cls2, cls3, a);
        }
        return a;
    }

    @NonNull
    /* renamed from: c */
    private <Data, TResource, Transcode> List<DecodePath<Data, TResource, Transcode>> m28738c(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f12917h.m28609b(cls, cls2)) {
            for (Class cls5 : this.f12920k.m27661b(cls4, cls3)) {
                arrayList.add(new DecodePath(cls, cls4, cls5, this.f12917h.m28613a(cls, cls4), this.f12920k.m27663a(cls4, cls5), this.f12924o));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: b */
    public <Model, TResource, Transcode> List<Class<?>> m28744b(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> a = this.f12922m.m28615a(cls, cls2, cls3);
        if (a == null) {
            a = new ArrayList<>();
            for (Class<?> cls4 : this.f12915f.m28321a((Class<?>) cls)) {
                for (Class<?> cls5 : this.f12917h.m28609b(cls4, cls2)) {
                    if (!this.f12920k.m27661b(cls5, cls3).isEmpty() && !a.contains(cls5)) {
                        a.add(cls5);
                    }
                }
            }
            this.f12922m.m28614a(cls, cls2, cls3, Collections.unmodifiableList(a));
        }
        return a;
    }

    /* renamed from: a */
    public boolean m28759a(@NonNull Resource<?> uVar) {
        return this.f12918i.m28606a(uVar.mo27701c()) != null;
    }

    @NonNull
    /* renamed from: b */
    public <X> ResourceEncoder<X> m28749b(@NonNull Resource<X> uVar) throws NoResultEncoderAvailableException {
        ResourceEncoder<X> a = this.f12918i.m28606a(uVar.mo27701c());
        if (a != null) {
            return a;
        }
        throw new NoResultEncoderAvailableException(uVar.mo27701c());
    }

    @NonNull
    /* renamed from: a */
    public <X> Encoder<X> m28752a(@NonNull X x) throws NoSourceEncoderAvailableException {
        Encoder<X> a = this.f12916g.m28626a(x.getClass());
        if (a != null) {
            return a;
        }
        throw new NoSourceEncoderAvailableException(x.getClass());
    }

    @NonNull
    /* renamed from: b */
    public <X> DataRewinder<X> m28743b(@NonNull X x) {
        return this.f12919j.m28434a((DataRewinderRegistry) x);
    }

    @NonNull
    /* renamed from: c */
    public <Model> List<ModelLoader<Model, ?>> m28737c(@NonNull Model model) {
        return this.f12915f.m28318a((ModelLoaderRegistry) model);
    }

    @NonNull
    /* renamed from: a */
    public List<ImageHeaderParser> m28762a() {
        List<ImageHeaderParser> a = this.f12921l.m28622a();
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
