package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract$Model;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LevelCenterPresenter_Factory implements Factory<LevelCenterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LevelCenterContract$Model> modelProvider;
    private final Provider<LevelCenterContract$View> rootViewProvider;

    public LevelCenterPresenter_Factory(Provider<LevelCenterContract$Model> provider, Provider<LevelCenterContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LevelCenterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LevelCenterPresenter provideInstance(Provider<LevelCenterContract$Model> provider, Provider<LevelCenterContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter levelCenterPresenter = new LevelCenterPresenter((LevelCenterContract$Model) provider.get(), (LevelCenterContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(levelCenterPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(levelCenterPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(levelCenterPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(levelCenterPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(levelCenterPresenter, (IRepositoryManager) provider7.get());
        return levelCenterPresenter;
    }

    public static LevelCenterPresenter_Factory create(Provider<LevelCenterContract$Model> provider, Provider<LevelCenterContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LevelCenterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LevelCenterPresenter newLevelCenterPresenter(LevelCenterContract$Model levelCenterContract$Model, LevelCenterContract$View levelCenterContract$View) {
        return new LevelCenterPresenter(levelCenterContract$Model, levelCenterContract$View);
    }
}
