package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.SearchHotContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SearchHotPresenter_Factory implements Factory<SearchHotPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchHotContract.Model> modelProvider;
    private final Provider<SearchHotContract.View> rootViewProvider;

    public SearchHotPresenter_Factory(Provider<SearchHotContract.Model> provider, Provider<SearchHotContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchHotPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchHotPresenter provideInstance(Provider<SearchHotContract.Model> provider, Provider<SearchHotContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchHotPresenter searchHotPresenter = new SearchHotPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchHotPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchHotPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchHotPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchHotPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchHotPresenter, provider7.get());
        return searchHotPresenter;
    }

    public static SearchHotPresenter_Factory create(Provider<SearchHotContract.Model> provider, Provider<SearchHotContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchHotPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchHotPresenter newSearchHotPresenter(SearchHotContract.Model model, SearchHotContract.View view) {
        return new SearchHotPresenter(model, view);
    }
}
