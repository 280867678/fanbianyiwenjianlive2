package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.PromotionVipNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class PromotionVipNewPresenter_Factory implements Factory<PromotionVipNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PromotionVipNewContract.Model> modelProvider;
    private final Provider<PromotionVipNewContract.View> rootViewProvider;

    public PromotionVipNewPresenter_Factory(Provider<PromotionVipNewContract.Model> provider, Provider<PromotionVipNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PromotionVipNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PromotionVipNewPresenter provideInstance(Provider<PromotionVipNewContract.Model> provider, Provider<PromotionVipNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PromotionVipNewPresenter promotionVipNewPresenter = new PromotionVipNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promotionVipNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promotionVipNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promotionVipNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promotionVipNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promotionVipNewPresenter, provider7.get());
        return promotionVipNewPresenter;
    }

    public static PromotionVipNewPresenter_Factory create(Provider<PromotionVipNewContract.Model> provider, Provider<PromotionVipNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PromotionVipNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PromotionVipNewPresenter newPromotionVipNewPresenter(PromotionVipNewContract.Model model, PromotionVipNewContract.View view) {
        return new PromotionVipNewPresenter(model, view);
    }
}
