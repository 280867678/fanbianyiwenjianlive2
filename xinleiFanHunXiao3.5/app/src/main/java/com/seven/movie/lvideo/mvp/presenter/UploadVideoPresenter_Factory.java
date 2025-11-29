package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class UploadVideoPresenter_Factory implements Factory<UploadVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadVideoContract.Model> modelProvider;
    private final Provider<UploadVideoContract.View> rootViewProvider;

    public UploadVideoPresenter_Factory(Provider<UploadVideoContract.Model> provider, Provider<UploadVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UploadVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadVideoPresenter provideInstance(Provider<UploadVideoContract.Model> provider, Provider<UploadVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UploadVideoPresenter uploadVideoPresenter = new UploadVideoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadVideoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadVideoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadVideoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadVideoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadVideoPresenter, provider7.get());
        return uploadVideoPresenter;
    }

    public static UploadVideoPresenter_Factory create(Provider<UploadVideoContract.Model> provider, Provider<UploadVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadVideoPresenter newUploadVideoPresenter(UploadVideoContract.Model model, UploadVideoContract.View view) {
        return new UploadVideoPresenter(model, view);
    }
}
