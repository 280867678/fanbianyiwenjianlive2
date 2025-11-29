package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.ReportContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class ReportPresenter_Factory implements Factory<ReportPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ReportContract.Model> modelProvider;
    private final Provider<ReportContract.View> rootViewProvider;

    public ReportPresenter_Factory(Provider<ReportContract.Model> provider, Provider<ReportContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ReportPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ReportPresenter provideInstance(Provider<ReportContract.Model> provider, Provider<ReportContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ReportPresenter reportPresenter = new ReportPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(reportPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(reportPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(reportPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(reportPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(reportPresenter, provider7.get());
        return reportPresenter;
    }

    public static ReportPresenter_Factory create(Provider<ReportContract.Model> provider, Provider<ReportContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ReportPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ReportPresenter newReportPresenter(ReportContract.Model model, ReportContract.View view) {
        return new ReportPresenter(model, view);
    }
}
