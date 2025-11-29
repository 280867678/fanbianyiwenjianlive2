package com.seven.movie.share.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.share.mvp.contract.PayHelperContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class PayHelperPresenter_Factory implements Factory<PayHelperPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PayHelperContract.Model> modelProvider;
    private final Provider<PayHelperContract.View> rootViewProvider;

    public PayHelperPresenter_Factory(Provider<PayHelperContract.Model> provider, Provider<PayHelperContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PayHelperPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PayHelperPresenter provideInstance(Provider<PayHelperContract.Model> provider, Provider<PayHelperContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PayHelperPresenter payHelperPresenter = new PayHelperPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(payHelperPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(payHelperPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(payHelperPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(payHelperPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(payHelperPresenter, provider7.get());
        return payHelperPresenter;
    }

    public static PayHelperPresenter_Factory create(Provider<PayHelperContract.Model> provider, Provider<PayHelperContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PayHelperPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PayHelperPresenter newPayHelperPresenter(PayHelperContract.Model model, PayHelperContract.View view) {
        return new PayHelperPresenter(model, view);
    }
}
