package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class SearchResultShortVideoPresenter_Factory implements Factory<SearchResultShortVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchResultShortVideoContract.Model> modelProvider;
    private final Provider<SearchResultShortVideoContract.View> rootViewProvider;

    public SearchResultShortVideoPresenter_Factory(Provider<SearchResultShortVideoContract.Model> provider, Provider<SearchResultShortVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchResultShortVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchResultShortVideoPresenter provideInstance(Provider<SearchResultShortVideoContract.Model> provider, Provider<SearchResultShortVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchResultShortVideoPresenter searchResultShortVideoPresenter = new SearchResultShortVideoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchResultShortVideoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchResultShortVideoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchResultShortVideoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchResultShortVideoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchResultShortVideoPresenter, provider7.get());
        return searchResultShortVideoPresenter;
    }

    public static SearchResultShortVideoPresenter_Factory create(Provider<SearchResultShortVideoContract.Model> provider, Provider<SearchResultShortVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchResultShortVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchResultShortVideoPresenter newSearchResultShortVideoPresenter(SearchResultShortVideoContract.Model model, SearchResultShortVideoContract.View view) {
        return new SearchResultShortVideoPresenter(model, view);
    }
}
