package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class UploadRechargeRecordPresenter_Factory implements Factory<UploadRechargeRecordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UploadRechargeRecordContract.Model> modelProvider;
    private final Provider<UploadRechargeRecordContract.View> rootViewProvider;

    public UploadRechargeRecordPresenter_Factory(Provider<UploadRechargeRecordContract.Model> provider, Provider<UploadRechargeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UploadRechargeRecordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UploadRechargeRecordPresenter provideInstance(Provider<UploadRechargeRecordContract.Model> provider, Provider<UploadRechargeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UploadRechargeRecordPresenter uploadRechargeRecordPresenter = new UploadRechargeRecordPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(uploadRechargeRecordPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(uploadRechargeRecordPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(uploadRechargeRecordPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(uploadRechargeRecordPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(uploadRechargeRecordPresenter, provider7.get());
        return uploadRechargeRecordPresenter;
    }

    public static UploadRechargeRecordPresenter_Factory create(Provider<UploadRechargeRecordContract.Model> provider, Provider<UploadRechargeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UploadRechargeRecordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UploadRechargeRecordPresenter newUploadRechargeRecordPresenter(UploadRechargeRecordContract.Model model, UploadRechargeRecordContract.View view) {
        return new UploadRechargeRecordPresenter(model, view);
    }
}
