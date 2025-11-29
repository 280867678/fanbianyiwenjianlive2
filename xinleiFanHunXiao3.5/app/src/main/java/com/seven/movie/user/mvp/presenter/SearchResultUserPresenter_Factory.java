package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.SearchResultUserContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class SearchResultUserPresenter_Factory implements Factory<SearchResultUserPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchResultUserContract.Model> modelProvider;
    private final Provider<SearchResultUserContract.View> rootViewProvider;

    public SearchResultUserPresenter_Factory(Provider<SearchResultUserContract.Model> provider, Provider<SearchResultUserContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchResultUserPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchResultUserPresenter provideInstance(Provider<SearchResultUserContract.Model> provider, Provider<SearchResultUserContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchResultUserPresenter searchResultUserPresenter = new SearchResultUserPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchResultUserPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchResultUserPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchResultUserPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchResultUserPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchResultUserPresenter, provider7.get());
        return searchResultUserPresenter;
    }

    public static SearchResultUserPresenter_Factory create(Provider<SearchResultUserContract.Model> provider, Provider<SearchResultUserContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchResultUserPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchResultUserPresenter newSearchResultUserPresenter(SearchResultUserContract.Model model, SearchResultUserContract.View view) {
        return new SearchResultUserPresenter(model, view);
    }
}
