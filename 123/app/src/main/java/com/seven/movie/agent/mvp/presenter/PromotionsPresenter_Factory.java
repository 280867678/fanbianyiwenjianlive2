package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.PromotionsContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class PromotionsPresenter_Factory implements Factory<PromotionsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PromotionsContract.Model> modelProvider;
    private final Provider<PromotionsContract.View> rootViewProvider;

    public PromotionsPresenter_Factory(Provider<PromotionsContract.Model> provider, Provider<PromotionsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PromotionsPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PromotionsPresenter provideInstance(Provider<PromotionsContract.Model> provider, Provider<PromotionsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PromotionsPresenter promotionsPresenter = new PromotionsPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promotionsPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promotionsPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promotionsPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promotionsPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promotionsPresenter, provider7.get());
        return promotionsPresenter;
    }

    public static PromotionsPresenter_Factory create(Provider<PromotionsContract.Model> provider, Provider<PromotionsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PromotionsPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PromotionsPresenter newPromotionsPresenter(PromotionsContract.Model model, PromotionsContract.View view) {
        return new PromotionsPresenter(model, view);
    }
}
