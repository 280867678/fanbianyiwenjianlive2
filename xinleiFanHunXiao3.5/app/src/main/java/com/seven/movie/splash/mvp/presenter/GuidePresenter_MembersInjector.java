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
public final class GuidePresenter_MembersInjector implements MembersInjector<GuidePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public GuidePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<GuidePresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new GuidePresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(GuidePresenter guidePresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(guidePresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(guidePresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(guidePresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(guidePresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(guidePresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(guidePresenter, this.mErrorHandlerProvider.get());
        injectMApplication(guidePresenter, this.mApplicationProvider.get());
        injectMImageLoader(guidePresenter, this.mImageLoaderProvider.get());
        injectMAppManager(guidePresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(GuidePresenter guidePresenter, RxErrorHandler rxErrorHandler) {
        guidePresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(GuidePresenter guidePresenter, Application application) {
        guidePresenter.mApplication = application;
    }

    public static void injectMImageLoader(GuidePresenter guidePresenter, ImageLoader imageLoader) {
        guidePresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(GuidePresenter guidePresenter, AppManager appManager) {
        guidePresenter.mAppManager = appManager;
    }
}
