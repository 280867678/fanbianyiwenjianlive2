package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$Model;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class VideoCutPresenter_Factory implements Factory<VideoCutPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<VideoCutContract$Model> modelProvider;
    private final Provider<VideoCutContract$View> rootViewProvider;

    public VideoCutPresenter_Factory(Provider<VideoCutContract$Model> provider, Provider<VideoCutContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public VideoCutPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static VideoCutPresenter provideInstance(Provider<VideoCutContract$Model> provider, Provider<VideoCutContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter videoCutPresenter = new VideoCutPresenter((VideoCutContract$Model) provider.get(), (VideoCutContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(videoCutPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(videoCutPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(videoCutPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(videoCutPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(videoCutPresenter, (IRepositoryManager) provider7.get());
        return videoCutPresenter;
    }

    public static VideoCutPresenter_Factory create(Provider<VideoCutContract$Model> provider, Provider<VideoCutContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new VideoCutPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static VideoCutPresenter newVideoCutPresenter(VideoCutContract$Model videoCutContract$Model, VideoCutContract$View videoCutContract$View) {
        return new VideoCutPresenter(videoCutContract$Model, videoCutContract$View);
    }
}
