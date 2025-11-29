package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.ModifyNickNameContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ModifyNickNamePresenter_Factory implements Factory<ModifyNickNamePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ModifyNickNameContract.Model> modelProvider;
    private final Provider<ModifyNickNameContract.View> rootViewProvider;

    public ModifyNickNamePresenter_Factory(Provider<ModifyNickNameContract.Model> provider, Provider<ModifyNickNameContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ModifyNickNamePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ModifyNickNamePresenter provideInstance(Provider<ModifyNickNameContract.Model> provider, Provider<ModifyNickNameContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ModifyNickNamePresenter modifyNickNamePresenter = new ModifyNickNamePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(modifyNickNamePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(modifyNickNamePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(modifyNickNamePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(modifyNickNamePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(modifyNickNamePresenter, provider7.get());
        return modifyNickNamePresenter;
    }

    public static ModifyNickNamePresenter_Factory create(Provider<ModifyNickNameContract.Model> provider, Provider<ModifyNickNameContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ModifyNickNamePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ModifyNickNamePresenter newModifyNickNamePresenter(ModifyNickNameContract.Model model, ModifyNickNameContract.View view) {
        return new ModifyNickNamePresenter(model, view);
    }
}
