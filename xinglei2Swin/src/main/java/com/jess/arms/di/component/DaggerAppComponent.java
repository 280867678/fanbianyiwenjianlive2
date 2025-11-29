package com.jess.arms.di.component;

import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.google.gson.Gson;
import com.jess.arms.base.delegate.AppDelegate;
import com.jess.arms.base.delegate.AppDelegate_MembersInjector;
import com.jess.arms.di.module.AppModule.GsonConfiguration;
import com.jess.arms.di.module.AppModule_ProvideAppManagerFactory;
import com.jess.arms.di.module.AppModule_ProvideExtrasFactory;
import com.jess.arms.di.module.AppModule_ProvideFragmentLifecyclesFactory;
import com.jess.arms.di.module.AppModule_ProvideGsonFactory;
import com.jess.arms.di.module.ClientModule.OkhttpConfiguration;
import com.jess.arms.di.module.ClientModule.RetrofitConfiguration;
import com.jess.arms.di.module.ClientModule.RxCacheConfiguration;
import com.jess.arms.di.module.ClientModule_ProRxErrorHandlerFactory;
import com.jess.arms.di.module.ClientModule_ProvideClientBuilderFactory;
import com.jess.arms.di.module.ClientModule_ProvideClientFactory;
import com.jess.arms.di.module.ClientModule_ProvideRetrofitBuilderFactory;
import com.jess.arms.di.module.ClientModule_ProvideRetrofitFactory;
import com.jess.arms.di.module.ClientModule_ProvideRxCacheDirectoryFactory;
import com.jess.arms.di.module.ClientModule_ProvideRxCacheFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideBaseUrlFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideCacheFactoryFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideCacheFileFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideExecutorServiceFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideFormatPrinterFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideGlobalHttpHandlerFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideGsonConfigurationFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideImageLoaderStrategyFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideInterceptorsFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideOkhttpConfigurationFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvidePrintHttpLogLevelFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideResponseErrorListenerFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideRetrofitConfigurationFactory;
import com.jess.arms.di.module.GlobalConfigModule_ProvideRxCacheConfigurationFactory;
import com.jess.arms.http.GlobalHttpHandler;
import com.jess.arms.http.imageloader.BaseImageLoaderStrategy;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.http.imageloader.ImageLoader_Factory;
import com.jess.arms.http.log.FormatPrinter;
import com.jess.arms.http.log.RequestInterceptor;
import com.jess.arms.http.log.RequestInterceptor$Level;
import com.jess.arms.http.log.RequestInterceptor_Factory;
import com.jess.arms.integration.ActivityLifecycle;
import com.jess.arms.integration.ActivityLifecycle_Factory;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.FragmentLifecycle;
import com.jess.arms.integration.FragmentLifecycle_Factory;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.integration.RepositoryManager;
import com.jess.arms.integration.RepositoryManager_Factory;
import com.jess.arms.integration.cache.Cache;
import com.jess.arms.integration.cache.Cache$Factory;
import com.jess.arms.integration.lifecycle.ActivityLifecycleForRxLifecycle;
import com.jess.arms.integration.lifecycle.ActivityLifecycleForRxLifecycle_Factory;
import com.jess.arms.integration.lifecycle.FragmentLifecycleForRxLifecycle;
import com.jess.arms.integration.lifecycle.FragmentLifecycleForRxLifecycle_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import io.rx_cache2.internal.RxCache;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import retrofit2.Retrofit;

