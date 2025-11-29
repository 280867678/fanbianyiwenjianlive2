package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class UploadExplanationPresenter_Factory implements Factory<UploadExplanationPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadExplanationContract$Model> modelProvider;
    private final Provider<UploadExplanationContract$View> rootViewProvider;

    public UploadExplanationPresenter_Factory(Provider<UploadExplanationContract$Model> provider, Provider<UploadExplanationContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public UploadExplanationPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadExplanationPresenter provideInstance(Provider<UploadExplanationContract$Model> provider, Provider<UploadExplanationContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter uploadExplanationPresenter = new UploadExplanationPresenter((UploadExplanationContract$Model) provider.get(), (UploadExplanationContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadExplanationPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadExplanationPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadExplanationPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadExplanationPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadExplanationPresenter, (IRepositoryManager) provider7.get());
        return uploadExplanationPresenter;
    }

    public static UploadExplanationPresenter_Factory create(Provider<UploadExplanationContract$Model> provider, Provider<UploadExplanationContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadExplanationPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadExplanationPresenter newUploadExplanationPresenter(UploadExplanationContract$Model uploadExplanationContract$Model, UploadExplanationContract$View uploadExplanationContract$View) {
        return new UploadExplanationPresenter(uploadExplanationContract$Model, uploadExplanationContract$View);
    }
}
