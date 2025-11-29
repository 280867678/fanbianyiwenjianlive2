package com.seven.movie.actress.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ActressInfoNewPresenter_Factory implements Factory<ActressInfoNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoModel> modelProvider;
    private final Provider<ActressInfoNewContract$View> rootViewProvider;

    public ActressInfoNewPresenter_Factory(Provider<VideoModel> provider, Provider<ActressInfoNewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ActressInfoNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ActressInfoNewPresenter provideInstance(Provider<VideoModel> provider, Provider<ActressInfoNewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter actressInfoNewPresenter = new ActressInfoNewPresenter((VideoModel) provider.get(), (ActressInfoNewContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(actressInfoNewPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(actressInfoNewPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(actressInfoNewPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(actressInfoNewPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(actressInfoNewPresenter, (IRepositoryManager) provider7.get());
        return actressInfoNewPresenter;
    }

    public static ActressInfoNewPresenter_Factory create(Provider<VideoModel> provider, Provider<ActressInfoNewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ActressInfoNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ActressInfoNewPresenter newActressInfoNewPresenter(VideoModel videoModel, ActressInfoNewContract$View actressInfoNewContract$View) {
        return new ActressInfoNewPresenter(videoModel, actressInfoNewContract$View);
    }
}
