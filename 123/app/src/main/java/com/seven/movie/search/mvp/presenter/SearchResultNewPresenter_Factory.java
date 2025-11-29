package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.SearchResultNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SearchResultNewPresenter_Factory implements Factory<SearchResultNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchResultNewContract.Model> modelProvider;
    private final Provider<SearchResultNewContract.View> rootViewProvider;

    public SearchResultNewPresenter_Factory(Provider<SearchResultNewContract.Model> provider, Provider<SearchResultNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchResultNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchResultNewPresenter provideInstance(Provider<SearchResultNewContract.Model> provider, Provider<SearchResultNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchResultNewPresenter searchResultNewPresenter = new SearchResultNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchResultNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchResultNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchResultNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchResultNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchResultNewPresenter, provider7.get());
        return searchResultNewPresenter;
    }

    public static SearchResultNewPresenter_Factory create(Provider<SearchResultNewContract.Model> provider, Provider<SearchResultNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchResultNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchResultNewPresenter newSearchResultNewPresenter(SearchResultNewContract.Model model, SearchResultNewContract.View view) {
        return new SearchResultNewPresenter(model, view);
    }
}
