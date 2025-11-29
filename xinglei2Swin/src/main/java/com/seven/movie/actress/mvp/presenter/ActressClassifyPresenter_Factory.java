package com.seven.movie.actress.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$Model;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ActressClassifyPresenter_Factory implements Factory<ActressClassifyPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ActressClassifyContract$Model> modelProvider;
    private final Provider<ActressClassifyContract$View> rootViewProvider;

    public ActressClassifyPresenter_Factory(Provider<ActressClassifyContract$Model> provider, Provider<ActressClassifyContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ActressClassifyPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ActressClassifyPresenter provideInstance(Provider<ActressClassifyContract$Model> provider, Provider<ActressClassifyContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter actressClassifyPresenter = new ActressClassifyPresenter((ActressClassifyContract$Model) provider.get(), (ActressClassifyContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(actressClassifyPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(actressClassifyPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(actressClassifyPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(actressClassifyPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(actressClassifyPresenter, (IRepositoryManager) provider7.get());
        return actressClassifyPresenter;
    }

    public static ActressClassifyPresenter_Factory create(Provider<ActressClassifyContract$Model> provider, Provider<ActressClassifyContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ActressClassifyPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ActressClassifyPresenter newActressClassifyPresenter(ActressClassifyContract$Model actressClassifyContract$Model, ActressClassifyContract$View actressClassifyContract$View) {
        return new ActressClassifyPresenter(actressClassifyContract$Model, actressClassifyContract$View);
    }
}
