package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoFilterContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class SearchResultLongVideoFilterPresenter_Factory implements Factory<SearchResultLongVideoFilterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchResultLongVideoFilterContract.Model> modelProvider;
    private final Provider<SearchResultLongVideoFilterContract.View> rootViewProvider;

    public SearchResultLongVideoFilterPresenter_Factory(Provider<SearchResultLongVideoFilterContract.Model> provider, Provider<SearchResultLongVideoFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoFilterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchResultLongVideoFilterPresenter provideInstance(Provider<SearchResultLongVideoFilterContract.Model> provider, Provider<SearchResultLongVideoFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchResultLongVideoFilterPresenter searchResultLongVideoFilterPresenter = new SearchResultLongVideoFilterPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchResultLongVideoFilterPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchResultLongVideoFilterPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchResultLongVideoFilterPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchResultLongVideoFilterPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchResultLongVideoFilterPresenter, provider7.get());
        return searchResultLongVideoFilterPresenter;
    }

    public static SearchResultLongVideoFilterPresenter_Factory create(Provider<SearchResultLongVideoFilterContract.Model> provider, Provider<SearchResultLongVideoFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchResultLongVideoFilterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchResultLongVideoFilterPresenter newSearchResultLongVideoFilterPresenter(SearchResultLongVideoFilterContract.Model model, SearchResultLongVideoFilterContract.View view) {
        return new SearchResultLongVideoFilterPresenter(model, view);
    }
}
