package com.seven.movie.uploadfilm.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsPcContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class UploadTipsPcPresenter_Factory implements Factory<UploadTipsPcPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadTipsPcContract.Model> modelProvider;
    private final Provider<UploadTipsPcContract.View> rootViewProvider;

    public UploadTipsPcPresenter_Factory(Provider<UploadTipsPcContract.Model> provider, Provider<UploadTipsPcContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UploadTipsPcPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadTipsPcPresenter provideInstance(Provider<UploadTipsPcContract.Model> provider, Provider<UploadTipsPcContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UploadTipsPcPresenter uploadTipsPcPresenter = new UploadTipsPcPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadTipsPcPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadTipsPcPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadTipsPcPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadTipsPcPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadTipsPcPresenter, provider7.get());
        return uploadTipsPcPresenter;
    }

    public static UploadTipsPcPresenter_Factory create(Provider<UploadTipsPcContract.Model> provider, Provider<UploadTipsPcContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadTipsPcPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadTipsPcPresenter newUploadTipsPcPresenter(UploadTipsPcContract.Model model, UploadTipsPcContract.View view) {
        return new UploadTipsPcPresenter(model, view);
    }
}
