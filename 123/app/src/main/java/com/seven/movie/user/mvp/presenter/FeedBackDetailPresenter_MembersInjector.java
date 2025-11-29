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
public final class FeedBackDetailPresenter_MembersInjector implements MembersInjector<FeedBackDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public FeedBackDetailPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<FeedBackDetailPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new FeedBackDetailPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(FeedBackDetailPresenter feedBackDetailPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackDetailPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackDetailPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackDetailPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackDetailPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackDetailPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(feedBackDetailPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(feedBackDetailPresenter, this.mApplicationProvider.get());
        injectMImageLoader(feedBackDetailPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(feedBackDetailPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(FeedBackDetailPresenter feedBackDetailPresenter, RxErrorHandler rxErrorHandler) {
        feedBackDetailPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(FeedBackDetailPresenter feedBackDetailPresenter, Application application) {
        feedBackDetailPresenter.mApplication = application;
    }

    public static void injectMImageLoader(FeedBackDetailPresenter feedBackDetailPresenter, ImageLoader imageLoader) {
        feedBackDetailPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(FeedBackDetailPresenter feedBackDetailPresenter, AppManager appManager) {
        feedBackDetailPresenter.mAppManager = appManager;
    }
}
