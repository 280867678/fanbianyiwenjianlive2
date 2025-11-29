package com.seven.movie.commonpage.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class SuggestBackPresenter_MembersInjector implements MembersInjector<SuggestBackPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public SuggestBackPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<SuggestBackPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new SuggestBackPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(SuggestBackPresenter suggestBackPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(suggestBackPresenter, (RxErrorHandler) this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(suggestBackPresenter, (Application) this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(suggestBackPresenter, (ImageLoader) this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(suggestBackPresenter, (AppManager) this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(suggestBackPresenter, (IRepositoryManager) this.mRepositoryManagerProvider.get());
        injectMErrorHandler(suggestBackPresenter, (RxErrorHandler) this.mErrorHandlerProvider.get());
        injectMApplication(suggestBackPresenter, (Application) this.mApplicationProvider.get());
        injectMImageLoader(suggestBackPresenter, (ImageLoader) this.mImageLoaderProvider.get());
        injectMAppManager(suggestBackPresenter, (AppManager) this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(SuggestBackPresenter suggestBackPresenter, RxErrorHandler rxErrorHandler) {
        suggestBackPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(SuggestBackPresenter suggestBackPresenter, Application application) {
        suggestBackPresenter.mApplication = application;
    }

    public static void injectMImageLoader(SuggestBackPresenter suggestBackPresenter, ImageLoader imageLoader) {
        suggestBackPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(SuggestBackPresenter suggestBackPresenter, AppManager appManager) {
        suggestBackPresenter.mAppManager = appManager;
    }
}
