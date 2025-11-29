package com.seven.movie.splash.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class SplashPresenter2_MembersInjector implements MembersInjector<SplashPresenter2> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public SplashPresenter2_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<SplashPresenter2> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new SplashPresenter2_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(SplashPresenter2 splashPresenter2) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(splashPresenter2, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(splashPresenter2, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(splashPresenter2, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(splashPresenter2, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(splashPresenter2, this.mRepositoryManagerProvider.get());
    }
}
