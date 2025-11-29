package com.seven.movie.splash.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.splash.mvp.contract.SplashContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class SplashPresenter2_Factory implements Factory<SplashPresenter2> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SplashContract.Model> modelProvider;
    private final Provider<SplashContract.View> rootViewProvider;

    public SplashPresenter2_Factory(Provider<SplashContract.Model> provider, Provider<SplashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SplashPresenter2 get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SplashPresenter2 provideInstance(Provider<SplashContract.Model> provider, Provider<SplashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SplashPresenter2 splashPresenter2 = new SplashPresenter2(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(splashPresenter2, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(splashPresenter2, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(splashPresenter2, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(splashPresenter2, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(splashPresenter2, provider7.get());
        return splashPresenter2;
    }

    public static SplashPresenter2_Factory create(Provider<SplashContract.Model> provider, Provider<SplashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SplashPresenter2_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SplashPresenter2 newSplashPresenter2(SplashContract.Model model, SplashContract.View view) {
        return new SplashPresenter2(model, view);
    }
}
