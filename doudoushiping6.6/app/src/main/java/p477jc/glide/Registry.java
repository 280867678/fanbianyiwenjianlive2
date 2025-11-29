package p477jc.glide;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p477jc.glide.load.Encoder;
import p477jc.glide.load.ImageHeaderParser;
import p477jc.glide.load.ResourceDecoder;
import p477jc.glide.load.ResourceEncoder;
import p477jc.glide.load.data.DataRewinder;
import p477jc.glide.load.data.DataRewinderRegistry;
import p477jc.glide.load.engine.DecodePath;
import p477jc.glide.load.engine.LoadPath;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.load.model.ModelLoaderFactory;
import p477jc.glide.load.model.ModelLoaderRegistry;
import p477jc.glide.load.resource.transcode.ResourceTranscoder;
import p477jc.glide.load.resource.transcode.TranscoderRegistry;
import p477jc.glide.provider.EncoderRegistry;
import p477jc.glide.provider.ImageHeaderParserRegistry;
import p477jc.glide.provider.LoadPathCache;
import p477jc.glide.provider.ModelToResourceClassCache;
import p477jc.glide.provider.ResourceDecoderRegistry;
import p477jc.glide.provider.ResourceEncoderRegistry;
import p477jc.glide.util.pool.FactoryPools;

/* renamed from: jc.glide.Registry */
/* loaded from: classes.dex */
public class Registry {
    private static final String BUCKET_APPEND_ALL = "legacy_append";
    public static final String BUCKET_BITMAP = "Bitmap";
    public static final String BUCKET_BITMAP_DRAWABLE = "BitmapDrawable";
    public static final String BUCKET_GIF = "Gif";
    private static final String BUCKET_PREPEND_ALL = "legacy_prepend_all";
    private final ModelToResourceClassCache modelToResourceClassCache = new ModelToResourceClassCache();
    private final LoadPathCache loadPathCache = new LoadPathCache();
    private final Pools.Pool<List<Throwable>> throwableListPool = FactoryPools.threadSafeList();
    private final ModelLoaderRegistry modelLoaderRegistry = new ModelLoaderRegistry(this.throwableListPool);
    private final EncoderRegistry encoderRegistry = new EncoderRegistry();
    private final ResourceDecoderRegistry decoderRegistry = new ResourceDecoderRegistry();
    private final ResourceEncoderRegistry resourceEncoderRegistry = new ResourceEncoderRegistry();
    private final DataRewinderRegistry dataRewinderRegistry = new DataRewinderRegistry();
    private final TranscoderRegistry transcoderRegistry = new TranscoderRegistry();
    private final ImageHeaderParserRegistry imageHeaderParserRegistry = new ImageHeaderParserRegistry();

