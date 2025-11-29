package com.seven.movie.game.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.game.mvp.contract.SearchGameContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class SearchGamePresenter_Factory implements Factory<SearchGamePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchGameContract.Model> modelProvider;
    private final Provider<SearchGameContract.View> rootViewProvider;

    public SearchGamePresenter_Factory(Provider<SearchGameContract.Model> provider, Provider<SearchGameContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SearchGamePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchGamePresenter provideInstance(Provider<SearchGameContract.Model> provider, Provider<SearchGameContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SearchGamePresenter searchGamePresenter = new SearchGamePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchGamePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchGamePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchGamePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchGamePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchGamePresenter, provider7.get());
        return searchGamePresenter;
    }

    public static SearchGamePresenter_Factory create(Provider<SearchGameContract.Model> provider, Provider<SearchGameContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchGamePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchGamePresenter newSearchGamePresenter(SearchGameContract.Model model, SearchGameContract.View view) {
        return new SearchGamePresenter(model, view);
    }
}
