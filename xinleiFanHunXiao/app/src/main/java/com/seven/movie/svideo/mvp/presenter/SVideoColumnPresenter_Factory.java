package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SVideoColumnContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class SVideoColumnPresenter_Factory implements Factory<SVideoColumnPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SVideoColumnContract.Model> modelProvider;
    private final Provider<SVideoColumnContract.View> rootViewProvider;

    public SVideoColumnPresenter_Factory(Provider<SVideoColumnContract.Model> provider, Provider<SVideoColumnContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SVideoColumnPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SVideoColumnPresenter provideInstance(Provider<SVideoColumnContract.Model> provider, Provider<SVideoColumnContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SVideoColumnPresenter sVideoColumnPresenter = new SVideoColumnPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoColumnPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoColumnPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoColumnPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoColumnPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoColumnPresenter, provider7.get());
        return sVideoColumnPresenter;
    }

    public static SVideoColumnPresenter_Factory create(Provider<SVideoColumnContract.Model> provider, Provider<SVideoColumnContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SVideoColumnPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SVideoColumnPresenter newSVideoColumnPresenter(SVideoColumnContract.Model model, SVideoColumnContract.View view) {
        return new SVideoColumnPresenter(model, view);
    }
}
