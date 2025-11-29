package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SearchResultApplyMoviePresenter_Factory implements Factory<SearchResultApplyMoviePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchResultApplyMovieContract.Model> modelProvider;
    private final Provider<SearchResultApplyMovieContract.View> rootViewProvider;

    public SearchResultApplyMoviePresenter_Factory(Provider<SearchResultApplyMovieContract.Model> provider, Provider<SearchResultApplyMovieContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchResultApplyMoviePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchResultApplyMoviePresenter provideInstance(Provider<SearchResultApplyMovieContract.Model> provider, Provider<SearchResultApplyMovieContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchResultApplyMoviePresenter searchResultApplyMoviePresenter = new SearchResultApplyMoviePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchResultApplyMoviePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchResultApplyMoviePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchResultApplyMoviePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchResultApplyMoviePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchResultApplyMoviePresenter, provider7.get());
        return searchResultApplyMoviePresenter;
    }

    public static SearchResultApplyMoviePresenter_Factory create(Provider<SearchResultApplyMovieContract.Model> provider, Provider<SearchResultApplyMovieContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchResultApplyMoviePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchResultApplyMoviePresenter newSearchResultApplyMoviePresenter(SearchResultApplyMovieContract.Model model, SearchResultApplyMovieContract.View view) {
        return new SearchResultApplyMoviePresenter(model, view);
    }
}
