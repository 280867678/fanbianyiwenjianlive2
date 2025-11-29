package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class ModifyPasswordPresenter_Factory implements Factory<ModifyPasswordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ModifyPasswordContract.Model> modelProvider;
    private final Provider<ModifyPasswordContract.View> rootViewProvider;

    public ModifyPasswordPresenter_Factory(Provider<ModifyPasswordContract.Model> provider, Provider<ModifyPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ModifyPasswordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ModifyPasswordPresenter provideInstance(Provider<ModifyPasswordContract.Model> provider, Provider<ModifyPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ModifyPasswordPresenter modifyPasswordPresenter = new ModifyPasswordPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(modifyPasswordPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(modifyPasswordPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(modifyPasswordPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(modifyPasswordPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(modifyPasswordPresenter, provider7.get());
        return modifyPasswordPresenter;
    }

    public static ModifyPasswordPresenter_Factory create(Provider<ModifyPasswordContract.Model> provider, Provider<ModifyPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ModifyPasswordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ModifyPasswordPresenter newModifyPasswordPresenter(ModifyPasswordContract.Model model, ModifyPasswordContract.View view) {
        return new ModifyPasswordPresenter(model, view);
    }
}
