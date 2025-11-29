package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class VipPayPresenter_MembersInjector implements MembersInjector<VipPayPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public VipPayPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<VipPayPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new VipPayPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(VipPayPresenter vipPayPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(vipPayPresenter, (RxErrorHandler) this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(vipPayPresenter, (Application) this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(vipPayPresenter, (ImageLoader) this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(vipPayPresenter, (AppManager) this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(vipPayPresenter, (IRepositoryManager) this.mRepositoryManagerProvider.get());
    }
}
