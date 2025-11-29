package com.seven.movie.game.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class GameCenterSecondBigPicListPresenter_Factory implements Factory<GameCenterSecondBigPicListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterSecondBigPicListContract$Model> modelProvider;
    private final Provider<GameCenterSecondBigPicListContract$View> rootViewProvider;

    public GameCenterSecondBigPicListPresenter_Factory(Provider<GameCenterSecondBigPicListContract$Model> provider, Provider<GameCenterSecondBigPicListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public GameCenterSecondBigPicListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterSecondBigPicListPresenter provideInstance(Provider<GameCenterSecondBigPicListContract$Model> provider, Provider<GameCenterSecondBigPicListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter gameCenterSecondBigPicListPresenter = new GameCenterSecondBigPicListPresenter((GameCenterSecondBigPicListContract$Model) provider.get(), (GameCenterSecondBigPicListContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterSecondBigPicListPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterSecondBigPicListPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterSecondBigPicListPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterSecondBigPicListPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterSecondBigPicListPresenter, (IRepositoryManager) provider7.get());
        return gameCenterSecondBigPicListPresenter;
    }

    public static GameCenterSecondBigPicListPresenter_Factory create(Provider<GameCenterSecondBigPicListContract$Model> provider, Provider<GameCenterSecondBigPicListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterSecondBigPicListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterSecondBigPicListPresenter newGameCenterSecondBigPicListPresenter(GameCenterSecondBigPicListContract$Model gameCenterSecondBigPicListContract$Model, GameCenterSecondBigPicListContract$View gameCenterSecondBigPicListContract$View) {
        return new GameCenterSecondBigPicListPresenter(gameCenterSecondBigPicListContract$Model, gameCenterSecondBigPicListContract$View);
    }
}
