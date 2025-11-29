package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.VideoInfoContract$Model;
import com.seven.movie.home.mvp.contract.VideoInfoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class VideoInfoPresenter_Factory implements Factory<VideoInfoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoInfoContract$Model> modelProvider;
    private final Provider<VideoInfoContract$View> rootViewProvider;

    public VideoInfoPresenter_Factory(Provider<VideoInfoContract$Model> provider, Provider<VideoInfoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public VideoInfoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VideoInfoPresenter provideInstance(Provider<VideoInfoContract$Model> provider, Provider<VideoInfoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter videoInfoPresenter = new VideoInfoPresenter((VideoInfoContract$Model) provider.get(), (VideoInfoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(videoInfoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(videoInfoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(videoInfoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(videoInfoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(videoInfoPresenter, (IRepositoryManager) provider7.get());
        return videoInfoPresenter;
    }

    public static VideoInfoPresenter_Factory create(Provider<VideoInfoContract$Model> provider, Provider<VideoInfoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VideoInfoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VideoInfoPresenter newVideoInfoPresenter(VideoInfoContract$Model videoInfoContract$Model, VideoInfoContract$View videoInfoContract$View) {
        return new VideoInfoPresenter(videoInfoContract$Model, videoInfoContract$View);
    }
}
