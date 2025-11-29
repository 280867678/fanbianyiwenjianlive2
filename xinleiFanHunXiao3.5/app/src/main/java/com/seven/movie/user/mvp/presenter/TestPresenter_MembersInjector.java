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
public final class TestPresenter_MembersInjector implements MembersInjector<TestPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public TestPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<TestPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new TestPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(TestPresenter testPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(testPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(testPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(testPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(testPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(testPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(testPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(testPresenter, this.mApplicationProvider.get());
        injectMImageLoader(testPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(testPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(TestPresenter testPresenter, RxErrorHandler rxErrorHandler) {
        testPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(TestPresenter testPresenter, Application application) {
        testPresenter.mApplication = application;
    }

    public static void injectMImageLoader(TestPresenter testPresenter, ImageLoader imageLoader) {
        testPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(TestPresenter testPresenter, AppManager appManager) {
        testPresenter.mAppManager = appManager;
    }
}
