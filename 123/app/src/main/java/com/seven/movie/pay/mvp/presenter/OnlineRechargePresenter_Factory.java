package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class OnlineRechargePresenter_Factory implements Factory<OnlineRechargePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<OnlineRechargeContract.Model> modelProvider;
    private final Provider<OnlineRechargeContract.View> rootViewProvider;

    public OnlineRechargePresenter_Factory(Provider<OnlineRechargeContract.Model> provider, Provider<OnlineRechargeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public OnlineRechargePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static OnlineRechargePresenter provideInstance(Provider<OnlineRechargeContract.Model> provider, Provider<OnlineRechargeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        OnlineRechargePresenter onlineRechargePresenter = new OnlineRechargePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(onlineRechargePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(onlineRechargePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(onlineRechargePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(onlineRechargePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(onlineRechargePresenter, provider7.get());
        return onlineRechargePresenter;
    }

    public static OnlineRechargePresenter_Factory create(Provider<OnlineRechargeContract.Model> provider, Provider<OnlineRechargeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new OnlineRechargePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static OnlineRechargePresenter newOnlineRechargePresenter(OnlineRechargeContract.Model model, OnlineRechargeContract.View view) {
        return new OnlineRechargePresenter(model, view);
    }
}
