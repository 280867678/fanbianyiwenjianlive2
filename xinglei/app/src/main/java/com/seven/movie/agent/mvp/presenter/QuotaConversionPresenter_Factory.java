package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class QuotaConversionPresenter_Factory implements Factory<QuotaConversionPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<QuotaConversionContract.Model> modelProvider;
    private final Provider<QuotaConversionContract.View> rootViewProvider;

    public QuotaConversionPresenter_Factory(Provider<QuotaConversionContract.Model> provider, Provider<QuotaConversionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public QuotaConversionPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static QuotaConversionPresenter provideInstance(Provider<QuotaConversionContract.Model> provider, Provider<QuotaConversionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        QuotaConversionPresenter quotaConversionPresenter = new QuotaConversionPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(quotaConversionPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(quotaConversionPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(quotaConversionPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(quotaConversionPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(quotaConversionPresenter, provider7.get());
        return quotaConversionPresenter;
    }

    public static QuotaConversionPresenter_Factory create(Provider<QuotaConversionContract.Model> provider, Provider<QuotaConversionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new QuotaConversionPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static QuotaConversionPresenter newQuotaConversionPresenter(QuotaConversionContract.Model model, QuotaConversionContract.View view) {
        return new QuotaConversionPresenter(model, view);
    }
}
