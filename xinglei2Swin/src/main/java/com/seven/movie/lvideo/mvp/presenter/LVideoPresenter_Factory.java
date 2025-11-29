package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVideoPresenter_Factory implements Factory<LVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVideoContract$Model> modelProvider;
    private final Provider<LVideoContract$View> rootViewProvider;

    public LVideoPresenter_Factory(Provider<LVideoContract$Model> provider, Provider<LVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVideoPresenter provideInstance(Provider<LVideoContract$Model> provider, Provider<LVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVideoPresenter = new LVideoPresenter((LVideoContract$Model) provider.get(), (LVideoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVideoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVideoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVideoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVideoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVideoPresenter, (IRepositoryManager) provider7.get());
        return lVideoPresenter;
    }

    public static LVideoPresenter_Factory create(Provider<LVideoContract$Model> provider, Provider<LVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVideoPresenter newLVideoPresenter(LVideoContract$Model lVideoContract$Model, LVideoContract$View lVideoContract$View) {
        return new LVideoPresenter(lVideoContract$Model, lVideoContract$View);
    }
}
