package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.RedemptionRecordContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class RedemptionRecordPresenter_Factory implements Factory<RedemptionRecordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<RedemptionRecordContract.Model> modelProvider;
    private final Provider<RedemptionRecordContract.View> rootViewProvider;

    public RedemptionRecordPresenter_Factory(Provider<RedemptionRecordContract.Model> provider, Provider<RedemptionRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public RedemptionRecordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static RedemptionRecordPresenter provideInstance(Provider<RedemptionRecordContract.Model> provider, Provider<RedemptionRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        RedemptionRecordPresenter redemptionRecordPresenter = new RedemptionRecordPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(redemptionRecordPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(redemptionRecordPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(redemptionRecordPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(redemptionRecordPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(redemptionRecordPresenter, provider7.get());
        return redemptionRecordPresenter;
    }

    public static RedemptionRecordPresenter_Factory create(Provider<RedemptionRecordContract.Model> provider, Provider<RedemptionRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new RedemptionRecordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static RedemptionRecordPresenter newRedemptionRecordPresenter(RedemptionRecordContract.Model model, RedemptionRecordContract.View view) {
        return new RedemptionRecordPresenter(model, view);
    }
}
