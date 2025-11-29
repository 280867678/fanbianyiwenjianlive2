package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class UniversalPromotionMainPresenter_Factory implements Factory<UniversalPromotionMainPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UniversalPromotionMainContract.Model> modelProvider;
    private final Provider<UniversalPromotionMainContract.View> rootViewProvider;

    public UniversalPromotionMainPresenter_Factory(Provider<UniversalPromotionMainContract.Model> provider, Provider<UniversalPromotionMainContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UniversalPromotionMainPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UniversalPromotionMainPresenter provideInstance(Provider<UniversalPromotionMainContract.Model> provider, Provider<UniversalPromotionMainContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UniversalPromotionMainPresenter universalPromotionMainPresenter = new UniversalPromotionMainPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(universalPromotionMainPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(universalPromotionMainPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(universalPromotionMainPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(universalPromotionMainPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(universalPromotionMainPresenter, provider7.get());
        return universalPromotionMainPresenter;
    }

    public static UniversalPromotionMainPresenter_Factory create(Provider<UniversalPromotionMainContract.Model> provider, Provider<UniversalPromotionMainContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UniversalPromotionMainPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UniversalPromotionMainPresenter newUniversalPromotionMainPresenter(UniversalPromotionMainContract.Model model, UniversalPromotionMainContract.View view) {
        return new UniversalPromotionMainPresenter(model, view);
    }
}
