package com.jess.arms.integration;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.jess.arms.integration.cache.Cache;
import com.jess.arms.integration.cache.Cache$Factory;
import com.jess.arms.integration.cache.CacheType;
import com.jess.arms.utils.Preconditions;
import dagger.Lazy;
import io.rx_cache2.internal.RxCache;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import javax.inject.Inject;
import javax.inject.Singleton;
import retrofit2.Retrofit;

@Singleton
public class RepositoryManager implements IRepositoryManager {
    @Inject
    Application mApplication;
    private Cache<String, Object> mCacheServiceCache;
    @Inject
    Cache$Factory mCachefactory;
    @Inject
    Lazy<Retrofit> mRetrofit;
    private Cache<String, Object> mRetrofitServiceCache;
    @Inject
    Lazy<RxCache> mRxCache;

    @NonNull
    public synchronized <T> T obtainRetrofitService(@NonNull Class<T> cls) {
        return createWrapperService(cls);
    }

    private <T> T createWrapperService(Class<T> cls) {
        Preconditions.checkNotNull(cls, "serviceClass == null");
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new RepositoryManager$1(this, cls));
    }

    private <T> T getRetrofitService(Class<T> cls) {
        if (this.mRetrofitServiceCache == null) {
            this.mRetrofitServiceCache = this.mCachefactory.build(CacheType.RETROFIT_SERVICE_CACHE);
        }
        Preconditions.checkNotNull(this.mRetrofitServiceCache, "Cannot return null from a Cache.Factory#build(int) method");
        T t = this.mRetrofitServiceCache.get(cls.getCanonicalName());
        if (t != null) {
            return t;
        }
        t = ((Retrofit) this.mRetrofit.get()).create(cls);
        this.mRetrofitServiceCache.put(cls.getCanonicalName(), t);
        return t;
    }

    private <T> Method getRetrofitMethod(T t, Method method) throws NoSuchMethodException {
        return t.getClass().getMethod(method.getName(), method.getParameterTypes());
    }

    @NonNull
    public synchronized <T> T obtainCacheService(@NonNull Class<T> cls) {
        T t;
        Preconditions.checkNotNull(cls, "cacheClass == null");
        if (this.mCacheServiceCache == null) {
            this.mCacheServiceCache = this.mCachefactory.build(CacheType.CACHE_SERVICE_CACHE);
        }
        Preconditions.checkNotNull(this.mCacheServiceCache, "Cannot return null from a Cache.Factory#build(int) method");
        t = this.mCacheServiceCache.get(cls.getCanonicalName());
        if (t == null) {
            t = ((RxCache) this.mRxCache.get()).using(cls);
            this.mCacheServiceCache.put(cls.getCanonicalName(), t);
        }
        return t;
    }

    public void clearAllCache() {
        ((RxCache) this.mRxCache.get()).evictAll().subscribe();
    }

    @NonNull
    public Context getContext() {
        return this.mApplication;
    }
}
