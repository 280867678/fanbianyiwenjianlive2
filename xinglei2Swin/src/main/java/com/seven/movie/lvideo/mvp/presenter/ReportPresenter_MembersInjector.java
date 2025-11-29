package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ReportPresenter_MembersInjector implements MembersInjector<ReportPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public ReportPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<ReportPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new ReportPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(ReportPresenter reportPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(reportPresenter, (RxErrorHandler) this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(reportPresenter, (Application) this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(reportPresenter, (ImageLoader) this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(reportPresenter, (AppManager) this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(reportPresenter, (IRepositoryManager) this.mRepositoryManagerProvider.get());
    }
}
