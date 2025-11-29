package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.PromotionVipNew1Contract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class PromotionVipNew1Presenter_Factory implements Factory<PromotionVipNew1Presenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PromotionVipNew1Contract.Model> modelProvider;
    private final Provider<PromotionVipNew1Contract.View> rootViewProvider;

    public PromotionVipNew1Presenter_Factory(Provider<PromotionVipNew1Contract.Model> provider, Provider<PromotionVipNew1Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PromotionVipNew1Presenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PromotionVipNew1Presenter provideInstance(Provider<PromotionVipNew1Contract.Model> provider, Provider<PromotionVipNew1Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PromotionVipNew1Presenter promotionVipNew1Presenter = new PromotionVipNew1Presenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promotionVipNew1Presenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promotionVipNew1Presenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promotionVipNew1Presenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promotionVipNew1Presenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promotionVipNew1Presenter, provider7.get());
        return promotionVipNew1Presenter;
    }

    public static PromotionVipNew1Presenter_Factory create(Provider<PromotionVipNew1Contract.Model> provider, Provider<PromotionVipNew1Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PromotionVipNew1Presenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PromotionVipNew1Presenter newPromotionVipNew1Presenter(PromotionVipNew1Contract.Model model, PromotionVipNew1Contract.View view) {
        return new PromotionVipNew1Presenter(model, view);
    }
}
