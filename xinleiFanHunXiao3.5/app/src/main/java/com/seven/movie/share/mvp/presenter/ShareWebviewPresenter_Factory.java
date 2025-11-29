package com.seven.movie.share.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.share.mvp.contract.ShareWebviewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class ShareWebviewPresenter_Factory implements Factory<ShareWebviewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ShareWebviewContract.Model> modelProvider;
    private final Provider<ShareWebviewContract.View> rootViewProvider;

    public ShareWebviewPresenter_Factory(Provider<ShareWebviewContract.Model> provider, Provider<ShareWebviewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ShareWebviewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ShareWebviewPresenter provideInstance(Provider<ShareWebviewContract.Model> provider, Provider<ShareWebviewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ShareWebviewPresenter shareWebviewPresenter = new ShareWebviewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(shareWebviewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(shareWebviewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(shareWebviewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(shareWebviewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(shareWebviewPresenter, provider7.get());
        return shareWebviewPresenter;
    }

    public static ShareWebviewPresenter_Factory create(Provider<ShareWebviewContract.Model> provider, Provider<ShareWebviewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ShareWebviewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ShareWebviewPresenter newShareWebviewPresenter(ShareWebviewContract.Model model, ShareWebviewContract.View view) {
        return new ShareWebviewPresenter(model, view);
    }
}
