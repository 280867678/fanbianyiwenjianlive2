package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract$Model;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class HotTopListPresenter_Factory implements Factory<HotTopListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HotTopListContract$Model> modelProvider;
    private final Provider<HotTopListContract$View> rootViewProvider;

    public HotTopListPresenter_Factory(Provider<HotTopListContract$Model> provider, Provider<HotTopListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public HotTopListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HotTopListPresenter provideInstance(Provider<HotTopListContract$Model> provider, Provider<HotTopListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter hotTopListPresenter = new HotTopListPresenter((HotTopListContract$Model) provider.get(), (HotTopListContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hotTopListPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hotTopListPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hotTopListPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hotTopListPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hotTopListPresenter, (IRepositoryManager) provider7.get());
        return hotTopListPresenter;
    }

    public static HotTopListPresenter_Factory create(Provider<HotTopListContract$Model> provider, Provider<HotTopListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HotTopListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HotTopListPresenter newHotTopListPresenter(HotTopListContract$Model hotTopListContract$Model, HotTopListContract$View hotTopListContract$View) {
        return new HotTopListPresenter(hotTopListContract$Model, hotTopListContract$View);
    }
}
