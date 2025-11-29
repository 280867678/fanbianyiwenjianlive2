package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ForgetPasswordPresenter_MembersInjector implements MembersInjector<ForgetPasswordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public ForgetPasswordPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<ForgetPasswordPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new ForgetPasswordPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(ForgetPasswordPresenter forgetPasswordPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(forgetPasswordPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(forgetPasswordPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(forgetPasswordPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(forgetPasswordPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(forgetPasswordPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(forgetPasswordPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(forgetPasswordPresenter, this.mApplicationProvider.get());
        injectMImageLoader(forgetPasswordPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(forgetPasswordPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(ForgetPasswordPresenter forgetPasswordPresenter, RxErrorHandler rxErrorHandler) {
        forgetPasswordPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(ForgetPasswordPresenter forgetPasswordPresenter, Application application) {
        forgetPasswordPresenter.mApplication = application;
    }

    public static void injectMImageLoader(ForgetPasswordPresenter forgetPasswordPresenter, ImageLoader imageLoader) {
        forgetPasswordPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(ForgetPasswordPresenter forgetPasswordPresenter, AppManager appManager) {
        forgetPasswordPresenter.mAppManager = appManager;
    }
}
