package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class GameCenterNewPresenter_Factory implements Factory<GameCenterNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameCenterNewContract.Model> modelProvider;
    private final Provider<GameCenterNewContract.View> rootViewProvider;

    public GameCenterNewPresenter_Factory(Provider<GameCenterNewContract.Model> provider, Provider<GameCenterNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameCenterNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameCenterNewPresenter provideInstance(Provider<GameCenterNewContract.Model> provider, Provider<GameCenterNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameCenterNewPresenter gameCenterNewPresenter = new GameCenterNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameCenterNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameCenterNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameCenterNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameCenterNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameCenterNewPresenter, provider7.get());
        return gameCenterNewPresenter;
    }

    public static GameCenterNewPresenter_Factory create(Provider<GameCenterNewContract.Model> provider, Provider<GameCenterNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameCenterNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameCenterNewPresenter newGameCenterNewPresenter(GameCenterNewContract.Model model, GameCenterNewContract.View view) {
        return new GameCenterNewPresenter(model, view);
    }
}
