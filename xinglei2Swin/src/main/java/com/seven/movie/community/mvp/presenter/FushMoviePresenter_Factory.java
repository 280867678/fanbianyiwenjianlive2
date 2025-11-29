package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.FushMovieContract$Model;
import com.seven.movie.community.mvp.contract.FushMovieContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class FushMoviePresenter_Factory implements Factory<FushMoviePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FushMovieContract$Model> modelProvider;
    private final Provider<FushMovieContract$View> rootViewProvider;

    public FushMoviePresenter_Factory(Provider<FushMovieContract$Model> provider, Provider<FushMovieContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public FushMoviePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FushMoviePresenter provideInstance(Provider<FushMovieContract$Model> provider, Provider<FushMovieContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter fushMoviePresenter = new FushMoviePresenter((FushMovieContract$Model) provider.get(), (FushMovieContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(fushMoviePresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(fushMoviePresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(fushMoviePresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(fushMoviePresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(fushMoviePresenter, (IRepositoryManager) provider7.get());
        return fushMoviePresenter;
    }

    public static FushMoviePresenter_Factory create(Provider<FushMovieContract$Model> provider, Provider<FushMovieContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FushMoviePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FushMoviePresenter newFushMoviePresenter(FushMovieContract$Model fushMovieContract$Model, FushMovieContract$View fushMovieContract$View) {
        return new FushMoviePresenter(fushMovieContract$Model, fushMovieContract$View);
    }
}
