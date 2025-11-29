package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.ShareQRContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ShareQRPresenter_Factory implements Factory<ShareQRPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ShareQRContract.Model> modelProvider;
    private final Provider<ShareQRContract.View> rootViewProvider;

    public ShareQRPresenter_Factory(Provider<ShareQRContract.Model> provider, Provider<ShareQRContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ShareQRPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ShareQRPresenter provideInstance(Provider<ShareQRContract.Model> provider, Provider<ShareQRContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ShareQRPresenter shareQRPresenter = new ShareQRPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(shareQRPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(shareQRPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(shareQRPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(shareQRPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(shareQRPresenter, provider7.get());
        ShareQRPresenter_MembersInjector.injectMErrorHandler(shareQRPresenter, provider3.get());
        ShareQRPresenter_MembersInjector.injectMApplication(shareQRPresenter, provider4.get());
        ShareQRPresenter_MembersInjector.injectMImageLoader(shareQRPresenter, provider5.get());
        ShareQRPresenter_MembersInjector.injectMAppManager(shareQRPresenter, provider6.get());
        return shareQRPresenter;
    }

    public static ShareQRPresenter_Factory create(Provider<ShareQRContract.Model> provider, Provider<ShareQRContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ShareQRPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ShareQRPresenter newShareQRPresenter(ShareQRContract.Model model, ShareQRContract.View view) {
        return new ShareQRPresenter(model, view);
    }
}
