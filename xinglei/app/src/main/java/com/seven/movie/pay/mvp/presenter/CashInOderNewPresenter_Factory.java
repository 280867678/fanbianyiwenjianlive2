package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class CashInOderNewPresenter_Factory implements Factory<CashInOderNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CashInOderNewContract.Model> modelProvider;
    private final Provider<CashInOderNewContract.View> rootViewProvider;

    public CashInOderNewPresenter_Factory(Provider<CashInOderNewContract.Model> provider, Provider<CashInOderNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CashInOderNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CashInOderNewPresenter provideInstance(Provider<CashInOderNewContract.Model> provider, Provider<CashInOderNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CashInOderNewPresenter cashInOderNewPresenter = new CashInOderNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(cashInOderNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(cashInOderNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(cashInOderNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(cashInOderNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(cashInOderNewPresenter, provider7.get());
        return cashInOderNewPresenter;
    }

    public static CashInOderNewPresenter_Factory create(Provider<CashInOderNewContract.Model> provider, Provider<CashInOderNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CashInOderNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CashInOderNewPresenter newCashInOderNewPresenter(CashInOderNewContract.Model model, CashInOderNewContract.View view) {
        return new CashInOderNewPresenter(model, view);
    }
}
