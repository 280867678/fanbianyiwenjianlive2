package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.GameCenterKContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class GameCenterKPresenter_Factory implements Factory<GameCenterKPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterKContract.Model> modelProvider;
    private final Provider<GameCenterKContract.View> rootViewProvider;

    public GameCenterKPresenter_Factory(Provider<GameCenterKContract.Model> provider, Provider<GameCenterKContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameCenterKPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterKPresenter provideInstance(Provider<GameCenterKContract.Model> provider, Provider<GameCenterKContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameCenterKPresenter gameCenterKPresenter = new GameCenterKPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterKPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterKPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterKPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterKPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterKPresenter, provider7.get());
        return gameCenterKPresenter;
    }

    public static GameCenterKPresenter_Factory create(Provider<GameCenterKContract.Model> provider, Provider<GameCenterKContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterKPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterKPresenter newGameCenterKPresenter(GameCenterKContract.Model model, GameCenterKContract.View view) {
        return new GameCenterKPresenter(model, view);
    }
}
