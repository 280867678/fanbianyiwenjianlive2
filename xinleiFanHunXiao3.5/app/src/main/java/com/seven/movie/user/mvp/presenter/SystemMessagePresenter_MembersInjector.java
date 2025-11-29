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
public final class SystemMessagePresenter_MembersInjector implements MembersInjector<SystemMessagePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public SystemMessagePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<SystemMessagePresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new SystemMessagePresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(SystemMessagePresenter systemMessagePresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(systemMessagePresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(systemMessagePresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(systemMessagePresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(systemMessagePresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(systemMessagePresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(systemMessagePresenter, this.mErrorHandlerProvider.get());
        injectMApplication(systemMessagePresenter, this.mApplicationProvider.get());
        injectMImageLoader(systemMessagePresenter, this.mImageLoaderProvider.get());
        injectMAppManager(systemMessagePresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(SystemMessagePresenter systemMessagePresenter, RxErrorHandler rxErrorHandler) {
        systemMessagePresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(SystemMessagePresenter systemMessagePresenter, Application application) {
        systemMessagePresenter.mApplication = application;
    }

    public static void injectMImageLoader(SystemMessagePresenter systemMessagePresenter, ImageLoader imageLoader) {
        systemMessagePresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(SystemMessagePresenter systemMessagePresenter, AppManager appManager) {
        systemMessagePresenter.mAppManager = appManager;
    }
}
