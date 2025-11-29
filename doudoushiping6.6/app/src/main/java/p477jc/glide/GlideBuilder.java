package p477jc.glide;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.ArrayMap;
import java.util.Map;
import p477jc.glide.load.engine.Engine;
import p477jc.glide.load.engine.bitmap_recycle.ArrayPool;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import p477jc.glide.load.engine.bitmap_recycle.LruArrayPool;
import p477jc.glide.load.engine.bitmap_recycle.LruBitmapPool;
import p477jc.glide.load.engine.cache.DiskCache;
import p477jc.glide.load.engine.cache.InternalCacheDiskCacheFactory;
import p477jc.glide.load.engine.cache.LruResourceCache;
import p477jc.glide.load.engine.cache.MemoryCache;
import p477jc.glide.load.engine.cache.MemorySizeCalculator;
import p477jc.glide.load.engine.executor.GlideExecutor;
import p477jc.glide.manager.ConnectivityMonitorFactory;
import p477jc.glide.manager.DefaultConnectivityMonitorFactory;
import p477jc.glide.manager.RequestManagerRetriever;
import p477jc.glide.request.RequestOptions;

/* renamed from: jc.glide.GlideBuilder */
/* loaded from: classes.dex */
public final class GlideBuilder {
    private GlideExecutor animationExecutor;
    private ArrayPool arrayPool;
    private BitmapPool bitmapPool;
    private ConnectivityMonitorFactory connectivityMonitorFactory;
    private GlideExecutor diskCacheExecutor;
    private DiskCache.Factory diskCacheFactory;
    private Engine engine;
    private boolean isActiveResourceRetentionAllowed;
    private MemoryCache memoryCache;
    private MemorySizeCalculator memorySizeCalculator;
    @AbstractC0209ag
    private RequestManagerRetriever.RequestManagerFactory requestManagerFactory;
    private GlideExecutor sourceExecutor;
    private final Map<Class<?>, TransitionOptions<?, ?>> defaultTransitionOptions = new ArrayMap();
    private int logLevel = 4;
    private RequestOptions defaultRequestOptions = new RequestOptions();

    @AbstractC0208af
    public GlideBuilder setBitmapPool(@AbstractC0209ag BitmapPool bitmapPool) {
        this.bitmapPool = bitmapPool;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setArrayPool(@AbstractC0209ag ArrayPool arrayPool) {
        this.arrayPool = arrayPool;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setMemoryCache(@AbstractC0209ag MemoryCache memoryCache) {
        this.memoryCache = memoryCache;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setDiskCache(@AbstractC0209ag DiskCache.Factory factory) {
        this.diskCacheFactory = factory;
        return this;
    }

    @Deprecated
    public GlideBuilder setResizeExecutor(@AbstractC0209ag GlideExecutor glideExecutor) {
        return setSourceExecutor(glideExecutor);
    }

    @AbstractC0208af
    public GlideBuilder setSourceExecutor(@AbstractC0209ag GlideExecutor glideExecutor) {
        this.sourceExecutor = glideExecutor;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setDiskCacheExecutor(@AbstractC0209ag GlideExecutor glideExecutor) {
        this.diskCacheExecutor = glideExecutor;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setAnimationExecutor(@AbstractC0209ag GlideExecutor glideExecutor) {
        this.animationExecutor = glideExecutor;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setDefaultRequestOptions(@AbstractC0209ag RequestOptions requestOptions) {
        this.defaultRequestOptions = requestOptions;
        return this;
    }

    @AbstractC0208af
    public <T> GlideBuilder setDefaultTransitionOptions(@AbstractC0208af Class<T> cls, @AbstractC0209ag TransitionOptions<?, T> transitionOptions) {
        this.defaultTransitionOptions.put(cls, transitionOptions);
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setMemorySizeCalculator(@AbstractC0208af MemorySizeCalculator.Builder builder) {
        return setMemorySizeCalculator(builder.build());
    }

    @AbstractC0208af
    public GlideBuilder setMemorySizeCalculator(@AbstractC0209ag MemorySizeCalculator memorySizeCalculator) {
        this.memorySizeCalculator = memorySizeCalculator;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setConnectivityMonitorFactory(@AbstractC0209ag ConnectivityMonitorFactory connectivityMonitorFactory) {
        this.connectivityMonitorFactory = connectivityMonitorFactory;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setLogLevel(int i) {
        if (i < 2 || i > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.logLevel = i;
        return this;
    }

    @AbstractC0208af
    public GlideBuilder setIsActiveResourceRetentionAllowed(boolean z) {
        this.isActiveResourceRetentionAllowed = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setRequestManagerFactory(@AbstractC0209ag RequestManagerRetriever.RequestManagerFactory requestManagerFactory) {
        this.requestManagerFactory = requestManagerFactory;
    }

    GlideBuilder setEngine(Engine engine) {
        this.engine = engine;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public Glide build(@AbstractC0208af Context context) {
        if (this.sourceExecutor == null) {
            this.sourceExecutor = GlideExecutor.newSourceExecutor();
        }
        if (this.diskCacheExecutor == null) {
            this.diskCacheExecutor = GlideExecutor.newDiskCacheExecutor();
        }
        if (this.animationExecutor == null) {
            this.animationExecutor = GlideExecutor.newAnimationExecutor();
        }
        if (this.memorySizeCalculator == null) {
            this.memorySizeCalculator = new MemorySizeCalculator.Builder(context).build();
        }
        if (this.connectivityMonitorFactory == null) {
            this.connectivityMonitorFactory = new DefaultConnectivityMonitorFactory();
        }
        if (this.bitmapPool == null) {
            int bitmapPoolSize = this.memorySizeCalculator.getBitmapPoolSize();
            if (bitmapPoolSize > 0) {
                this.bitmapPool = new LruBitmapPool(bitmapPoolSize);
            } else {
                this.bitmapPool = new BitmapPoolAdapter();
            }
        }
        if (this.arrayPool == null) {
            this.arrayPool = new LruArrayPool(this.memorySizeCalculator.getArrayPoolSizeInBytes());
        }
        if (this.memoryCache == null) {
            this.memoryCache = new LruResourceCache(this.memorySizeCalculator.getMemoryCacheSize());
        }
        if (this.diskCacheFactory == null) {
            this.diskCacheFactory = new InternalCacheDiskCacheFactory(context);
        }
        if (this.engine == null) {
            this.engine = new Engine(this.memoryCache, this.diskCacheFactory, this.diskCacheExecutor, this.sourceExecutor, GlideExecutor.newUnlimitedSourceExecutor(), GlideExecutor.newAnimationExecutor(), this.isActiveResourceRetentionAllowed);
        }
        return new Glide(context, this.engine, this.memoryCache, this.bitmapPool, this.arrayPool, new RequestManagerRetriever(this.requestManagerFactory), this.connectivityMonitorFactory, this.logLevel, this.defaultRequestOptions.lock(), this.defaultTransitionOptions);
    }
}
