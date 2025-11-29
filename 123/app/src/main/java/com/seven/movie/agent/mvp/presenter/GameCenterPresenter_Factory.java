package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.GameCenterContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class GameCenterPresenter_Factory implements Factory<GameCenterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterContract.Model> modelProvider;
    private final Provider<GameCenterContract.View> rootViewProvider;

    public GameCenterPresenter_Factory(Provider<GameCenterContract.Model> provider, Provider<GameCenterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameCenterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterPresenter provideInstance(Provider<GameCenterContract.Model> provider, Provider<GameCenterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameCenterPresenter gameCenterPresenter = new GameCenterPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterPresenter, provider7.get());
        return gameCenterPresenter;
    }

    public static GameCenterPresenter_Factory create(Provider<GameCenterContract.Model> provider, Provider<GameCenterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterPresenter newGameCenterPresenter(GameCenterContract.Model model, GameCenterContract.View view) {
        return new GameCenterPresenter(model, view);
    }
}
