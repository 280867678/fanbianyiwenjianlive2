package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class AVSearchFilterPresenter_Factory implements Factory<AVSearchFilterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AVSearchFilterContract.Model> modelProvider;
    private final Provider<AVSearchFilterContract.View> rootViewProvider;

    public AVSearchFilterPresenter_Factory(Provider<AVSearchFilterContract.Model> provider, Provider<AVSearchFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public AVSearchFilterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AVSearchFilterPresenter provideInstance(Provider<AVSearchFilterContract.Model> provider, Provider<AVSearchFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        AVSearchFilterPresenter aVSearchFilterPresenter = new AVSearchFilterPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(aVSearchFilterPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(aVSearchFilterPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(aVSearchFilterPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(aVSearchFilterPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(aVSearchFilterPresenter, provider7.get());
        return aVSearchFilterPresenter;
    }

    public static AVSearchFilterPresenter_Factory create(Provider<AVSearchFilterContract.Model> provider, Provider<AVSearchFilterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AVSearchFilterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AVSearchFilterPresenter newAVSearchFilterPresenter(AVSearchFilterContract.Model model, AVSearchFilterContract.View view) {
        return new AVSearchFilterPresenter(model, view);
    }
}
