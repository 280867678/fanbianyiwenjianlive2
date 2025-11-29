package com.seven.movie.common.base;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.common.BizService;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class HBizPresenter_MembersInjector<B extends BizService, M extends IModel, V extends IView> implements MembersInjector<HBizPresenter<B, M, V>> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public HBizPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static <B extends BizService, M extends IModel, V extends IView> MembersInjector<HBizPresenter<B, M, V>> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new HBizPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(HBizPresenter<B, M, V> hBizPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hBizPresenter, (RxErrorHandler) this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hBizPresenter, (Application) this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hBizPresenter, (ImageLoader) this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hBizPresenter, (AppManager) this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hBizPresenter, (IRepositoryManager) this.mRepositoryManagerProvider.get());
        injectMRepositoryManager(hBizPresenter, (IRepositoryManager) this.mRepositoryManagerProvider.get());
    }

    public static <B extends BizService, M extends IModel, V extends IView> void injectMRepositoryManager(HBizPresenter<B, M, V> hBizPresenter, IRepositoryManager iRepositoryManager) {
        hBizPresenter.mRepositoryManager = iRepositoryManager;
    }
}
