package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class ModifyPayPasswordPresenter_Factory implements Factory<ModifyPayPasswordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ModifyPayPasswordContract.Model> modelProvider;
    private final Provider<ModifyPayPasswordContract.View> rootViewProvider;

    public ModifyPayPasswordPresenter_Factory(Provider<ModifyPayPasswordContract.Model> provider, Provider<ModifyPayPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ModifyPayPasswordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ModifyPayPasswordPresenter provideInstance(Provider<ModifyPayPasswordContract.Model> provider, Provider<ModifyPayPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ModifyPayPasswordPresenter modifyPayPasswordPresenter = new ModifyPayPasswordPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(modifyPayPasswordPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(modifyPayPasswordPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(modifyPayPasswordPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(modifyPayPasswordPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(modifyPayPasswordPresenter, provider7.get());
        return modifyPayPasswordPresenter;
    }

    public static ModifyPayPasswordPresenter_Factory create(Provider<ModifyPayPasswordContract.Model> provider, Provider<ModifyPayPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ModifyPayPasswordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ModifyPayPasswordPresenter newModifyPayPasswordPresenter(ModifyPayPasswordContract.Model model, ModifyPayPasswordContract.View view) {
        return new ModifyPayPasswordPresenter(model, view);
    }
}
