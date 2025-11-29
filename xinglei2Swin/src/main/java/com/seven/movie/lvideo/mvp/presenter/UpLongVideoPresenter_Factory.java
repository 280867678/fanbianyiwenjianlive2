package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class UpLongVideoPresenter_Factory implements Factory<UpLongVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UpLongVideoContract$Model> modelProvider;
    private final Provider<UpLongVideoContract$View> rootViewProvider;

    public UpLongVideoPresenter_Factory(Provider<UpLongVideoContract$Model> provider, Provider<UpLongVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public UpLongVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UpLongVideoPresenter provideInstance(Provider<UpLongVideoContract$Model> provider, Provider<UpLongVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter upLongVideoPresenter = new UpLongVideoPresenter((UpLongVideoContract$Model) provider.get(), (UpLongVideoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(upLongVideoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(upLongVideoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(upLongVideoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(upLongVideoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(upLongVideoPresenter, (IRepositoryManager) provider7.get());
        return upLongVideoPresenter;
    }

    public static UpLongVideoPresenter_Factory create(Provider<UpLongVideoContract$Model> provider, Provider<UpLongVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UpLongVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UpLongVideoPresenter newUpLongVideoPresenter(UpLongVideoContract$Model upLongVideoContract$Model, UpLongVideoContract$View upLongVideoContract$View) {
        return new UpLongVideoPresenter(upLongVideoContract$Model, upLongVideoContract$View);
    }
}
