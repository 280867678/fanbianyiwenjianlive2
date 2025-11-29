package com.seven.movie.actress.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes8.dex */
public final class MovieListPresenter_Factory implements Factory<MovieListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MovieListContract.Model> modelProvider;
    private final Provider<MovieListContract.View> rootViewProvider;

    public MovieListPresenter_Factory(Provider<MovieListContract.Model> provider, Provider<MovieListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MovieListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MovieListPresenter provideInstance(Provider<MovieListContract.Model> provider, Provider<MovieListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MovieListPresenter movieListPresenter = new MovieListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(movieListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(movieListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(movieListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(movieListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(movieListPresenter, provider7.get());
        return movieListPresenter;
    }

    public static MovieListPresenter_Factory create(Provider<MovieListContract.Model> provider, Provider<MovieListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MovieListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MovieListPresenter newMovieListPresenter(MovieListContract.Model model, MovieListContract.View view) {
        return new MovieListPresenter(model, view);
    }
}
