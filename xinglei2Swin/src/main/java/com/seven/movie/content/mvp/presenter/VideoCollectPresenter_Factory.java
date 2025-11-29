package com.seven.movie.content.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.content.mvp.contract.VideoCollectContract$Model;
import com.seven.movie.content.mvp.contract.VideoCollectContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class VideoCollectPresenter_Factory implements Factory<VideoCollectPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoCollectContract$Model> modelProvider;
    private final Provider<VideoCollectContract$View> rootViewProvider;

    public VideoCollectPresenter_Factory(Provider<VideoCollectContract$Model> provider, Provider<VideoCollectContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public VideoCollectPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VideoCollectPresenter provideInstance(Provider<VideoCollectContract$Model> provider, Provider<VideoCollectContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter videoCollectPresenter = new VideoCollectPresenter((VideoCollectContract$Model) provider.get(), (VideoCollectContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(videoCollectPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(videoCollectPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(videoCollectPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(videoCollectPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(videoCollectPresenter, (IRepositoryManager) provider7.get());
        return videoCollectPresenter;
    }

    public static VideoCollectPresenter_Factory create(Provider<VideoCollectContract$Model> provider, Provider<VideoCollectContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VideoCollectPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VideoCollectPresenter newVideoCollectPresenter(VideoCollectContract$Model videoCollectContract$Model, VideoCollectContract$View videoCollectContract$View) {
        return new VideoCollectPresenter(videoCollectContract$Model, videoCollectContract$View);
    }
}
