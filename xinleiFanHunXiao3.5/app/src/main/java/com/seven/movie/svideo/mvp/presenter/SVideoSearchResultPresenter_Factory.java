package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class SVideoSearchResultPresenter_Factory implements Factory<SVideoSearchResultPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SVideoSearchResultContract.Model> modelProvider;
    private final Provider<SVideoSearchResultContract.View> rootViewProvider;

    public SVideoSearchResultPresenter_Factory(Provider<SVideoSearchResultContract.Model> provider, Provider<SVideoSearchResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SVideoSearchResultPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SVideoSearchResultPresenter provideInstance(Provider<SVideoSearchResultContract.Model> provider, Provider<SVideoSearchResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SVideoSearchResultPresenter sVideoSearchResultPresenter = new SVideoSearchResultPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoSearchResultPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoSearchResultPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoSearchResultPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoSearchResultPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoSearchResultPresenter, provider7.get());
        return sVideoSearchResultPresenter;
    }

    public static SVideoSearchResultPresenter_Factory create(Provider<SVideoSearchResultContract.Model> provider, Provider<SVideoSearchResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SVideoSearchResultPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SVideoSearchResultPresenter newSVideoSearchResultPresenter(SVideoSearchResultContract.Model model, SVideoSearchResultContract.View view) {
        return new SVideoSearchResultPresenter(model, view);
    }
}
