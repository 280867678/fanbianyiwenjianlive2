package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.VipPayContract.Model;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class VipPayPresenter_Factory implements Factory<VipPayPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<Model> modelProvider;
    private final Provider<View> rootViewProvider;

    public VipPayPresenter_Factory(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public VipPayPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VipPayPresenter provideInstance(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter vipPayPresenter = new VipPayPresenter((Model) provider.get(), (View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(vipPayPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(vipPayPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(vipPayPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(vipPayPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(vipPayPresenter, (IRepositoryManager) provider7.get());
        return vipPayPresenter;
    }

    public static VipPayPresenter_Factory create(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VipPayPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VipPayPresenter newVipPayPresenter(Model model, View view) {
        return new VipPayPresenter(model, view);
    }
}
