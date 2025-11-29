package com.seven.movie.actress.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.actress.mvp.contract.ActressCollectContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes8.dex */
public final class ActressCollectPresenter_Factory implements Factory<ActressCollectPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoModel> modelProvider;
    private final Provider<ActressCollectContract.View> rootViewProvider;

    public ActressCollectPresenter_Factory(Provider<VideoModel> provider, Provider<ActressCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ActressCollectPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ActressCollectPresenter provideInstance(Provider<VideoModel> provider, Provider<ActressCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ActressCollectPresenter actressCollectPresenter = new ActressCollectPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(actressCollectPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(actressCollectPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(actressCollectPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(actressCollectPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(actressCollectPresenter, provider7.get());
        return actressCollectPresenter;
    }

    public static ActressCollectPresenter_Factory create(Provider<VideoModel> provider, Provider<ActressCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ActressCollectPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ActressCollectPresenter newActressCollectPresenter(VideoModel videoModel, ActressCollectContract.View view) {
        return new ActressCollectPresenter(videoModel, view);
    }
}
