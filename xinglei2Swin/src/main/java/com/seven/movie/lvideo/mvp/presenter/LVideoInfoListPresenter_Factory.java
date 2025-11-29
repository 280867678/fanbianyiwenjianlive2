package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVideoInfoListPresenter_Factory implements Factory<LVideoInfoListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVideoInfoListContract$Model> modelProvider;
    private final Provider<LVideoInfoListContract$View> rootViewProvider;

    public LVideoInfoListPresenter_Factory(Provider<LVideoInfoListContract$Model> provider, Provider<LVideoInfoListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVideoInfoListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVideoInfoListPresenter provideInstance(Provider<LVideoInfoListContract$Model> provider, Provider<LVideoInfoListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVideoInfoListPresenter = new LVideoInfoListPresenter((LVideoInfoListContract$Model) provider.get(), (LVideoInfoListContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVideoInfoListPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVideoInfoListPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVideoInfoListPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVideoInfoListPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVideoInfoListPresenter, (IRepositoryManager) provider7.get());
        return lVideoInfoListPresenter;
    }

    public static LVideoInfoListPresenter_Factory create(Provider<LVideoInfoListContract$Model> provider, Provider<LVideoInfoListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVideoInfoListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVideoInfoListPresenter newLVideoInfoListPresenter(LVideoInfoListContract$Model lVideoInfoListContract$Model, LVideoInfoListContract$View lVideoInfoListContract$View) {
        return new LVideoInfoListPresenter(lVideoInfoListContract$Model, lVideoInfoListContract$View);
    }
}
