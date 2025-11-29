package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class SVideoCollectPresenter_Factory implements Factory<SVideoCollectPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoModel> modelProvider;
    private final Provider<SVideoCollectContract.View> rootViewProvider;

    public SVideoCollectPresenter_Factory(Provider<VideoModel> provider, Provider<SVideoCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SVideoCollectPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SVideoCollectPresenter provideInstance(Provider<VideoModel> provider, Provider<SVideoCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SVideoCollectPresenter sVideoCollectPresenter = new SVideoCollectPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoCollectPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoCollectPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoCollectPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoCollectPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoCollectPresenter, provider7.get());
        return sVideoCollectPresenter;
    }

    public static SVideoCollectPresenter_Factory create(Provider<VideoModel> provider, Provider<SVideoCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SVideoCollectPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SVideoCollectPresenter newSVideoCollectPresenter(VideoModel videoModel, SVideoCollectContract.View view) {
        return new SVideoCollectPresenter(videoModel, view);
    }
}