public final class DaggerAppComponent implements AppComponent {
    private Provider<ActivityLifecycleForRxLifecycle> activityLifecycleForRxLifecycleProvider;
    private Provider<ActivityLifecycle> activityLifecycleProvider;
    private Application application;
    private Provider<Application> applicationProvider;
    private Provider<FragmentLifecycleForRxLifecycle> fragmentLifecycleForRxLifecycleProvider;
    private Provider<FragmentLifecycle> fragmentLifecycleProvider;
    private Provider<ImageLoader> imageLoaderProvider;
    private Provider<RxErrorHandler> proRxErrorHandlerProvider;
    private Provider<AppManager> provideAppManagerProvider;
    private Provider<HttpUrl> provideBaseUrlProvider;
    private Provider<Cache$Factory> provideCacheFactoryProvider;
    private Provider<File> provideCacheFileProvider;
    private Provider<Builder> provideClientBuilderProvider;
    private Provider<OkHttpClient> provideClientProvider;
    private Provider<ExecutorService> provideExecutorServiceProvider;
    private Provider<Cache<String, Object>> provideExtrasProvider;
    private Provider<FormatPrinter> provideFormatPrinterProvider;
    private Provider<List<FragmentLifecycleCallbacks>> provideFragmentLifecyclesProvider;
    private Provider<GlobalHttpHandler> provideGlobalHttpHandlerProvider;
    private Provider<GsonConfiguration> provideGsonConfigurationProvider;
    private Provider<Gson> provideGsonProvider;
    private Provider<BaseImageLoaderStrategy> provideImageLoaderStrategyProvider;
    private Provider<List<Interceptor>> provideInterceptorsProvider;
    private Provider<OkhttpConfiguration> provideOkhttpConfigurationProvider;
    private Provider<RequestInterceptor$Level> providePrintHttpLogLevelProvider;
    private Provider<ResponseErrorListener> provideResponseErrorListenerProvider;
    private Provider<Retrofit.Builder> provideRetrofitBuilderProvider;
    private Provider<RetrofitConfiguration> provideRetrofitConfigurationProvider;
    private Provider<Retrofit> provideRetrofitProvider;
    private Provider<RxCacheConfiguration> provideRxCacheConfigurationProvider;
    private Provider<File> provideRxCacheDirectoryProvider;
    private Provider<RxCache> provideRxCacheProvider;
    private Provider<RepositoryManager> repositoryManagerProvider;
    private Provider<RequestInterceptor> requestInterceptorProvider;

    private DaggerAppComponent(DaggerAppComponent$Builder daggerAppComponent$Builder) {
        initialize(daggerAppComponent$Builder);
    }

    public static AppComponent.Builder builder() {
        return new DaggerAppComponent$Builder(null);
    }

