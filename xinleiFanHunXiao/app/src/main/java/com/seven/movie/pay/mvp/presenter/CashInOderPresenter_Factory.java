package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.CashInOderContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class CashInOderPresenter_Factory implements Factory<CashInOderPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CashInOderContract.Model> modelProvider;
    private final Provider<CashInOderContract.View> rootViewProvider;

    public CashInOderPresenter_Factory(Provider<CashInOderContract.Model> provider, Provider<CashInOderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CashInOderPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CashInOderPresenter provideInstance(Provider<CashInOderContract.Model> provider, Provider<CashInOderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CashInOderPresenter cashInOderPresenter = new CashInOderPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(cashInOderPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(cashInOderPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(cashInOderPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(cashInOderPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(cashInOderPresenter, provider7.get());
        return cashInOderPresenter;
    }

    public static CashInOderPresenter_Factory create(Provider<CashInOderContract.Model> provider, Provider<CashInOderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CashInOderPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CashInOderPresenter newCashInOderPresenter(CashInOderContract.Model model, CashInOderContract.View view) {
        return new CashInOderPresenter(model, view);
    }
}
