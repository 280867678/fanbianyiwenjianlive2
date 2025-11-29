package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class UploadLVideoPresenter_Factory implements Factory<UploadLVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadLVideoContract.Model> modelProvider;
    private final Provider<UploadLVideoContract.View> rootViewProvider;

    public UploadLVideoPresenter_Factory(Provider<UploadLVideoContract.Model> provider, Provider<UploadLVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UploadLVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadLVideoPresenter provideInstance(Provider<UploadLVideoContract.Model> provider, Provider<UploadLVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UploadLVideoPresenter uploadLVideoPresenter = new UploadLVideoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadLVideoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadLVideoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadLVideoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadLVideoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadLVideoPresenter, provider7.get());
        return uploadLVideoPresenter;
    }

    public static UploadLVideoPresenter_Factory create(Provider<UploadLVideoContract.Model> provider, Provider<UploadLVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadLVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadLVideoPresenter newUploadLVideoPresenter(UploadLVideoContract.Model model, UploadLVideoContract.View view) {
        return new UploadLVideoPresenter(model, view);
    }
}
