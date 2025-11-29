package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class UniversalPromotionMainNewPresenter_Factory implements Factory<UniversalPromotionMainNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UniversalPromotionMainNewContract.Model> modelProvider;
    private final Provider<UniversalPromotionMainNewContract.View> rootViewProvider;

    public UniversalPromotionMainNewPresenter_Factory(Provider<UniversalPromotionMainNewContract.Model> provider, Provider<UniversalPromotionMainNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UniversalPromotionMainNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UniversalPromotionMainNewPresenter provideInstance(Provider<UniversalPromotionMainNewContract.Model> provider, Provider<UniversalPromotionMainNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UniversalPromotionMainNewPresenter universalPromotionMainNewPresenter = new UniversalPromotionMainNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(universalPromotionMainNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(universalPromotionMainNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(universalPromotionMainNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(universalPromotionMainNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(universalPromotionMainNewPresenter, provider7.get());
        return universalPromotionMainNewPresenter;
    }

    public static UniversalPromotionMainNewPresenter_Factory create(Provider<UniversalPromotionMainNewContract.Model> provider, Provider<UniversalPromotionMainNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UniversalPromotionMainNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UniversalPromotionMainNewPresenter newUniversalPromotionMainNewPresenter(UniversalPromotionMainNewContract.Model model, UniversalPromotionMainNewContract.View view) {
        return new UniversalPromotionMainNewPresenter(model, view);
    }
}
