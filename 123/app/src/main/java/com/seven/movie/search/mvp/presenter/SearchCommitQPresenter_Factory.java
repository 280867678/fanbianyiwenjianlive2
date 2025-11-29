package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.SearchCommitQContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SearchCommitQPresenter_Factory implements Factory<SearchCommitQPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchCommitQContract.Model> modelProvider;
    private final Provider<SearchCommitQContract.View> rootViewProvider;

    public SearchCommitQPresenter_Factory(Provider<SearchCommitQContract.Model> provider, Provider<SearchCommitQContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchCommitQPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchCommitQPresenter provideInstance(Provider<SearchCommitQContract.Model> provider, Provider<SearchCommitQContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchCommitQPresenter searchCommitQPresenter = new SearchCommitQPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchCommitQPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchCommitQPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchCommitQPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchCommitQPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchCommitQPresenter, provider7.get());
        return searchCommitQPresenter;
    }

    public static SearchCommitQPresenter_Factory create(Provider<SearchCommitQContract.Model> provider, Provider<SearchCommitQContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchCommitQPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchCommitQPresenter newSearchCommitQPresenter(SearchCommitQContract.Model model, SearchCommitQContract.View view) {
        return new SearchCommitQPresenter(model, view);
    }
}
