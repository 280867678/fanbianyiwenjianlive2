package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class HotHeaderVIewPresenter_Factory implements Factory<HotHeaderVIewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HotHeaderVIewContract.Model> modelProvider;
    private final Provider<HotHeaderVIewContract.View> rootViewProvider;

    public HotHeaderVIewPresenter_Factory(Provider<HotHeaderVIewContract.Model> provider, Provider<HotHeaderVIewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public HotHeaderVIewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HotHeaderVIewPresenter provideInstance(Provider<HotHeaderVIewContract.Model> provider, Provider<HotHeaderVIewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HotHeaderVIewPresenter hotHeaderVIewPresenter = new HotHeaderVIewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hotHeaderVIewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hotHeaderVIewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hotHeaderVIewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hotHeaderVIewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hotHeaderVIewPresenter, provider7.get());
        return hotHeaderVIewPresenter;
    }

    public static HotHeaderVIewPresenter_Factory create(Provider<HotHeaderVIewContract.Model> provider, Provider<HotHeaderVIewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HotHeaderVIewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HotHeaderVIewPresenter newHotHeaderVIewPresenter(HotHeaderVIewContract.Model model, HotHeaderVIewContract.View view) {
        return new HotHeaderVIewPresenter(model, view);
    }
}
