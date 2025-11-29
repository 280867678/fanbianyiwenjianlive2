package com.seven.movie.actress.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.actress.mvp.contract.ActressDetailContract$Model;
import com.seven.movie.actress.mvp.contract.ActressDetailContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ActressDetailPresenter_Factory implements Factory<ActressDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ActressDetailContract$Model> modelProvider;
    private final Provider<ActressDetailContract$View> rootViewProvider;

    public ActressDetailPresenter_Factory(Provider<ActressDetailContract$Model> provider, Provider<ActressDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ActressDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ActressDetailPresenter provideInstance(Provider<ActressDetailContract$Model> provider, Provider<ActressDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter actressDetailPresenter = new ActressDetailPresenter((ActressDetailContract$Model) provider.get(), (ActressDetailContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(actressDetailPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(actressDetailPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(actressDetailPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(actressDetailPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(actressDetailPresenter, (IRepositoryManager) provider7.get());
        return actressDetailPresenter;
    }

    public static ActressDetailPresenter_Factory create(Provider<ActressDetailContract$Model> provider, Provider<ActressDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ActressDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ActressDetailPresenter newActressDetailPresenter(ActressDetailContract$Model actressDetailContract$Model, ActressDetailContract$View actressDetailContract$View) {
        return new ActressDetailPresenter(actressDetailContract$Model, actressDetailContract$View);
    }
}
