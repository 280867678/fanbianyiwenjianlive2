package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVideoSingleVideoPresenter_Factory implements Factory<LVideoSingleVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVideoSingleVideoContract$Model> modelProvider;
    private final Provider<LVideoSingleVideoContract$View> rootViewProvider;

    public LVideoSingleVideoPresenter_Factory(Provider<LVideoSingleVideoContract$Model> provider, Provider<LVideoSingleVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVideoSingleVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVideoSingleVideoPresenter provideInstance(Provider<LVideoSingleVideoContract$Model> provider, Provider<LVideoSingleVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVideoSingleVideoPresenter = new LVideoSingleVideoPresenter((LVideoSingleVideoContract$Model) provider.get(), (LVideoSingleVideoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVideoSingleVideoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVideoSingleVideoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVideoSingleVideoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVideoSingleVideoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVideoSingleVideoPresenter, (IRepositoryManager) provider7.get());
        return lVideoSingleVideoPresenter;
    }

    public static LVideoSingleVideoPresenter_Factory create(Provider<LVideoSingleVideoContract$Model> provider, Provider<LVideoSingleVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVideoSingleVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVideoSingleVideoPresenter newLVideoSingleVideoPresenter(LVideoSingleVideoContract$Model lVideoSingleVideoContract$Model, LVideoSingleVideoContract$View lVideoSingleVideoContract$View) {
        return new LVideoSingleVideoPresenter(lVideoSingleVideoContract$Model, lVideoSingleVideoContract$View);
    }
}
