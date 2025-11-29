package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.Model;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ModifyPayPasswordPresenter_Factory implements Factory<ModifyPayPasswordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<Model> modelProvider;
    private final Provider<View> rootViewProvider;

    public ModifyPayPasswordPresenter_Factory(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ModifyPayPasswordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ModifyPayPasswordPresenter provideInstance(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter modifyPayPasswordPresenter = new ModifyPayPasswordPresenter((Model) provider.get(), (View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(modifyPayPasswordPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(modifyPayPasswordPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(modifyPayPasswordPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(modifyPayPasswordPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(modifyPayPasswordPresenter, (IRepositoryManager) provider7.get());
        return modifyPayPasswordPresenter;
    }

    public static ModifyPayPasswordPresenter_Factory create(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ModifyPayPasswordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ModifyPayPasswordPresenter newModifyPayPasswordPresenter(Model model, View view) {
        return new ModifyPayPasswordPresenter(model, view);
    }
}
