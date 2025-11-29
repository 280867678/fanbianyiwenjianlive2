package com.jess.arms.http.imageloader.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.DiskCache.Factory;
import com.bumptech.glide.load.engine.cache.DiskLruCacheWrapper;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator.Builder;
import com.bumptech.glide.module.AppGlideModule;
import com.danikula.videocache.file.strategy.StorageCacheManager;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.BaseImageLoaderStrategy;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DataHelper;
import java.io.File;

@GlideModule
public class GlideConfiguration extends AppGlideModule {
    public static final int IMAGE_DISK_CACHE_MAX_SIZE = 314572800;

    public boolean isManifestParsingEnabled() {
        return false;
    }

    public void registerComponents(@NonNull Context context, @NonNull Glide glide, @NonNull Registry registry) {
    }

    public void applyOptions(@NonNull Context context, @NonNull GlideBuilder glideBuilder) {
        final AppComponent obtainAppComponentFromContext = ArmsUtils.obtainAppComponentFromContext(context);
        glideBuilder.setDiskCache(new Factory() {
            public DiskCache build() {
                return DiskLruCacheWrapper.create(DataHelper.makeDirs(new File(obtainAppComponentFromContext.cacheFile(), "Glide")), StorageCacheManager.MEM_UNIT_300_M);
            }
        });
        MemorySizeCalculator build = new Builder(context).build();
        int memoryCacheSize = build.getMemoryCacheSize();
        int bitmapPoolSize = build.getBitmapPoolSize();
        double d = (double) memoryCacheSize;
        Double.isNaN(d);
        memoryCacheSize = (int) ((d * 1.2d) * 1.5d);
        double d2 = (double) bitmapPoolSize;
        Double.isNaN(d2);
        bitmapPoolSize = (int) ((d2 * 1.2d) * 1.5d);
        glideBuilder.setMemoryCache(new LruResourceCache((long) memoryCacheSize));
        glideBuilder.setBitmapPool(new LruBitmapPool((long) bitmapPoolSize));
        BaseImageLoaderStrategy loadImgStrategy = obtainAppComponentFromContext.imageLoader().getLoadImgStrategy();
        if (loadImgStrategy != null && (loadImgStrategy instanceof GlideAppliesOptions)) {
            ((GlideAppliesOptions) loadImgStrategy).applyGlideOptions(context, glideBuilder);
        }
    }
}
