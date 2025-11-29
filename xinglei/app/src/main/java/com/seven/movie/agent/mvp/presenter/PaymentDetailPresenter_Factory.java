package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.PaymentDetailContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class PaymentDetailPresenter_Factory implements Factory<PaymentDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PaymentDetailContract.Model> modelProvider;
    private final Provider<PaymentDetailContract.View> rootViewProvider;

    public PaymentDetailPresenter_Factory(Provider<PaymentDetailContract.Model> provider, Provider<PaymentDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PaymentDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PaymentDetailPresenter provideInstance(Provider<PaymentDetailContract.Model> provider, Provider<PaymentDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PaymentDetailPresenter paymentDetailPresenter = new PaymentDetailPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(paymentDetailPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(paymentDetailPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(paymentDetailPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(paymentDetailPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(paymentDetailPresenter, provider7.get());
        return paymentDetailPresenter;
    }

    public static PaymentDetailPresenter_Factory create(Provider<PaymentDetailContract.Model> provider, Provider<PaymentDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PaymentDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PaymentDetailPresenter newPaymentDetailPresenter(PaymentDetailContract.Model model, PaymentDetailContract.View view) {
        return new PaymentDetailPresenter(model, view);
    }
}
