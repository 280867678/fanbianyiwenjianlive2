package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.HomeContentContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class HomeContentPresenter_Factory implements Factory<HomeContentPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HomeContentContract.Model> modelProvider;
    private final Provider<HomeContentContract.View> rootViewProvider;

    public HomeContentPresenter_Factory(Provider<HomeContentContract.Model> provider, Provider<HomeContentContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public HomeContentPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HomeContentPresenter provideInstance(Provider<HomeContentContract.Model> provider, Provider<HomeContentContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HomeContentPresenter homeContentPresenter = new HomeContentPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(homeContentPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(homeContentPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(homeContentPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(homeContentPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(homeContentPresenter, provider7.get());
        return homeContentPresenter;
    }

    public static HomeContentPresenter_Factory create(Provider<HomeContentContract.Model> provider, Provider<HomeContentContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HomeContentPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HomeContentPresenter newHomeContentPresenter(HomeContentContract.Model model, HomeContentContract.View view) {
        return new HomeContentPresenter(model, view);
    }
}
