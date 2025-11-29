package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class UploadLAreaPresenter_Factory implements Factory<UploadLAreaPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadLAreaContract$Model> modelProvider;
    private final Provider<UploadLAreaContract$View> rootViewProvider;

    public UploadLAreaPresenter_Factory(Provider<UploadLAreaContract$Model> provider, Provider<UploadLAreaContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public UploadLAreaPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadLAreaPresenter provideInstance(Provider<UploadLAreaContract$Model> provider, Provider<UploadLAreaContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter uploadLAreaPresenter = new UploadLAreaPresenter((UploadLAreaContract$Model) provider.get(), (UploadLAreaContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadLAreaPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadLAreaPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadLAreaPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadLAreaPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadLAreaPresenter, (IRepositoryManager) provider7.get());
        return uploadLAreaPresenter;
    }

    public static UploadLAreaPresenter_Factory create(Provider<UploadLAreaContract$Model> provider, Provider<UploadLAreaContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadLAreaPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadLAreaPresenter newUploadLAreaPresenter(UploadLAreaContract$Model uploadLAreaContract$Model, UploadLAreaContract$View uploadLAreaContract$View) {
        return new UploadLAreaPresenter(uploadLAreaContract$Model, uploadLAreaContract$View);
    }
}