    private void initialize(DaggerAppComponent$Builder daggerAppComponent$Builder) {
        this.application = DaggerAppComponent$Builder.access$100(daggerAppComponent$Builder);
        this.applicationProvider = InstanceFactory.create(DaggerAppComponent$Builder.access$100(daggerAppComponent$Builder));
        this.provideAppManagerProvider = DoubleCheck.provider(AppModule_ProvideAppManagerFactory.create(this.applicationProvider));
        this.provideRetrofitConfigurationProvider = DoubleCheck.provider(GlobalConfigModule_ProvideRetrofitConfigurationFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideRetrofitBuilderProvider = DoubleCheck.provider(ClientModule_ProvideRetrofitBuilderFactory.create());
        this.provideOkhttpConfigurationProvider = DoubleCheck.provider(GlobalConfigModule_ProvideOkhttpConfigurationFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideClientBuilderProvider = DoubleCheck.provider(ClientModule_ProvideClientBuilderFactory.create());
        this.provideGlobalHttpHandlerProvider = DoubleCheck.provider(GlobalConfigModule_ProvideGlobalHttpHandlerFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideFormatPrinterProvider = DoubleCheck.provider(GlobalConfigModule_ProvideFormatPrinterFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.providePrintHttpLogLevelProvider = DoubleCheck.provider(GlobalConfigModule_ProvidePrintHttpLogLevelFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.requestInterceptorProvider = DoubleCheck.provider(RequestInterceptor_Factory.create(this.provideGlobalHttpHandlerProvider, this.provideFormatPrinterProvider, this.providePrintHttpLogLevelProvider));
        this.provideInterceptorsProvider = DoubleCheck.provider(GlobalConfigModule_ProvideInterceptorsFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideExecutorServiceProvider = DoubleCheck.provider(GlobalConfigModule_ProvideExecutorServiceFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideClientProvider = DoubleCheck.provider(ClientModule_ProvideClientFactory.create(this.applicationProvider, this.provideOkhttpConfigurationProvider, this.provideClientBuilderProvider, this.requestInterceptorProvider, this.provideInterceptorsProvider, this.provideGlobalHttpHandlerProvider, this.provideExecutorServiceProvider));
        this.provideBaseUrlProvider = DoubleCheck.provider(GlobalConfigModule_ProvideBaseUrlFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideGsonConfigurationProvider = DoubleCheck.provider(GlobalConfigModule_ProvideGsonConfigurationFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideGsonProvider = DoubleCheck.provider(AppModule_ProvideGsonFactory.create(this.applicationProvider, this.provideGsonConfigurationProvider));
        this.provideRetrofitProvider = DoubleCheck.provider(ClientModule_ProvideRetrofitFactory.create(this.applicationProvider, this.provideRetrofitConfigurationProvider, this.provideRetrofitBuilderProvider, this.provideClientProvider, this.provideBaseUrlProvider, this.provideGsonProvider));
        this.provideRxCacheConfigurationProvider = DoubleCheck.provider(GlobalConfigModule_ProvideRxCacheConfigurationFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.provideCacheFileProvider = DoubleCheck.provider(GlobalConfigModule_ProvideCacheFileFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder), this.applicationProvider));
        this.provideRxCacheDirectoryProvider = DoubleCheck.provider(ClientModule_ProvideRxCacheDirectoryFactory.create(this.provideCacheFileProvider));
        this.provideRxCacheProvider = DoubleCheck.provider(ClientModule_ProvideRxCacheFactory.create(this.applicationProvider, this.provideRxCacheConfigurationProvider, this.provideRxCacheDirectoryProvider, this.provideGsonProvider));
        this.provideCacheFactoryProvider = DoubleCheck.provider(GlobalConfigModule_ProvideCacheFactoryFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder), this.applicationProvider));
        this.repositoryManagerProvider = DoubleCheck.provider(RepositoryManager_Factory.create(this.provideRetrofitProvider, this.provideRxCacheProvider, this.applicationProvider, this.provideCacheFactoryProvider));
        this.provideResponseErrorListenerProvider = DoubleCheck.provider(GlobalConfigModule_ProvideResponseErrorListenerFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.proRxErrorHandlerProvider = DoubleCheck.provider(ClientModule_ProRxErrorHandlerFactory.create(this.applicationProvider, this.provideResponseErrorListenerProvider));
        this.provideImageLoaderStrategyProvider = DoubleCheck.provider(GlobalConfigModule_ProvideImageLoaderStrategyFactory.create(DaggerAppComponent$Builder.access$200(daggerAppComponent$Builder)));
        this.imageLoaderProvider = DoubleCheck.provider(ImageLoader_Factory.create(this.provideImageLoaderStrategyProvider));
        this.provideExtrasProvider = DoubleCheck.provider(AppModule_ProvideExtrasFactory.create(this.provideCacheFactoryProvider));
        this.fragmentLifecycleProvider = DoubleCheck.provider(FragmentLifecycle_Factory.create());
        this.provideFragmentLifecyclesProvider = DoubleCheck.provider(AppModule_ProvideFragmentLifecyclesFactory.create());
        this.activityLifecycleProvider = DoubleCheck.provider(ActivityLifecycle_Factory.create(this.provideAppManagerProvider, this.applicationProvider, this.provideExtrasProvider, this.fragmentLifecycleProvider, this.provideFragmentLifecyclesProvider));
        this.fragmentLifecycleForRxLifecycleProvider = DoubleCheck.provider(FragmentLifecycleForRxLifecycle_Factory.create());
        this.activityLifecycleForRxLifecycleProvider = DoubleCheck.provider(ActivityLifecycleForRxLifecycle_Factory.create(this.fragmentLifecycleForRxLifecycleProvider));
    }

    public Application application() {
        return this.application;
    }

    public AppManager appManager() {
        return (AppManager) this.provideAppManagerProvider.get();
    }

    public IRepositoryManager repositoryManager() {
        return (IRepositoryManager) this.repositoryManagerProvider.get();
    }

    public RxErrorHandler rxErrorHandler() {
        return (RxErrorHandler) this.proRxErrorHandlerProvider.get();
    }

    public ImageLoader imageLoader() {
        return (ImageLoader) this.imageLoaderProvider.get();
    }

    public OkHttpClient okHttpClient() {
        return (OkHttpClient) this.provideClientProvider.get();
    }

    public Gson gson() {
        return (Gson) this.provideGsonProvider.get();
    }

    public File cacheFile() {
        return (File) this.provideCacheFileProvider.get();
    }

    public Cache<String, Object> extras() {
        return (Cache) this.provideExtrasProvider.get();
    }

    public Cache$Factory cacheFactory() {
        return (Cache$Factory) this.provideCacheFactoryProvider.get();
    }

    public ExecutorService executorService() {
        return (ExecutorService) this.provideExecutorServiceProvider.get();
    }

    public void inject(AppDelegate appDelegate) {
        injectAppDelegate(appDelegate);
    }

    private AppDelegate injectAppDelegate(AppDelegate appDelegate) {
        AppDelegate_MembersInjector.injectMActivityLifecycle(appDelegate, (ActivityLifecycleCallbacks) this.activityLifecycleProvider.get());
        AppDelegate_MembersInjector.injectMActivityLifecycleForRxLifecycle(appDelegate, (ActivityLifecycleCallbacks) this.activityLifecycleForRxLifecycleProvider.get());
        return appDelegate;
    }
}
