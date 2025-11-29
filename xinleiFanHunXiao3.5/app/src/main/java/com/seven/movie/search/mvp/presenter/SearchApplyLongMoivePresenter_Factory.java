package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SearchApplyLongMoivePresenter_Factory implements Factory<SearchApplyLongMoivePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchApplyLongMoiveContract.Model> modelProvider;
    private final Provider<SearchApplyLongMoiveContract.View> rootViewProvider;

    public SearchApplyLongMoivePresenter_Factory(Provider<SearchApplyLongMoiveContract.Model> provider, Provider<SearchApplyLongMoiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchApplyLongMoivePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchApplyLongMoivePresenter provideInstance(Provider<SearchApplyLongMoiveContract.Model> provider, Provider<SearchApplyLongMoiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchApplyLongMoivePresenter searchApplyLongMoivePresenter = new SearchApplyLongMoivePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchApplyLongMoivePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchApplyLongMoivePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchApplyLongMoivePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchApplyLongMoivePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchApplyLongMoivePresenter, provider7.get());
        return searchApplyLongMoivePresenter;
    }

    public static SearchApplyLongMoivePresenter_Factory create(Provider<SearchApplyLongMoiveContract.Model> provider, Provider<SearchApplyLongMoiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchApplyLongMoivePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchApplyLongMoivePresenter newSearchApplyLongMoivePresenter(SearchApplyLongMoiveContract.Model model, SearchApplyLongMoiveContract.View view) {
        return new SearchApplyLongMoivePresenter(model, view);
    }
}
