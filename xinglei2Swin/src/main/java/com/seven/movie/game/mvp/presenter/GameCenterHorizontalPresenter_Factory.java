package com.seven.movie.game.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class GameCenterHorizontalPresenter_Factory implements Factory<GameCenterHorizontalPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterHorizontalContract$Model> modelProvider;
    private final Provider<GameCenterHorizontalContract$View> rootViewProvider;

    public GameCenterHorizontalPresenter_Factory(Provider<GameCenterHorizontalContract$Model> provider, Provider<GameCenterHorizontalContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public GameCenterHorizontalPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterHorizontalPresenter provideInstance(Provider<GameCenterHorizontalContract$Model> provider, Provider<GameCenterHorizontalContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter gameCenterHorizontalPresenter = new GameCenterHorizontalPresenter((GameCenterHorizontalContract$Model) provider.get(), (GameCenterHorizontalContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterHorizontalPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterHorizontalPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterHorizontalPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterHorizontalPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterHorizontalPresenter, (IRepositoryManager) provider7.get());
        return gameCenterHorizontalPresenter;
    }

    public static GameCenterHorizontalPresenter_Factory create(Provider<GameCenterHorizontalContract$Model> provider, Provider<GameCenterHorizontalContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterHorizontalPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterHorizontalPresenter newGameCenterHorizontalPresenter(GameCenterHorizontalContract$Model gameCenterHorizontalContract$Model, GameCenterHorizontalContract$View gameCenterHorizontalContract$View) {
        return new GameCenterHorizontalPresenter(gameCenterHorizontalContract$Model, gameCenterHorizontalContract$View);
    }
}
