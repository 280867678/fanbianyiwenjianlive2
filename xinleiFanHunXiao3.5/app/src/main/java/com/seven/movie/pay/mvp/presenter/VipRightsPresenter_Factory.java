package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.VipRightsContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class VipRightsPresenter_Factory implements Factory<VipRightsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VipRightsContract.Model> modelProvider;
    private final Provider<VipRightsContract.View> rootViewProvider;

    public VipRightsPresenter_Factory(Provider<VipRightsContract.Model> provider, Provider<VipRightsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public VipRightsPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VipRightsPresenter provideInstance(Provider<VipRightsContract.Model> provider, Provider<VipRightsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        VipRightsPresenter vipRightsPresenter = new VipRightsPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(vipRightsPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(vipRightsPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(vipRightsPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(vipRightsPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(vipRightsPresenter, provider7.get());
        return vipRightsPresenter;
    }

    public static VipRightsPresenter_Factory create(Provider<VipRightsContract.Model> provider, Provider<VipRightsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VipRightsPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VipRightsPresenter newVipRightsPresenter(VipRightsContract.Model model, VipRightsContract.View view) {
        return new VipRightsPresenter(model, view);
    }
}