    public Registry() {
        setResourceDecoderBucketPriorityList(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    @AbstractC0208af
    @Deprecated
    public <Data> Registry register(@AbstractC0208af Class<Data> cls, @AbstractC0208af Encoder<Data> encoder) {
        return append(cls, encoder);
    }

    @AbstractC0208af
    public <Data> Registry append(@AbstractC0208af Class<Data> cls, @AbstractC0208af Encoder<Data> encoder) {
        this.encoderRegistry.append(cls, encoder);
        return this;
    }

    @AbstractC0208af
    public <Data> Registry prepend(@AbstractC0208af Class<Data> cls, @AbstractC0208af Encoder<Data> encoder) {
        this.encoderRegistry.prepend(cls, encoder);
        return this;
    }

    @AbstractC0208af
    public <Data, TResource> Registry append(@AbstractC0208af Class<Data> cls, @AbstractC0208af Class<TResource> cls2, @AbstractC0208af ResourceDecoder<Data, TResource> resourceDecoder) {
        append(BUCKET_APPEND_ALL, cls, cls2, resourceDecoder);
        return this;
    }

    @AbstractC0208af
    public <Data, TResource> Registry append(@AbstractC0208af String str, @AbstractC0208af Class<Data> cls, @AbstractC0208af Class<TResource> cls2, @AbstractC0208af ResourceDecoder<Data, TResource> resourceDecoder) {
        this.decoderRegistry.append(str, resourceDecoder, cls, cls2);
        return this;
    }

    @AbstractC0208af
    public <Data, TResource> Registry prepend(@AbstractC0208af Class<Data> cls, @AbstractC0208af Class<TResource> cls2, @AbstractC0208af ResourceDecoder<Data, TResource> resourceDecoder) {
        prepend(BUCKET_PREPEND_ALL, cls, cls2, resourceDecoder);
        return this;
    }

    @AbstractC0208af
    public <Data, TResource> Registry prepend(@AbstractC0208af String str, @AbstractC0208af Class<Data> cls, @AbstractC0208af Class<TResource> cls2, @AbstractC0208af ResourceDecoder<Data, TResource> resourceDecoder) {
        this.decoderRegistry.prepend(str, resourceDecoder, cls, cls2);
        return this;
    }

    @AbstractC0208af
    public final Registry setResourceDecoderBucketPriorityList(@AbstractC0208af List<String> list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, BUCKET_PREPEND_ALL);
        arrayList.add(BUCKET_APPEND_ALL);
        this.decoderRegistry.setBucketPriorityList(arrayList);
        return this;
    }

    @AbstractC0208af
    @Deprecated
    public <TResource> Registry register(@AbstractC0208af Class<TResource> cls, @AbstractC0208af ResourceEncoder<TResource> resourceEncoder) {
        return append((Class) cls, (ResourceEncoder) resourceEncoder);
    }

    @AbstractC0208af
    public <TResource> Registry append(@AbstractC0208af Class<TResource> cls, @AbstractC0208af ResourceEncoder<TResource> resourceEncoder) {
        this.resourceEncoderRegistry.append(cls, resourceEncoder);
        return this;
    }

    @AbstractC0208af
    public <TResource> Registry prepend(@AbstractC0208af Class<TResource> cls, @AbstractC0208af ResourceEncoder<TResource> resourceEncoder) {
        this.resourceEncoderRegistry.prepend(cls, resourceEncoder);
        return this;
    }

    @AbstractC0208af
    public Registry register(@AbstractC0208af DataRewinder.Factory<?> factory) {
        this.dataRewinderRegistry.register(factory);
        return this;
    }

    @AbstractC0208af
    public <TResource, Transcode> Registry register(@AbstractC0208af Class<TResource> cls, @AbstractC0208af Class<Transcode> cls2, @AbstractC0208af ResourceTranscoder<TResource, Transcode> resourceTranscoder) {
        this.transcoderRegistry.register(cls, cls2, resourceTranscoder);
        return this;
    }

    @AbstractC0208af
    public Registry register(@AbstractC0208af ImageHeaderParser imageHeaderParser) {
        this.imageHeaderParserRegistry.add(imageHeaderParser);
        return this;
    }

    @AbstractC0208af
    public <Model, Data> Registry append(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<Model, Data> modelLoaderFactory) {
        this.modelLoaderRegistry.append(cls, cls2, modelLoaderFactory);
        return this;
    }

    @AbstractC0208af
    public <Model, Data> Registry prepend(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<Model, Data> modelLoaderFactory) {
        this.modelLoaderRegistry.prepend(cls, cls2, modelLoaderFactory);
        return this;
    }

    @AbstractC0208af
    public <Model, Data> Registry replace(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        this.modelLoaderRegistry.replace(cls, cls2, modelLoaderFactory);
        return this;
    }

    @AbstractC0209ag
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> getLoadPath(@AbstractC0208af Class<Data> cls, @AbstractC0208af Class<TResource> cls2, @AbstractC0208af Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> loadPath = this.loadPathCache.get(cls, cls2, cls3);
        if (this.loadPathCache.isEmptyLoadPath(loadPath)) {
            return null;
        }
        if (loadPath == null) {
            List<DecodePath<Data, TResource, Transcode>> decodePaths = getDecodePaths(cls, cls2, cls3);
            loadPath = decodePaths.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, decodePaths, this.throwableListPool);
            this.loadPathCache.put(cls, cls2, cls3, loadPath);
        }
        return loadPath;
    }

