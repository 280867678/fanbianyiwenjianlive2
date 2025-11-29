package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class GameCenterNewMainPresenter_Factory implements Factory<GameCenterNewMainPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterNewMainContract.Model> modelProvider;
    private final Provider<GameCenterNewMainContract.View> rootViewProvider;

    public GameCenterNewMainPresenter_Factory(Provider<GameCenterNewMainContract.Model> provider, Provider<GameCenterNewMainContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameCenterNewMainPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterNewMainPresenter provideInstance(Provider<GameCenterNewMainContract.Model> provider, Provider<GameCenterNewMainContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameCenterNewMainPresenter gameCenterNewMainPresenter = new GameCenterNewMainPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterNewMainPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterNewMainPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterNewMainPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterNewMainPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterNewMainPresenter, provider7.get());
        return gameCenterNewMainPresenter;
    }

    public static GameCenterNewMainPresenter_Factory create(Provider<GameCenterNewMainContract.Model> provider, Provider<GameCenterNewMainContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterNewMainPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterNewMainPresenter newGameCenterNewMainPresenter(GameCenterNewMainContract.Model model, GameCenterNewMainContract.View view) {
        return new GameCenterNewMainPresenter(model, view);
    }
}
