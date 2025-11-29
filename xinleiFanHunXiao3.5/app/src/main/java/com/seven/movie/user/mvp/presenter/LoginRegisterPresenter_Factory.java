package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class LoginRegisterPresenter_Factory implements Factory<LoginRegisterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LoginRegisterContract.Model> modelProvider;
    private final Provider<LoginRegisterContract.View> rootViewProvider;

    public LoginRegisterPresenter_Factory(Provider<LoginRegisterContract.Model> provider, Provider<LoginRegisterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LoginRegisterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LoginRegisterPresenter provideInstance(Provider<LoginRegisterContract.Model> provider, Provider<LoginRegisterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LoginRegisterPresenter loginRegisterPresenter = new LoginRegisterPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(loginRegisterPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(loginRegisterPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(loginRegisterPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(loginRegisterPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(loginRegisterPresenter, provider7.get());
        return loginRegisterPresenter;
    }

    public static LoginRegisterPresenter_Factory create(Provider<LoginRegisterContract.Model> provider, Provider<LoginRegisterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LoginRegisterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LoginRegisterPresenter newLoginRegisterPresenter(LoginRegisterContract.Model model, LoginRegisterContract.View view) {
        return new LoginRegisterPresenter(model, view);
    }
}
