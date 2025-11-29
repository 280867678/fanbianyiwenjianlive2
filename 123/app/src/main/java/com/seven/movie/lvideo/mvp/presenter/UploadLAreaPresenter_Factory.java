package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class UploadLAreaPresenter_Factory implements Factory<UploadLAreaPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadLAreaContract.Model> modelProvider;
    private final Provider<UploadLAreaContract.View> rootViewProvider;

    public UploadLAreaPresenter_Factory(Provider<UploadLAreaContract.Model> provider, Provider<UploadLAreaContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UploadLAreaPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadLAreaPresenter provideInstance(Provider<UploadLAreaContract.Model> provider, Provider<UploadLAreaContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UploadLAreaPresenter uploadLAreaPresenter = new UploadLAreaPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadLAreaPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadLAreaPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadLAreaPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadLAreaPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadLAreaPresenter, provider7.get());
        return uploadLAreaPresenter;
    }

    public static UploadLAreaPresenter_Factory create(Provider<UploadLAreaContract.Model> provider, Provider<UploadLAreaContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadLAreaPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadLAreaPresenter newUploadLAreaPresenter(UploadLAreaContract.Model model, UploadLAreaContract.View view) {
        return new UploadLAreaPresenter(model, view);
    }
}