    @AbstractC0208af
    private <Data, TResource, Transcode> List<DecodePath<Data, TResource, Transcode>> getDecodePaths(@AbstractC0208af Class<Data> cls, @AbstractC0208af Class<TResource> cls2, @AbstractC0208af Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.decoderRegistry.getResourceClasses(cls, cls2)) {
            for (Class cls5 : this.transcoderRegistry.getTranscodeClasses(cls4, cls3)) {
                arrayList.add(new DecodePath(cls, cls4, cls5, this.decoderRegistry.getDecoders(cls, cls4), this.transcoderRegistry.get(cls4, cls5), this.throwableListPool));
            }
        }
        return arrayList;
    }

    @AbstractC0208af
    public <Model, TResource, Transcode> List<Class<?>> getRegisteredResourceClasses(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<TResource> cls2, @AbstractC0208af Class<Transcode> cls3) {
        List<Class<?>> list = this.modelToResourceClassCache.get(cls, cls2);
        if (list == null) {
            list = new ArrayList<>();
            for (Class<?> cls4 : this.modelLoaderRegistry.getDataClasses(cls)) {
                for (Class<?> cls5 : this.decoderRegistry.getResourceClasses(cls4, cls2)) {
                    if (!this.transcoderRegistry.getTranscodeClasses(cls5, cls3).isEmpty() && !list.contains(cls5)) {
                        list.add(cls5);
                    }
                }
            }
            this.modelToResourceClassCache.put(cls, cls2, Collections.unmodifiableList(list));
        }
        return list;
    }

    public boolean isResourceEncoderAvailable(@AbstractC0208af Resource<?> resource) {
        return this.resourceEncoderRegistry.get(resource.getResourceClass()) != null;
    }

    @AbstractC0208af
    public <X> ResourceEncoder<X> getResultEncoder(@AbstractC0208af Resource<X> resource) throws NoResultEncoderAvailableException {
        ResourceEncoder<X> resourceEncoder = this.resourceEncoderRegistry.get(resource.getResourceClass());
        if (resourceEncoder != null) {
            return resourceEncoder;
        }
        throw new NoResultEncoderAvailableException(resource.getResourceClass());
    }

    @AbstractC0208af
    public <X> Encoder<X> getSourceEncoder(@AbstractC0208af X x) throws NoSourceEncoderAvailableException {
        Encoder<X> encoder = this.encoderRegistry.getEncoder(x.getClass());
        if (encoder != null) {
            return encoder;
        }
        throw new NoSourceEncoderAvailableException(x.getClass());
    }

    @AbstractC0208af
    public <X> DataRewinder<X> getRewinder(@AbstractC0208af X x) {
        return this.dataRewinderRegistry.build(x);
    }

    @AbstractC0208af
    public <Model> List<ModelLoader<Model, ?>> getModelLoaders(@AbstractC0208af Model model) {
        List<ModelLoader<Model, ?>> modelLoaders = this.modelLoaderRegistry.getModelLoaders(model);
        if (!modelLoaders.isEmpty()) {
            return modelLoaders;
        }
        throw new NoModelLoaderAvailableException(model);
    }

    @AbstractC0208af
    public List<ImageHeaderParser> getImageHeaderParsers() {
        List<ImageHeaderParser> parsers = this.imageHeaderParserRegistry.getParsers();
        if (!parsers.isEmpty()) {
            return parsers;
        }
        throw new NoImageHeaderParserException();
    }

    /* renamed from: jc.glide.Registry$NoModelLoaderAvailableException */
    /* loaded from: classes.dex */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@AbstractC0208af Object obj) {
            super("Failed to find any ModelLoaders for model: " + obj);
        }

        public NoModelLoaderAvailableException(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* renamed from: jc.glide.Registry$NoResultEncoderAvailableException */
    /* loaded from: classes.dex */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@AbstractC0208af Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* renamed from: jc.glide.Registry$NoSourceEncoderAvailableException */
    /* loaded from: classes.dex */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@AbstractC0208af Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    /* renamed from: jc.glide.Registry$MissingComponentException */
    /* loaded from: classes.dex */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@AbstractC0208af String str) {
            super(str);
        }
    }

    /* renamed from: jc.glide.Registry$NoImageHeaderParserException */
    /* loaded from: classes.dex */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }
}
