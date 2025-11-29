package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.SearchMcnResultContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SearchMcnResultPresenter_Factory implements Factory<SearchMcnResultPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchMcnResultContract.Model> modelProvider;
    private final Provider<SearchMcnResultContract.View> rootViewProvider;

    public SearchMcnResultPresenter_Factory(Provider<SearchMcnResultContract.Model> provider, Provider<SearchMcnResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchMcnResultPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchMcnResultPresenter provideInstance(Provider<SearchMcnResultContract.Model> provider, Provider<SearchMcnResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchMcnResultPresenter searchMcnResultPresenter = new SearchMcnResultPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchMcnResultPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchMcnResultPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchMcnResultPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchMcnResultPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchMcnResultPresenter, provider7.get());
        return searchMcnResultPresenter;
    }

    public static SearchMcnResultPresenter_Factory create(Provider<SearchMcnResultContract.Model> provider, Provider<SearchMcnResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchMcnResultPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchMcnResultPresenter newSearchMcnResultPresenter(SearchMcnResultContract.Model model, SearchMcnResultContract.View view) {
        return new SearchMcnResultPresenter(model, view);
    }
}
