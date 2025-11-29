package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.LoginConfirmContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class LoginConfirmPresenter_Factory implements Factory<LoginConfirmPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LoginConfirmContract.Model> modelProvider;
    private final Provider<LoginConfirmContract.View> rootViewProvider;

    public LoginConfirmPresenter_Factory(Provider<LoginConfirmContract.Model> provider, Provider<LoginConfirmContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LoginConfirmPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LoginConfirmPresenter provideInstance(Provider<LoginConfirmContract.Model> provider, Provider<LoginConfirmContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LoginConfirmPresenter loginConfirmPresenter = new LoginConfirmPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(loginConfirmPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(loginConfirmPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(loginConfirmPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(loginConfirmPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(loginConfirmPresenter, provider7.get());
        return loginConfirmPresenter;
    }

    public static LoginConfirmPresenter_Factory create(Provider<LoginConfirmContract.Model> provider, Provider<LoginConfirmContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LoginConfirmPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LoginConfirmPresenter newLoginConfirmPresenter(LoginConfirmContract.Model model, LoginConfirmContract.View view) {
        return new LoginConfirmPresenter(model, view);
    }
}
