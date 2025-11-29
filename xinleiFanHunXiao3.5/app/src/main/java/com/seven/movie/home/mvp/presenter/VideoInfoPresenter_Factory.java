package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.VideoInfoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class VideoInfoPresenter_Factory implements Factory<VideoInfoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoInfoContract.Model> modelProvider;
    private final Provider<VideoInfoContract.View> rootViewProvider;

    public VideoInfoPresenter_Factory(Provider<VideoInfoContract.Model> provider, Provider<VideoInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public VideoInfoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VideoInfoPresenter provideInstance(Provider<VideoInfoContract.Model> provider, Provider<VideoInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        VideoInfoPresenter videoInfoPresenter = new VideoInfoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(videoInfoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(videoInfoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(videoInfoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(videoInfoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(videoInfoPresenter, provider7.get());
        return videoInfoPresenter;
    }

    public static VideoInfoPresenter_Factory create(Provider<VideoInfoContract.Model> provider, Provider<VideoInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VideoInfoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VideoInfoPresenter newVideoInfoPresenter(VideoInfoContract.Model model, VideoInfoContract.View view) {
        return new VideoInfoPresenter(model, view);
    }
}
