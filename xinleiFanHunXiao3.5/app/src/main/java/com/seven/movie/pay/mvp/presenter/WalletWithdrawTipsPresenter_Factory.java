package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.WalletWithdrawTipsContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class WalletWithdrawTipsPresenter_Factory implements Factory<WalletWithdrawTipsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WalletWithdrawTipsContract.Model> modelProvider;
    private final Provider<WalletWithdrawTipsContract.View> rootViewProvider;

    public WalletWithdrawTipsPresenter_Factory(Provider<WalletWithdrawTipsContract.Model> provider, Provider<WalletWithdrawTipsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public WalletWithdrawTipsPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WalletWithdrawTipsPresenter provideInstance(Provider<WalletWithdrawTipsContract.Model> provider, Provider<WalletWithdrawTipsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        WalletWithdrawTipsPresenter walletWithdrawTipsPresenter = new WalletWithdrawTipsPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(walletWithdrawTipsPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(walletWithdrawTipsPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(walletWithdrawTipsPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(walletWithdrawTipsPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(walletWithdrawTipsPresenter, provider7.get());
        return walletWithdrawTipsPresenter;
    }

    public static WalletWithdrawTipsPresenter_Factory create(Provider<WalletWithdrawTipsContract.Model> provider, Provider<WalletWithdrawTipsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WalletWithdrawTipsPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WalletWithdrawTipsPresenter newWalletWithdrawTipsPresenter(WalletWithdrawTipsContract.Model model, WalletWithdrawTipsContract.View view) {
        return new WalletWithdrawTipsPresenter(model, view);
    }
}
