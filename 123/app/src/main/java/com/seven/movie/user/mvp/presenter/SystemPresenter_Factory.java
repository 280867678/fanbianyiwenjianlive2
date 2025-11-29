package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.SystemContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class SystemPresenter_Factory implements Factory<SystemPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SystemContract.Model> modelProvider;
    private final Provider<SystemContract.View> rootViewProvider;

    public SystemPresenter_Factory(Provider<SystemContract.Model> provider, Provider<SystemContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SystemPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SystemPresenter provideInstance(Provider<SystemContract.Model> provider, Provider<SystemContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SystemPresenter systemPresenter = new SystemPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(systemPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(systemPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(systemPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(systemPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(systemPresenter, provider7.get());
        return systemPresenter;
    }

    public static SystemPresenter_Factory create(Provider<SystemContract.Model> provider, Provider<SystemContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SystemPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SystemPresenter newSystemPresenter(SystemContract.Model model, SystemContract.View view) {
        return new SystemPresenter(model, view);
    }
}
