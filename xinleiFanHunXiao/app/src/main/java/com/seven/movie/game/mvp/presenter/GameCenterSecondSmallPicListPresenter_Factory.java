package com.seven.movie.game.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class GameCenterSecondSmallPicListPresenter_Factory implements Factory<GameCenterSecondSmallPicListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterSecondSmallPicListContract.Model> modelProvider;
    private final Provider<GameCenterSecondSmallPicListContract.View> rootViewProvider;

    public GameCenterSecondSmallPicListPresenter_Factory(Provider<GameCenterSecondSmallPicListContract.Model> provider, Provider<GameCenterSecondSmallPicListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondSmallPicListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterSecondSmallPicListPresenter provideInstance(Provider<GameCenterSecondSmallPicListContract.Model> provider, Provider<GameCenterSecondSmallPicListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameCenterSecondSmallPicListPresenter gameCenterSecondSmallPicListPresenter = new GameCenterSecondSmallPicListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterSecondSmallPicListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterSecondSmallPicListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterSecondSmallPicListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterSecondSmallPicListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterSecondSmallPicListPresenter, provider7.get());
        return gameCenterSecondSmallPicListPresenter;
    }

    public static GameCenterSecondSmallPicListPresenter_Factory create(Provider<GameCenterSecondSmallPicListContract.Model> provider, Provider<GameCenterSecondSmallPicListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterSecondSmallPicListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterSecondSmallPicListPresenter newGameCenterSecondSmallPicListPresenter(GameCenterSecondSmallPicListContract.Model model, GameCenterSecondSmallPicListContract.View view) {
        return new GameCenterSecondSmallPicListPresenter(model, view);
    }
}
