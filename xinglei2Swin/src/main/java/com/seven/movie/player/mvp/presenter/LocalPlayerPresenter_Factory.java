package com.seven.movie.player.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.LocalPlayerContract$View;
import com.seven.movie.player.mvp.contract.LocalPlayerContract.Model;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class LocalPlayerPresenter_Factory implements Factory<LocalPlayerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<Model> modelProvider;
    private final Provider<LocalPlayerContract$View> rootViewProvider;

    public LocalPlayerPresenter_Factory(Provider<Model> provider, Provider<LocalPlayerContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public LocalPlayerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LocalPlayerPresenter provideInstance(Provider<Model> provider, Provider<LocalPlayerContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter localPlayerPresenter = new LocalPlayerPresenter((Model) provider.get(), (LocalPlayerContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(localPlayerPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(localPlayerPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(localPlayerPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(localPlayerPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(localPlayerPresenter, (IRepositoryManager) provider7.get());
        return localPlayerPresenter;
    }

    public static LocalPlayerPresenter_Factory create(Provider<Model> provider, Provider<LocalPlayerContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LocalPlayerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LocalPlayerPresenter newLocalPlayerPresenter(Model model, LocalPlayerContract$View localPlayerContract$View) {
        return new LocalPlayerPresenter(model, localPlayerContract$View);
    }
}
