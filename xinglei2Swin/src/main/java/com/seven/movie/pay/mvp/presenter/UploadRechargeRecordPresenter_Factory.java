package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.Model;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class UploadRechargeRecordPresenter_Factory implements Factory<UploadRechargeRecordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<Model> modelProvider;
    private final Provider<View> rootViewProvider;

    public UploadRechargeRecordPresenter_Factory(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public UploadRechargeRecordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadRechargeRecordPresenter provideInstance(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter uploadRechargeRecordPresenter = new UploadRechargeRecordPresenter((Model) provider.get(), (View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadRechargeRecordPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadRechargeRecordPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadRechargeRecordPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadRechargeRecordPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadRechargeRecordPresenter, (IRepositoryManager) provider7.get());
        return uploadRechargeRecordPresenter;
    }

    public static UploadRechargeRecordPresenter_Factory create(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadRechargeRecordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadRechargeRecordPresenter newUploadRechargeRecordPresenter(Model model, View view) {
        return new UploadRechargeRecordPresenter(model, view);
    }
}
