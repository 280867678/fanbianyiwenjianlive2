package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class SVideoClassifyListPresenter_MembersInjector implements MembersInjector<SVideoClassifyListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public SVideoClassifyListPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<SVideoClassifyListPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new SVideoClassifyListPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(SVideoClassifyListPresenter sVideoClassifyListPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoClassifyListPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoClassifyListPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoClassifyListPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoClassifyListPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoClassifyListPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(sVideoClassifyListPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(sVideoClassifyListPresenter, this.mApplicationProvider.get());
        injectMImageLoader(sVideoClassifyListPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(sVideoClassifyListPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(SVideoClassifyListPresenter sVideoClassifyListPresenter, RxErrorHandler rxErrorHandler) {
        sVideoClassifyListPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(SVideoClassifyListPresenter sVideoClassifyListPresenter, Application application) {
        sVideoClassifyListPresenter.mApplication = application;
    }

    public static void injectMImageLoader(SVideoClassifyListPresenter sVideoClassifyListPresenter, ImageLoader imageLoader) {
        sVideoClassifyListPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(SVideoClassifyListPresenter sVideoClassifyListPresenter, AppManager appManager) {
        sVideoClassifyListPresenter.mAppManager = appManager;
    }
}
