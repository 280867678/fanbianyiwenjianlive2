package com.seven.movie.cachemovie.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class DownloadedPresenter_Factory implements Factory<DownloadedPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<DownloadedContract.Model> modelProvider;
    private final Provider<DownloadedContract.View> rootViewProvider;

    public DownloadedPresenter_Factory(Provider<DownloadedContract.Model> provider, Provider<DownloadedContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public DownloadedPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static DownloadedPresenter provideInstance(Provider<DownloadedContract.Model> provider, Provider<DownloadedContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        DownloadedPresenter downloadedPresenter = new DownloadedPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(downloadedPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(downloadedPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(downloadedPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(downloadedPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(downloadedPresenter, provider7.get());
        return downloadedPresenter;
    }

    public static DownloadedPresenter_Factory create(Provider<DownloadedContract.Model> provider, Provider<DownloadedContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new DownloadedPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static DownloadedPresenter newDownloadedPresenter(DownloadedContract.Model model, DownloadedContract.View view) {
        return new DownloadedPresenter(model, view);
    }
}
