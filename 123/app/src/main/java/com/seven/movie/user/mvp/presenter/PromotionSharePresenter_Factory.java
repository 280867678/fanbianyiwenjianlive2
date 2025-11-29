package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.PromotionShareContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class PromotionSharePresenter_Factory implements Factory<PromotionSharePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PromotionShareContract.Model> modelProvider;
    private final Provider<PromotionShareContract.View> rootViewProvider;

    public PromotionSharePresenter_Factory(Provider<PromotionShareContract.Model> provider, Provider<PromotionShareContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PromotionSharePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PromotionSharePresenter provideInstance(Provider<PromotionShareContract.Model> provider, Provider<PromotionShareContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PromotionSharePresenter promotionSharePresenter = new PromotionSharePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promotionSharePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promotionSharePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promotionSharePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promotionSharePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promotionSharePresenter, provider7.get());
        PromotionSharePresenter_MembersInjector.injectMErrorHandler(promotionSharePresenter, provider3.get());
        PromotionSharePresenter_MembersInjector.injectMApplication(promotionSharePresenter, provider4.get());
        PromotionSharePresenter_MembersInjector.injectMImageLoader(promotionSharePresenter, provider5.get());
        PromotionSharePresenter_MembersInjector.injectMAppManager(promotionSharePresenter, provider6.get());
        return promotionSharePresenter;
    }

    public static PromotionSharePresenter_Factory create(Provider<PromotionShareContract.Model> provider, Provider<PromotionShareContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PromotionSharePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PromotionSharePresenter newPromotionSharePresenter(PromotionShareContract.Model model, PromotionShareContract.View view) {
        return new PromotionSharePresenter(model, view);
    }
}
