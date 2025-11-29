package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.HomeLiveContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class HomeLivePresenter_Factory implements Factory<HomeLivePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HomeLiveContract.Model> modelProvider;
    private final Provider<HomeLiveContract.View> rootViewProvider;

    public HomeLivePresenter_Factory(Provider<HomeLiveContract.Model> provider, Provider<HomeLiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public HomeLivePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HomeLivePresenter provideInstance(Provider<HomeLiveContract.Model> provider, Provider<HomeLiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HomeLivePresenter homeLivePresenter = new HomeLivePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(homeLivePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(homeLivePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(homeLivePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(homeLivePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(homeLivePresenter, provider7.get());
        return homeLivePresenter;
    }

    public static HomeLivePresenter_Factory create(Provider<HomeLiveContract.Model> provider, Provider<HomeLiveContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HomeLivePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HomeLivePresenter newHomeLivePresenter(HomeLiveContract.Model model, HomeLiveContract.View view) {
        return new HomeLivePresenter(model, view);
    }
}
