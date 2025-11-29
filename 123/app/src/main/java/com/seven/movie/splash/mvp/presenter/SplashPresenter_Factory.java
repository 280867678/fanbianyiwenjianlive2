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
public final class SplashPresenter_Factory implements Factory<SplashPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SplashContract.Model> modelProvider;
    private final Provider<SplashContract.View> rootViewProvider;

    public SplashPresenter_Factory(Provider<SplashContract.Model> provider, Provider<SplashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SplashPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SplashPresenter provideInstance(Provider<SplashContract.Model> provider, Provider<SplashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SplashPresenter splashPresenter = new SplashPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(splashPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(splashPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(splashPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(splashPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(splashPresenter, provider7.get());
        return splashPresenter;
    }

    public static SplashPresenter_Factory create(Provider<SplashContract.Model> provider, Provider<SplashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SplashPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SplashPresenter newSplashPresenter(SplashContract.Model model, SplashContract.View view) {
        return new SplashPresenter(model, view);
    }
}
