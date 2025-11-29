package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LVideoInfoPresenter_Factory implements Factory<LVideoInfoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVideoInfoContract$Model> modelProvider;
    private final Provider<LVideoInfoContract$View> rootViewProvider;

    public LVideoInfoPresenter_Factory(Provider<LVideoInfoContract$Model> provider, Provider<LVideoInfoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LVideoInfoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVideoInfoPresenter provideInstance(Provider<LVideoInfoContract$Model> provider, Provider<LVideoInfoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter lVideoInfoPresenter = new LVideoInfoPresenter((LVideoInfoContract$Model) provider.get(), (LVideoInfoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVideoInfoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVideoInfoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVideoInfoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVideoInfoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVideoInfoPresenter, (IRepositoryManager) provider7.get());
        return lVideoInfoPresenter;
    }

    public static LVideoInfoPresenter_Factory create(Provider<LVideoInfoContract$Model> provider, Provider<LVideoInfoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVideoInfoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVideoInfoPresenter newLVideoInfoPresenter(LVideoInfoContract$Model lVideoInfoContract$Model, LVideoInfoContract$View lVideoInfoContract$View) {
        return new LVideoInfoPresenter(lVideoInfoContract$Model, lVideoInfoContract$View);
    }
}
