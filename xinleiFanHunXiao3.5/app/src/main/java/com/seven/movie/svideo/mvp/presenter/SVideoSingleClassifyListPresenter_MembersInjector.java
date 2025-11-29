package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class SVideoSingleClassifyListPresenter_MembersInjector implements MembersInjector<SVideoSingleClassifyListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public SVideoSingleClassifyListPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<SVideoSingleClassifyListPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new SVideoSingleClassifyListPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(SVideoSingleClassifyListPresenter sVideoSingleClassifyListPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoSingleClassifyListPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoSingleClassifyListPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoSingleClassifyListPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoSingleClassifyListPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoSingleClassifyListPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(sVideoSingleClassifyListPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(sVideoSingleClassifyListPresenter, this.mApplicationProvider.get());
        injectMImageLoader(sVideoSingleClassifyListPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(sVideoSingleClassifyListPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(SVideoSingleClassifyListPresenter sVideoSingleClassifyListPresenter, RxErrorHandler rxErrorHandler) {
        sVideoSingleClassifyListPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(SVideoSingleClassifyListPresenter sVideoSingleClassifyListPresenter, Application application) {
        sVideoSingleClassifyListPresenter.mApplication = application;
    }

    public static void injectMImageLoader(SVideoSingleClassifyListPresenter sVideoSingleClassifyListPresenter, ImageLoader imageLoader) {
        sVideoSingleClassifyListPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(SVideoSingleClassifyListPresenter sVideoSingleClassifyListPresenter, AppManager appManager) {
        sVideoSingleClassifyListPresenter.mAppManager = appManager;
    }
}
