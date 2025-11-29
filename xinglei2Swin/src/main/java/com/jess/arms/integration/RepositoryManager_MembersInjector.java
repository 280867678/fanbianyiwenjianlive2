package com.jess.arms.integration;

import android.app.Application;
import com.jess.arms.integration.cache.Cache$Factory;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import io.rx_cache2.internal.RxCache;
import javax.inject.Provider;
import retrofit2.Retrofit;

public final class RepositoryManager_MembersInjector implements MembersInjector<RepositoryManager> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Cache$Factory> mCachefactoryProvider;
    private final Provider<Retrofit> mRetrofitProvider;
    private final Provider<RxCache> mRxCacheProvider;

    public RepositoryManager_MembersInjector(Provider<Retrofit> provider, Provider<RxCache> provider2, Provider<Application> provider3, Provider<Cache$Factory> provider4) {
        this.mRetrofitProvider = provider;
        this.mRxCacheProvider = provider2;
        this.mApplicationProvider = provider3;
        this.mCachefactoryProvider = provider4;
    }

    public static MembersInjector<RepositoryManager> create(Provider<Retrofit> provider, Provider<RxCache> provider2, Provider<Application> provider3, Provider<Cache$Factory> provider4) {
        return new RepositoryManager_MembersInjector(provider, provider2, provider3, provider4);
    }

    public void injectMembers(RepositoryManager repositoryManager) {
        injectMRetrofit(repositoryManager, DoubleCheck.lazy(this.mRetrofitProvider));
        injectMRxCache(repositoryManager, DoubleCheck.lazy(this.mRxCacheProvider));
        injectMApplication(repositoryManager, (Application) this.mApplicationProvider.get());
        injectMCachefactory(repositoryManager, (Cache$Factory) this.mCachefactoryProvider.get());
    }

    public static void injectMRetrofit(RepositoryManager repositoryManager, Lazy<Retrofit> lazy) {
        repositoryManager.mRetrofit = lazy;
    }

    public static void injectMRxCache(RepositoryManager repositoryManager, Lazy<RxCache> lazy) {
        repositoryManager.mRxCache = lazy;
    }

    public static void injectMApplication(RepositoryManager repositoryManager, Application application) {
        repositoryManager.mApplication = application;
    }

    public static void injectMCachefactory(RepositoryManager repositoryManager, Cache$Factory cache$Factory) {
        repositoryManager.mCachefactory = cache$Factory;
    }
}
