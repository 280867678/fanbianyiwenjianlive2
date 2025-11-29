package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVHotRankPresenter_Factory implements Factory<LVHotRankPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVHotRankContract$Model> modelProvider;
    private final Provider<LVHotRankContract$View> rootViewProvider;

    public LVHotRankPresenter_Factory(Provider<LVHotRankContract$Model> provider, Provider<LVHotRankContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVHotRankPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVHotRankPresenter provideInstance(Provider<LVHotRankContract$Model> provider, Provider<LVHotRankContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVHotRankPresenter = new LVHotRankPresenter((LVHotRankContract$Model) provider.get(), (LVHotRankContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVHotRankPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVHotRankPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVHotRankPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVHotRankPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVHotRankPresenter, (IRepositoryManager) provider7.get());
        return lVHotRankPresenter;
    }

    public static LVHotRankPresenter_Factory create(Provider<LVHotRankContract$Model> provider, Provider<LVHotRankContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVHotRankPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVHotRankPresenter newLVHotRankPresenter(LVHotRankContract$Model lVHotRankContract$Model, LVHotRankContract$View lVHotRankContract$View) {
        return new LVHotRankPresenter(lVHotRankContract$Model, lVHotRankContract$View);
    }
}
