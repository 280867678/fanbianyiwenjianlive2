package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.SearchFilterContract$Model;
import com.seven.movie.home.mvp.contract.SearchFilterContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class SearchFilterPresenter_Factory implements Factory<SearchFilterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SearchFilterContract$Model> modelProvider;
    private final Provider<SearchFilterContract$View> rootViewProvider;

    public SearchFilterPresenter_Factory(Provider<SearchFilterContract$Model> provider, Provider<SearchFilterContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public SearchFilterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SearchFilterPresenter provideInstance(Provider<SearchFilterContract$Model> provider, Provider<SearchFilterContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter searchFilterPresenter = new SearchFilterPresenter((SearchFilterContract$Model) provider.get(), (SearchFilterContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(searchFilterPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(searchFilterPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(searchFilterPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(searchFilterPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(searchFilterPresenter, (IRepositoryManager) provider7.get());
        return searchFilterPresenter;
    }

    public static SearchFilterPresenter_Factory create(Provider<SearchFilterContract$Model> provider, Provider<SearchFilterContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SearchFilterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SearchFilterPresenter newSearchFilterPresenter(SearchFilterContract$Model searchFilterContract$Model, SearchFilterContract$View searchFilterContract$View) {
        return new SearchFilterPresenter(searchFilterContract$Model, searchFilterContract$View);
    }
}
