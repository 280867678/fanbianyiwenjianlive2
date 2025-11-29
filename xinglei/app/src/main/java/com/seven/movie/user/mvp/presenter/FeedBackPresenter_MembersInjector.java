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
public final class FeedBackPresenter_MembersInjector implements MembersInjector<FeedBackPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public FeedBackPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<FeedBackPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new FeedBackPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(FeedBackPresenter feedBackPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(feedBackPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(feedBackPresenter, this.mApplicationProvider.get());
        injectMImageLoader(feedBackPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(feedBackPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(FeedBackPresenter feedBackPresenter, RxErrorHandler rxErrorHandler) {
        feedBackPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(FeedBackPresenter feedBackPresenter, Application application) {
        feedBackPresenter.mApplication = application;
    }

    public static void injectMImageLoader(FeedBackPresenter feedBackPresenter, ImageLoader imageLoader) {
        feedBackPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(FeedBackPresenter feedBackPresenter, AppManager appManager) {
        feedBackPresenter.mAppManager = appManager;
    }
}
