package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class PromotionMakeMoneyPresenter_Factory implements Factory<PromotionMakeMoneyPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PromotionMakeMoneyContract.Model> modelProvider;
    private final Provider<PromotionMakeMoneyContract.View> rootViewProvider;

    public PromotionMakeMoneyPresenter_Factory(Provider<PromotionMakeMoneyContract.Model> provider, Provider<PromotionMakeMoneyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PromotionMakeMoneyPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PromotionMakeMoneyPresenter provideInstance(Provider<PromotionMakeMoneyContract.Model> provider, Provider<PromotionMakeMoneyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PromotionMakeMoneyPresenter promotionMakeMoneyPresenter = new PromotionMakeMoneyPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promotionMakeMoneyPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promotionMakeMoneyPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promotionMakeMoneyPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promotionMakeMoneyPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promotionMakeMoneyPresenter, provider7.get());
        return promotionMakeMoneyPresenter;
    }

    public static PromotionMakeMoneyPresenter_Factory create(Provider<PromotionMakeMoneyContract.Model> provider, Provider<PromotionMakeMoneyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PromotionMakeMoneyPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PromotionMakeMoneyPresenter newPromotionMakeMoneyPresenter(PromotionMakeMoneyContract.Model model, PromotionMakeMoneyContract.View view) {
        return new PromotionMakeMoneyPresenter(model, view);
    }
}
