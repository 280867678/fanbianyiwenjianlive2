package com.seven.movie.game.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class GameCenterSecondListPresenter_Factory implements Factory<GameCenterSecondListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterSecondListContract.Model> modelProvider;
    private final Provider<GameCenterSecondListContract.View> rootViewProvider;

    public GameCenterSecondListPresenter_Factory(Provider<GameCenterSecondListContract.Model> provider, Provider<GameCenterSecondListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterSecondListPresenter provideInstance(Provider<GameCenterSecondListContract.Model> provider, Provider<GameCenterSecondListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameCenterSecondListPresenter gameCenterSecondListPresenter = new GameCenterSecondListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterSecondListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterSecondListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterSecondListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterSecondListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterSecondListPresenter, provider7.get());
        return gameCenterSecondListPresenter;
    }

    public static GameCenterSecondListPresenter_Factory create(Provider<GameCenterSecondListContract.Model> provider, Provider<GameCenterSecondListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterSecondListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterSecondListPresenter newGameCenterSecondListPresenter(GameCenterSecondListContract.Model model, GameCenterSecondListContract.View view) {
        return new GameCenterSecondListPresenter(model, view);
    }
}
