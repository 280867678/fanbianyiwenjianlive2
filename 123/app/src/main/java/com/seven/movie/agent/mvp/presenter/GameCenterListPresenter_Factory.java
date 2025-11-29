package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class GameCenterListPresenter_Factory implements Factory<GameCenterListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterListContract.Model> modelProvider;
    private final Provider<GameCenterListContract.View> rootViewProvider;

    public GameCenterListPresenter_Factory(Provider<GameCenterListContract.Model> provider, Provider<GameCenterListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameCenterListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterListPresenter provideInstance(Provider<GameCenterListContract.Model> provider, Provider<GameCenterListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameCenterListPresenter gameCenterListPresenter = new GameCenterListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterListPresenter, provider7.get());
        return gameCenterListPresenter;
    }

    public static GameCenterListPresenter_Factory create(Provider<GameCenterListContract.Model> provider, Provider<GameCenterListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterListPresenter newGameCenterListPresenter(GameCenterListContract.Model model, GameCenterListContract.View view) {
        return new GameCenterListPresenter(model, view);
    }
}
