package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.VipBuyNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class VipBuyNewPresenter_Factory implements Factory<VipBuyNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VipBuyNewContract.Model> modelProvider;
    private final Provider<VipBuyNewContract.View> rootViewProvider;

    public VipBuyNewPresenter_Factory(Provider<VipBuyNewContract.Model> provider, Provider<VipBuyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public VipBuyNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VipBuyNewPresenter provideInstance(Provider<VipBuyNewContract.Model> provider, Provider<VipBuyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        VipBuyNewPresenter vipBuyNewPresenter = new VipBuyNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(vipBuyNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(vipBuyNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(vipBuyNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(vipBuyNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(vipBuyNewPresenter, provider7.get());
        return vipBuyNewPresenter;
    }

    public static VipBuyNewPresenter_Factory create(Provider<VipBuyNewContract.Model> provider, Provider<VipBuyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VipBuyNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VipBuyNewPresenter newVipBuyNewPresenter(VipBuyNewContract.Model model, VipBuyNewContract.View view) {
        return new VipBuyNewPresenter(model, view);
    }
}
