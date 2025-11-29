package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.WalletTutorialsContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class WalletTutorialsPresenter_Factory implements Factory<WalletTutorialsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WalletTutorialsContract.Model> modelProvider;
    private final Provider<WalletTutorialsContract.View> rootViewProvider;

    public WalletTutorialsPresenter_Factory(Provider<WalletTutorialsContract.Model> provider, Provider<WalletTutorialsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public WalletTutorialsPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WalletTutorialsPresenter provideInstance(Provider<WalletTutorialsContract.Model> provider, Provider<WalletTutorialsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        WalletTutorialsPresenter walletTutorialsPresenter = new WalletTutorialsPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(walletTutorialsPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(walletTutorialsPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(walletTutorialsPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(walletTutorialsPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(walletTutorialsPresenter, provider7.get());
        return walletTutorialsPresenter;
    }

    public static WalletTutorialsPresenter_Factory create(Provider<WalletTutorialsContract.Model> provider, Provider<WalletTutorialsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WalletTutorialsPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WalletTutorialsPresenter newWalletTutorialsPresenter(WalletTutorialsContract.Model model, WalletTutorialsContract.View view) {
        return new WalletTutorialsPresenter(model, view);
    }
}
