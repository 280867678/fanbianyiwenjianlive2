package com.jess.arms.di.module;

import android.app.Application;
import androidx.annotation.NonNull;
import com.jess.arms.integration.cache.Cache;
import com.jess.arms.integration.cache.Cache$Factory;
import com.jess.arms.integration.cache.CacheType;
import com.jess.arms.integration.cache.IntelligentCache;
import com.jess.arms.integration.cache.LruCache;

class GlobalConfigModule$1 implements Cache$Factory {
    final /* synthetic */ GlobalConfigModule this$0;
    final /* synthetic */ Application val$application;

    GlobalConfigModule$1(GlobalConfigModule globalConfigModule, Application application) {
        this.this$0 = globalConfigModule;
        this.val$application = application;
    }

    @NonNull
    public Cache build(CacheType cacheType) {
        int cacheTypeId = cacheType.getCacheTypeId();
        if (cacheTypeId == 2 || cacheTypeId == 3 || cacheTypeId == 4) {
            return new IntelligentCache(cacheType.calculateCacheSize(this.val$application));
        }
        return new LruCache(cacheType.calculateCacheSize(this.val$application));
    }
}
