package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.HomeContentContract$Model;
import com.seven.movie.home.mvp.contract.HomeContentContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class HomeContentPresenter_Factory implements Factory<HomeContentPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HomeContentContract$Model> modelProvider;
    private final Provider<HomeContentContract$View> rootViewProvider;

    public HomeContentPresenter_Factory(Provider<HomeContentContract$Model> provider, Provider<HomeContentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public HomeContentPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HomeContentPresenter provideInstance(Provider<HomeContentContract$Model> provider, Provider<HomeContentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter homeContentPresenter = new HomeContentPresenter((HomeContentContract$Model) provider.get(), (HomeContentContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(homeContentPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(homeContentPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(homeContentPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(homeContentPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(homeContentPresenter, (IRepositoryManager) provider7.get());
        return homeContentPresenter;
    }

    public static HomeContentPresenter_Factory create(Provider<HomeContentContract$Model> provider, Provider<HomeContentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HomeContentPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HomeContentPresenter newHomeContentPresenter(HomeContentContract$Model homeContentContract$Model, HomeContentContract$View homeContentContract$View) {
        return new HomeContentPresenter(homeContentContract$Model, homeContentContract$View);
    }
}
