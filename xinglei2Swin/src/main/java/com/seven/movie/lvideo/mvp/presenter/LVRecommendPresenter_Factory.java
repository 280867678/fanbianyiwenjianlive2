package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVRecommendPresenter_Factory implements Factory<LVRecommendPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVRecommendContract$Model> modelProvider;
    private final Provider<LVRecommendContract$View> rootViewProvider;

    public LVRecommendPresenter_Factory(Provider<LVRecommendContract$Model> provider, Provider<LVRecommendContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVRecommendPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVRecommendPresenter provideInstance(Provider<LVRecommendContract$Model> provider, Provider<LVRecommendContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVRecommendPresenter = new LVRecommendPresenter((LVRecommendContract$Model) provider.get(), (LVRecommendContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVRecommendPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVRecommendPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVRecommendPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVRecommendPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVRecommendPresenter, (IRepositoryManager) provider7.get());
        return lVRecommendPresenter;
    }

    public static LVRecommendPresenter_Factory create(Provider<LVRecommendContract$Model> provider, Provider<LVRecommendContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVRecommendPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVRecommendPresenter newLVRecommendPresenter(LVRecommendContract$Model lVRecommendContract$Model, LVRecommendContract$View lVRecommendContract$View) {
        return new LVRecommendPresenter(lVRecommendContract$Model, lVRecommendContract$View);
    }
}
