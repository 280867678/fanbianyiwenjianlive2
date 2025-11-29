package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVHotTopPresenter_Factory implements Factory<LVHotTopPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVHotTopContract$Model> modelProvider;
    private final Provider<LVHotTopContract$View> rootViewProvider;

    public LVHotTopPresenter_Factory(Provider<LVHotTopContract$Model> provider, Provider<LVHotTopContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVHotTopPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVHotTopPresenter provideInstance(Provider<LVHotTopContract$Model> provider, Provider<LVHotTopContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVHotTopPresenter = new LVHotTopPresenter((LVHotTopContract$Model) provider.get(), (LVHotTopContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVHotTopPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVHotTopPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVHotTopPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVHotTopPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVHotTopPresenter, (IRepositoryManager) provider7.get());
        return lVHotTopPresenter;
    }

    public static LVHotTopPresenter_Factory create(Provider<LVHotTopContract$Model> provider, Provider<LVHotTopContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVHotTopPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVHotTopPresenter newLVHotTopPresenter(LVHotTopContract$Model lVHotTopContract$Model, LVHotTopContract$View lVHotTopContract$View) {
        return new LVHotTopPresenter(lVHotTopContract$Model, lVHotTopContract$View);
    }
}
