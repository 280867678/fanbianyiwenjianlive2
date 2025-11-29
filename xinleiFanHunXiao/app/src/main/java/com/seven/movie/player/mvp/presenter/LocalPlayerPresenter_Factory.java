package com.seven.movie.player.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.LocalPlayerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class LocalPlayerPresenter_Factory implements Factory<LocalPlayerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LocalPlayerContract.Model> modelProvider;
    private final Provider<LocalPlayerContract.View> rootViewProvider;

    public LocalPlayerPresenter_Factory(Provider<LocalPlayerContract.Model> provider, Provider<LocalPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LocalPlayerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LocalPlayerPresenter provideInstance(Provider<LocalPlayerContract.Model> provider, Provider<LocalPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LocalPlayerPresenter localPlayerPresenter = new LocalPlayerPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(localPlayerPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(localPlayerPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(localPlayerPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(localPlayerPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(localPlayerPresenter, provider7.get());
        return localPlayerPresenter;
    }

    public static LocalPlayerPresenter_Factory create(Provider<LocalPlayerContract.Model> provider, Provider<LocalPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LocalPlayerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LocalPlayerPresenter newLocalPlayerPresenter(LocalPlayerContract.Model model, LocalPlayerContract.View view) {
        return new LocalPlayerPresenter(model, view);
    }
}
