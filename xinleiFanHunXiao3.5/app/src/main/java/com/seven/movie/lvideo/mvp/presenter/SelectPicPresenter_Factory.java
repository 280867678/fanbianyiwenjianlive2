package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.SelectPicContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class SelectPicPresenter_Factory implements Factory<SelectPicPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SelectPicContract.Model> modelProvider;
    private final Provider<SelectPicContract.View> rootViewProvider;

    public SelectPicPresenter_Factory(Provider<SelectPicContract.Model> provider, Provider<SelectPicContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SelectPicPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SelectPicPresenter provideInstance(Provider<SelectPicContract.Model> provider, Provider<SelectPicContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SelectPicPresenter selectPicPresenter = new SelectPicPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(selectPicPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(selectPicPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(selectPicPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(selectPicPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(selectPicPresenter, provider7.get());
        return selectPicPresenter;
    }

    public static SelectPicPresenter_Factory create(Provider<SelectPicContract.Model> provider, Provider<SelectPicContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SelectPicPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SelectPicPresenter newSelectPicPresenter(SelectPicContract.Model model, SelectPicContract.View view) {
        return new SelectPicPresenter(model, view);
    }
}
