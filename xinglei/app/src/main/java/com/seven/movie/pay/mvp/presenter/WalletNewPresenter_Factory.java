package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.WalletNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class WalletNewPresenter_Factory implements Factory<WalletNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WalletNewContract.Model> modelProvider;
    private final Provider<WalletNewContract.View> rootViewProvider;

    public WalletNewPresenter_Factory(Provider<WalletNewContract.Model> provider, Provider<WalletNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public WalletNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WalletNewPresenter provideInstance(Provider<WalletNewContract.Model> provider, Provider<WalletNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        WalletNewPresenter walletNewPresenter = new WalletNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(walletNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(walletNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(walletNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(walletNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(walletNewPresenter, provider7.get());
        return walletNewPresenter;
    }

    public static WalletNewPresenter_Factory create(Provider<WalletNewContract.Model> provider, Provider<WalletNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WalletNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WalletNewPresenter newWalletNewPresenter(WalletNewContract.Model model, WalletNewContract.View view) {
        return new WalletNewPresenter(model, view);
    }
}
