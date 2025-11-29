package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ForgetPasswordPresenter_Factory implements Factory<ForgetPasswordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ForgetPasswordContract.Model> modelProvider;
    private final Provider<ForgetPasswordContract.View> rootViewProvider;

    public ForgetPasswordPresenter_Factory(Provider<ForgetPasswordContract.Model> provider, Provider<ForgetPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ForgetPasswordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ForgetPasswordPresenter provideInstance(Provider<ForgetPasswordContract.Model> provider, Provider<ForgetPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ForgetPasswordPresenter forgetPasswordPresenter = new ForgetPasswordPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(forgetPasswordPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(forgetPasswordPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(forgetPasswordPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(forgetPasswordPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(forgetPasswordPresenter, provider7.get());
        ForgetPasswordPresenter_MembersInjector.injectMErrorHandler(forgetPasswordPresenter, provider3.get());
        ForgetPasswordPresenter_MembersInjector.injectMApplication(forgetPasswordPresenter, provider4.get());
        ForgetPasswordPresenter_MembersInjector.injectMImageLoader(forgetPasswordPresenter, provider5.get());
        ForgetPasswordPresenter_MembersInjector.injectMAppManager(forgetPasswordPresenter, provider6.get());
        return forgetPasswordPresenter;
    }

    public static ForgetPasswordPresenter_Factory create(Provider<ForgetPasswordContract.Model> provider, Provider<ForgetPasswordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ForgetPasswordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ForgetPasswordPresenter newForgetPasswordPresenter(ForgetPasswordContract.Model model, ForgetPasswordContract.View view) {
        return new ForgetPasswordPresenter(model, view);
    }
}
