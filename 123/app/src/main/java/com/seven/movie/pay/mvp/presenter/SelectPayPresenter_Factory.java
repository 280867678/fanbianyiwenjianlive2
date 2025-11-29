package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.SelectPayContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class SelectPayPresenter_Factory implements Factory<SelectPayPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SelectPayContract.Model> modelProvider;
    private final Provider<SelectPayContract.View> rootViewProvider;

    public SelectPayPresenter_Factory(Provider<SelectPayContract.Model> provider, Provider<SelectPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SelectPayPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SelectPayPresenter provideInstance(Provider<SelectPayContract.Model> provider, Provider<SelectPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SelectPayPresenter selectPayPresenter = new SelectPayPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(selectPayPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(selectPayPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(selectPayPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(selectPayPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(selectPayPresenter, provider7.get());
        return selectPayPresenter;
    }

    public static SelectPayPresenter_Factory create(Provider<SelectPayContract.Model> provider, Provider<SelectPayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SelectPayPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SelectPayPresenter newSelectPayPresenter(SelectPayContract.Model model, SelectPayContract.View view) {
        return new SelectPayPresenter(model, view);
    }
}
