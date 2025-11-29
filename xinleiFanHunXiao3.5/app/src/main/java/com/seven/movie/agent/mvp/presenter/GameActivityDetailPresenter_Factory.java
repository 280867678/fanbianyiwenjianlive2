package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.GameActivityDetailContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class GameActivityDetailPresenter_Factory implements Factory<GameActivityDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GameActivityDetailContract.Model> modelProvider;
    private final Provider<GameActivityDetailContract.View> rootViewProvider;

    public GameActivityDetailPresenter_Factory(Provider<GameActivityDetailContract.Model> provider, Provider<GameActivityDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GameActivityDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GameActivityDetailPresenter provideInstance(Provider<GameActivityDetailContract.Model> provider, Provider<GameActivityDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GameActivityDetailPresenter gameActivityDetailPresenter = new GameActivityDetailPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(gameActivityDetailPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(gameActivityDetailPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(gameActivityDetailPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(gameActivityDetailPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(gameActivityDetailPresenter, provider7.get());
        return gameActivityDetailPresenter;
    }

    public static GameActivityDetailPresenter_Factory create(Provider<GameActivityDetailContract.Model> provider, Provider<GameActivityDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GameActivityDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GameActivityDetailPresenter newGameActivityDetailPresenter(GameActivityDetailContract.Model model, GameActivityDetailContract.View view) {
        return new GameActivityDetailPresenter(model, view);
    }
}
