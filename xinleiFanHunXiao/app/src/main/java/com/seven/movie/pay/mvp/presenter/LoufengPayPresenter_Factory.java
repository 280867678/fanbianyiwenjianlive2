package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.LoufengPayContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class LoufengPayPresenter_Factory implements Factory<LoufengPayPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LoufengPayContract.Model> modelProvider;
    private final Provider<LoufengPayContract.View> rootViewProvider;

    public LoufengPayPresenter_Factory(Provider<LoufengPayContract.Model> provider, Provider<LoufengPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LoufengPayPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LoufengPayPresenter provideInstance(Provider<LoufengPayContract.Model> provider, Provider<LoufengPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LoufengPayPresenter loufengPayPresenter = new LoufengPayPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(loufengPayPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(loufengPayPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(loufengPayPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(loufengPayPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(loufengPayPresenter, provider7.get());
        return loufengPayPresenter;
    }

    public static LoufengPayPresenter_Factory create(Provider<LoufengPayContract.Model> provider, Provider<LoufengPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LoufengPayPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LoufengPayPresenter newLoufengPayPresenter(LoufengPayContract.Model model, LoufengPayContract.View view) {
        return new LoufengPayPresenter(model, view);
    }
}
