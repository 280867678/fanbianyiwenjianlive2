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
public final class ClearCachePresenter_MembersInjector implements MembersInjector<ClearCachePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public ClearCachePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<ClearCachePresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new ClearCachePresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(ClearCachePresenter clearCachePresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(clearCachePresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(clearCachePresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(clearCachePresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(clearCachePresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(clearCachePresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(clearCachePresenter, this.mErrorHandlerProvider.get());
        injectMApplication(clearCachePresenter, this.mApplicationProvider.get());
        injectMImageLoader(clearCachePresenter, this.mImageLoaderProvider.get());
        injectMAppManager(clearCachePresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(ClearCachePresenter clearCachePresenter, RxErrorHandler rxErrorHandler) {
        clearCachePresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(ClearCachePresenter clearCachePresenter, Application application) {
        clearCachePresenter.mApplication = application;
    }

    public static void injectMImageLoader(ClearCachePresenter clearCachePresenter, ImageLoader imageLoader) {
        clearCachePresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(ClearCachePresenter clearCachePresenter, AppManager appManager) {
        clearCachePresenter.mAppManager = appManager;
    }
}
