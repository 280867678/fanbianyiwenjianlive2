package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.SetIconContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class SetIconPresenter_Factory implements Factory<SetIconPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SetIconContract.Model> modelProvider;
    private final Provider<SetIconContract.View> rootViewProvider;

    public SetIconPresenter_Factory(Provider<SetIconContract.Model> provider, Provider<SetIconContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SetIconPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SetIconPresenter provideInstance(Provider<SetIconContract.Model> provider, Provider<SetIconContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SetIconPresenter setIconPresenter = new SetIconPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(setIconPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(setIconPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(setIconPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(setIconPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(setIconPresenter, provider7.get());
        return setIconPresenter;
    }

    public static SetIconPresenter_Factory create(Provider<SetIconContract.Model> provider, Provider<SetIconContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SetIconPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SetIconPresenter newSetIconPresenter(SetIconContract.Model model, SetIconContract.View view) {
        return new SetIconPresenter(model, view);
    }
}
