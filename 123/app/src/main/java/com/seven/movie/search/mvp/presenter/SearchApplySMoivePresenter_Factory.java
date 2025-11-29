package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SearchApplySMoivePresenter_Factory implements Factory<SearchApplySMoivePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchApplySMoiveContract.Model> modelProvider;
    private final Provider<SearchApplySMoiveContract.View> rootViewProvider;

    public SearchApplySMoivePresenter_Factory(Provider<SearchApplySMoiveContract.Model> provider, Provider<SearchApplySMoiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchApplySMoivePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchApplySMoivePresenter provideInstance(Provider<SearchApplySMoiveContract.Model> provider, Provider<SearchApplySMoiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchApplySMoivePresenter searchApplySMoivePresenter = new SearchApplySMoivePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchApplySMoivePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchApplySMoivePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchApplySMoivePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchApplySMoivePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchApplySMoivePresenter, provider7.get());
        return searchApplySMoivePresenter;
    }

    public static SearchApplySMoivePresenter_Factory create(Provider<SearchApplySMoiveContract.Model> provider, Provider<SearchApplySMoiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchApplySMoivePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchApplySMoivePresenter newSearchApplySMoivePresenter(SearchApplySMoiveContract.Model model, SearchApplySMoiveContract.View view) {
        return new SearchApplySMoivePresenter(model, view);
    }
}
