package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$Model;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class OneDollarDatingPresenter_Factory implements Factory<OneDollarDatingPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<OneDollarDatingContract$Model> modelProvider;
    private final Provider<OneDollarDatingContract$View> rootViewProvider;

    public OneDollarDatingPresenter_Factory(Provider<OneDollarDatingContract$Model> provider, Provider<OneDollarDatingContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public OneDollarDatingPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static OneDollarDatingPresenter provideInstance(Provider<OneDollarDatingContract$Model> provider, Provider<OneDollarDatingContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter oneDollarDatingPresenter = new OneDollarDatingPresenter((OneDollarDatingContract$Model) provider.get(), (OneDollarDatingContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(oneDollarDatingPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(oneDollarDatingPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(oneDollarDatingPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(oneDollarDatingPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(oneDollarDatingPresenter, (IRepositoryManager) provider7.get());
        return oneDollarDatingPresenter;
    }

    public static OneDollarDatingPresenter_Factory create(Provider<OneDollarDatingContract$Model> provider, Provider<OneDollarDatingContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new OneDollarDatingPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static OneDollarDatingPresenter newOneDollarDatingPresenter(OneDollarDatingContract$Model oneDollarDatingContract$Model, OneDollarDatingContract$View oneDollarDatingContract$View) {
        return new OneDollarDatingPresenter(oneDollarDatingContract$Model, oneDollarDatingContract$View);
    }
}
