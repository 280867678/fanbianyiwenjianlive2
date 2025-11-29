package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.VipPayContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class VipPayPresenter_Factory implements Factory<VipPayPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VipPayContract.Model> modelProvider;
    private final Provider<VipPayContract.View> rootViewProvider;

    public VipPayPresenter_Factory(Provider<VipPayContract.Model> provider, Provider<VipPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public VipPayPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VipPayPresenter provideInstance(Provider<VipPayContract.Model> provider, Provider<VipPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        VipPayPresenter vipPayPresenter = new VipPayPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(vipPayPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(vipPayPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(vipPayPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(vipPayPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(vipPayPresenter, provider7.get());
        return vipPayPresenter;
    }

    public static VipPayPresenter_Factory create(Provider<VipPayContract.Model> provider, Provider<VipPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VipPayPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VipPayPresenter newVipPayPresenter(VipPayContract.Model model, VipPayContract.View view) {
        return new VipPayPresenter(model, view);
    }
}
