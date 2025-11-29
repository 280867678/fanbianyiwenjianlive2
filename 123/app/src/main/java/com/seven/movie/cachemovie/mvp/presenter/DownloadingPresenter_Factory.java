package com.seven.movie.cachemovie.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class DownloadingPresenter_Factory implements Factory<DownloadingPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<DownloadingContract.Model> modelProvider;
    private final Provider<DownloadingContract.View> rootViewProvider;

    public DownloadingPresenter_Factory(Provider<DownloadingContract.Model> provider, Provider<DownloadingContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public DownloadingPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static DownloadingPresenter provideInstance(Provider<DownloadingContract.Model> provider, Provider<DownloadingContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        DownloadingPresenter downloadingPresenter = new DownloadingPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(downloadingPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(downloadingPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(downloadingPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(downloadingPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(downloadingPresenter, provider7.get());
        return downloadingPresenter;
    }

    public static DownloadingPresenter_Factory create(Provider<DownloadingContract.Model> provider, Provider<DownloadingContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new DownloadingPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static DownloadingPresenter newDownloadingPresenter(DownloadingContract.Model model, DownloadingContract.View view) {
        return new DownloadingPresenter(model, view);
    }
}
