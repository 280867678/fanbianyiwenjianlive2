package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class FushMoviePresenter_MembersInjector implements MembersInjector<FushMoviePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public FushMoviePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<FushMoviePresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new FushMoviePresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(FushMoviePresenter fushMoviePresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(fushMoviePresenter, (RxErrorHandler) this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(fushMoviePresenter, (Application) this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(fushMoviePresenter, (ImageLoader) this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(fushMoviePresenter, (AppManager) this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(fushMoviePresenter, (IRepositoryManager) this.mRepositoryManagerProvider.get());
    }
}
