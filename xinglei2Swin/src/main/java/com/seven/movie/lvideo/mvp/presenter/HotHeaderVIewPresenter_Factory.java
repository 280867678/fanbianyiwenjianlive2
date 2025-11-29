package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract$Model;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class HotHeaderVIewPresenter_Factory implements Factory<HotHeaderVIewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HotHeaderVIewContract$Model> modelProvider;
    private final Provider<HotHeaderVIewContract$View> rootViewProvider;

    public HotHeaderVIewPresenter_Factory(Provider<HotHeaderVIewContract$Model> provider, Provider<HotHeaderVIewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public HotHeaderVIewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HotHeaderVIewPresenter provideInstance(Provider<HotHeaderVIewContract$Model> provider, Provider<HotHeaderVIewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter hotHeaderVIewPresenter = new HotHeaderVIewPresenter((HotHeaderVIewContract$Model) provider.get(), (HotHeaderVIewContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hotHeaderVIewPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hotHeaderVIewPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hotHeaderVIewPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hotHeaderVIewPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hotHeaderVIewPresenter, (IRepositoryManager) provider7.get());
        return hotHeaderVIewPresenter;
    }

    public static HotHeaderVIewPresenter_Factory create(Provider<HotHeaderVIewContract$Model> provider, Provider<HotHeaderVIewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HotHeaderVIewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HotHeaderVIewPresenter newHotHeaderVIewPresenter(HotHeaderVIewContract$Model hotHeaderVIewContract$Model, HotHeaderVIewContract$View hotHeaderVIewContract$View) {
        return new HotHeaderVIewPresenter(hotHeaderVIewContract$Model, hotHeaderVIewContract$View);
    }
}
