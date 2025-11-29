package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class SearchResultLongVideoPresenter_Factory implements Factory<SearchResultLongVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchResultLongVideoContract.Model> modelProvider;
    private final Provider<SearchResultLongVideoContract.View> rootViewProvider;

    public SearchResultLongVideoPresenter_Factory(Provider<SearchResultLongVideoContract.Model> provider, Provider<SearchResultLongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchResultLongVideoPresenter provideInstance(Provider<SearchResultLongVideoContract.Model> provider, Provider<SearchResultLongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchResultLongVideoPresenter searchResultLongVideoPresenter = new SearchResultLongVideoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchResultLongVideoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchResultLongVideoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchResultLongVideoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchResultLongVideoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchResultLongVideoPresenter, provider7.get());
        return searchResultLongVideoPresenter;
    }

    public static SearchResultLongVideoPresenter_Factory create(Provider<SearchResultLongVideoContract.Model> provider, Provider<SearchResultLongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchResultLongVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchResultLongVideoPresenter newSearchResultLongVideoPresenter(SearchResultLongVideoContract.Model model, SearchResultLongVideoContract.View view) {
        return new SearchResultLongVideoPresenter(model, view);
    }
}
