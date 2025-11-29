package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.RedemptionCodeContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class RedemptionCodePresenter_Factory implements Factory<RedemptionCodePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<RedemptionCodeContract.Model> modelProvider;
    private final Provider<RedemptionCodeContract.View> rootViewProvider;

    public RedemptionCodePresenter_Factory(Provider<RedemptionCodeContract.Model> provider, Provider<RedemptionCodeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public RedemptionCodePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static RedemptionCodePresenter provideInstance(Provider<RedemptionCodeContract.Model> provider, Provider<RedemptionCodeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        RedemptionCodePresenter redemptionCodePresenter = new RedemptionCodePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(redemptionCodePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(redemptionCodePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(redemptionCodePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(redemptionCodePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(redemptionCodePresenter, provider7.get());
        return redemptionCodePresenter;
    }

    public static RedemptionCodePresenter_Factory create(Provider<RedemptionCodeContract.Model> provider, Provider<RedemptionCodeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new RedemptionCodePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static RedemptionCodePresenter newRedemptionCodePresenter(RedemptionCodeContract.Model model, RedemptionCodeContract.View view) {
        return new RedemptionCodePresenter(model, view);
    }
}
