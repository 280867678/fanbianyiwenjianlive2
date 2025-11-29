package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVideoDetaiPresenter_Factory implements Factory<LVideoDetaiPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVideoDetaiContract$Model> modelProvider;
    private final Provider<LVideoDetaiContract$View> rootViewProvider;

    public LVideoDetaiPresenter_Factory(Provider<LVideoDetaiContract$Model> provider, Provider<LVideoDetaiContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVideoDetaiPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVideoDetaiPresenter provideInstance(Provider<LVideoDetaiContract$Model> provider, Provider<LVideoDetaiContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVideoDetaiPresenter = new LVideoDetaiPresenter((LVideoDetaiContract$Model) provider.get(), (LVideoDetaiContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVideoDetaiPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVideoDetaiPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVideoDetaiPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVideoDetaiPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVideoDetaiPresenter, (IRepositoryManager) provider7.get());
        return lVideoDetaiPresenter;
    }

    public static LVideoDetaiPresenter_Factory create(Provider<LVideoDetaiContract$Model> provider, Provider<LVideoDetaiContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVideoDetaiPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVideoDetaiPresenter newLVideoDetaiPresenter(LVideoDetaiContract$Model lVideoDetaiContract$Model, LVideoDetaiContract$View lVideoDetaiContract$View) {
        return new LVideoDetaiPresenter(lVideoDetaiContract$Model, lVideoDetaiContract$View);
    }
}
