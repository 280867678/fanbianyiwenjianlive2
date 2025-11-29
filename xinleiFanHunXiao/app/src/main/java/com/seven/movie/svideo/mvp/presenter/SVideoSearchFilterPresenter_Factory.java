package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class SVideoSearchFilterPresenter_Factory implements Factory<SVideoSearchFilterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SVideoSearchFilterContract.Model> modelProvider;
    private final Provider<SVideoSearchFilterContract.View> rootViewProvider;

    public SVideoSearchFilterPresenter_Factory(Provider<SVideoSearchFilterContract.Model> provider, Provider<SVideoSearchFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SVideoSearchFilterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SVideoSearchFilterPresenter provideInstance(Provider<SVideoSearchFilterContract.Model> provider, Provider<SVideoSearchFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SVideoSearchFilterPresenter sVideoSearchFilterPresenter = new SVideoSearchFilterPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoSearchFilterPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoSearchFilterPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoSearchFilterPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoSearchFilterPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoSearchFilterPresenter, provider7.get());
        return sVideoSearchFilterPresenter;
    }

    public static SVideoSearchFilterPresenter_Factory create(Provider<SVideoSearchFilterContract.Model> provider, Provider<SVideoSearchFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SVideoSearchFilterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SVideoSearchFilterPresenter newSVideoSearchFilterPresenter(SVideoSearchFilterContract.Model model, SVideoSearchFilterContract.View view) {
        return new SVideoSearchFilterPresenter(model, view);
    }
}
