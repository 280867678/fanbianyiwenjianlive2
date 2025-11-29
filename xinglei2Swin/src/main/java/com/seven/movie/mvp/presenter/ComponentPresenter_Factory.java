package com.seven.movie.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.mvp.contract.ComponentContract$Model;
import com.seven.movie.mvp.contract.ComponentContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ComponentPresenter_Factory implements Factory<ComponentPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ComponentContract$Model> modelProvider;
    private final Provider<ComponentContract$View> rootViewProvider;

    public ComponentPresenter_Factory(Provider<ComponentContract$Model> provider, Provider<ComponentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ComponentPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ComponentPresenter provideInstance(Provider<ComponentContract$Model> provider, Provider<ComponentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter componentPresenter = new ComponentPresenter((ComponentContract$Model) provider.get(), (ComponentContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(componentPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(componentPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(componentPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(componentPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(componentPresenter, (IRepositoryManager) provider7.get());
        return componentPresenter;
    }

    public static ComponentPresenter_Factory create(Provider<ComponentContract$Model> provider, Provider<ComponentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ComponentPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ComponentPresenter newComponentPresenter(ComponentContract$Model componentContract$Model, ComponentContract$View componentContract$View) {
        return new ComponentPresenter(componentContract$Model, componentContract$View);
    }
}
