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
public final class PromotionSharePresenter_MembersInjector implements MembersInjector<PromotionSharePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public PromotionSharePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<PromotionSharePresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new PromotionSharePresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(PromotionSharePresenter promotionSharePresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promotionSharePresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promotionSharePresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promotionSharePresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promotionSharePresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promotionSharePresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(promotionSharePresenter, this.mErrorHandlerProvider.get());
        injectMApplication(promotionSharePresenter, this.mApplicationProvider.get());
        injectMImageLoader(promotionSharePresenter, this.mImageLoaderProvider.get());
        injectMAppManager(promotionSharePresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(PromotionSharePresenter promotionSharePresenter, RxErrorHandler rxErrorHandler) {
        promotionSharePresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(PromotionSharePresenter promotionSharePresenter, Application application) {
        promotionSharePresenter.mApplication = application;
    }

    public static void injectMImageLoader(PromotionSharePresenter promotionSharePresenter, ImageLoader imageLoader) {
        promotionSharePresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(PromotionSharePresenter promotionSharePresenter, AppManager appManager) {
        promotionSharePresenter.mAppManager = appManager;
    }
}
