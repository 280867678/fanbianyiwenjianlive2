package com.seven.movie.uploadfilm.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class UploadTipsPresenter_Factory implements Factory<UploadTipsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadTipsContract.Model> modelProvider;
    private final Provider<UploadTipsContract.View> rootViewProvider;

    public UploadTipsPresenter_Factory(Provider<UploadTipsContract.Model> provider, Provider<UploadTipsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UploadTipsPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadTipsPresenter provideInstance(Provider<UploadTipsContract.Model> provider, Provider<UploadTipsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UploadTipsPresenter uploadTipsPresenter = new UploadTipsPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadTipsPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadTipsPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadTipsPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadTipsPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadTipsPresenter, provider7.get());
        return uploadTipsPresenter;
    }

    public static UploadTipsPresenter_Factory create(Provider<UploadTipsContract.Model> provider, Provider<UploadTipsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadTipsPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadTipsPresenter newUploadTipsPresenter(UploadTipsContract.Model model, UploadTipsContract.View view) {
        return new UploadTipsPresenter(model, view);
    }
}
