package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class TitleLVideoPresenter_Factory implements Factory<TitleLVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<TitleLVideoContract$Model> modelProvider;
    private final Provider<TitleLVideoContract$View> rootViewProvider;

    public TitleLVideoPresenter_Factory(Provider<TitleLVideoContract$Model> provider, Provider<TitleLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public TitleLVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static TitleLVideoPresenter provideInstance(Provider<TitleLVideoContract$Model> provider, Provider<TitleLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter titleLVideoPresenter = new TitleLVideoPresenter((TitleLVideoContract$Model) provider.get(), (TitleLVideoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(titleLVideoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(titleLVideoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(titleLVideoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(titleLVideoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(titleLVideoPresenter, (IRepositoryManager) provider7.get());
        return titleLVideoPresenter;
    }

    public static TitleLVideoPresenter_Factory create(Provider<TitleLVideoContract$Model> provider, Provider<TitleLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new TitleLVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static TitleLVideoPresenter newTitleLVideoPresenter(TitleLVideoContract$Model titleLVideoContract$Model, TitleLVideoContract$View titleLVideoContract$View) {
        return new TitleLVideoPresenter(titleLVideoContract$Model, titleLVideoContract$View);
    }
}
