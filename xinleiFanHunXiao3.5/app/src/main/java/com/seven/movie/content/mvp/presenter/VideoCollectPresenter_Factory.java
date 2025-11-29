package com.seven.movie.content.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.content.mvp.contract.VideoCollectContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class VideoCollectPresenter_Factory implements Factory<VideoCollectPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoCollectContract.Model> modelProvider;
    private final Provider<VideoCollectContract.View> rootViewProvider;

    public VideoCollectPresenter_Factory(Provider<VideoCollectContract.Model> provider, Provider<VideoCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public VideoCollectPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VideoCollectPresenter provideInstance(Provider<VideoCollectContract.Model> provider, Provider<VideoCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        VideoCollectPresenter videoCollectPresenter = new VideoCollectPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(videoCollectPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(videoCollectPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(videoCollectPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(videoCollectPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(videoCollectPresenter, provider7.get());
        return videoCollectPresenter;
    }

    public static VideoCollectPresenter_Factory create(Provider<VideoCollectContract.Model> provider, Provider<VideoCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VideoCollectPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VideoCollectPresenter newVideoCollectPresenter(VideoCollectContract.Model model, VideoCollectContract.View view) {
        return new VideoCollectPresenter(model, view);
    }
}
