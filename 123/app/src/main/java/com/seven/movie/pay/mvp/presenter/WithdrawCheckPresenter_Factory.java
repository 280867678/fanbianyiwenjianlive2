package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class WithdrawCheckPresenter_Factory implements Factory<WithdrawCheckPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WithdrawCheckContract.Model> modelProvider;
    private final Provider<WithdrawCheckContract.View> rootViewProvider;

    public WithdrawCheckPresenter_Factory(Provider<WithdrawCheckContract.Model> provider, Provider<WithdrawCheckContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public WithdrawCheckPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WithdrawCheckPresenter provideInstance(Provider<WithdrawCheckContract.Model> provider, Provider<WithdrawCheckContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        WithdrawCheckPresenter withdrawCheckPresenter = new WithdrawCheckPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(withdrawCheckPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(withdrawCheckPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(withdrawCheckPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(withdrawCheckPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(withdrawCheckPresenter, provider7.get());
        return withdrawCheckPresenter;
    }

    public static WithdrawCheckPresenter_Factory create(Provider<WithdrawCheckContract.Model> provider, Provider<WithdrawCheckContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WithdrawCheckPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WithdrawCheckPresenter newWithdrawCheckPresenter(WithdrawCheckContract.Model model, WithdrawCheckContract.View view) {
        return new WithdrawCheckPresenter(model, view);
    }
}
