package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class PromotionIncomePresenter_Factory implements Factory<PromotionIncomePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PromotionIncomeContract.Model> modelProvider;
    private final Provider<PromotionIncomeContract.View> rootViewProvider;

    public PromotionIncomePresenter_Factory(Provider<PromotionIncomeContract.Model> provider, Provider<PromotionIncomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PromotionIncomePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PromotionIncomePresenter provideInstance(Provider<PromotionIncomeContract.Model> provider, Provider<PromotionIncomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PromotionIncomePresenter promotionIncomePresenter = new PromotionIncomePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promotionIncomePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promotionIncomePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promotionIncomePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promotionIncomePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promotionIncomePresenter, provider7.get());
        return promotionIncomePresenter;
    }

    public static PromotionIncomePresenter_Factory create(Provider<PromotionIncomeContract.Model> provider, Provider<PromotionIncomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PromotionIncomePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PromotionIncomePresenter newPromotionIncomePresenter(PromotionIncomeContract.Model model, PromotionIncomeContract.View view) {
        return new PromotionIncomePresenter(model, view);
    }
}
