package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ShareQRPresenter_MembersInjector implements MembersInjector<ShareQRPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public ShareQRPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<ShareQRPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new ShareQRPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(ShareQRPresenter shareQRPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(shareQRPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(shareQRPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(shareQRPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(shareQRPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(shareQRPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(shareQRPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(shareQRPresenter, this.mApplicationProvider.get());
        injectMImageLoader(shareQRPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(shareQRPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(ShareQRPresenter shareQRPresenter, RxErrorHandler rxErrorHandler) {
        shareQRPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(ShareQRPresenter shareQRPresenter, Application application) {
        shareQRPresenter.mApplication = application;
    }

    public static void injectMImageLoader(ShareQRPresenter shareQRPresenter, ImageLoader imageLoader) {
        shareQRPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(ShareQRPresenter shareQRPresenter, AppManager appManager) {
        shareQRPresenter.mAppManager = appManager;
    }
}
