package com.seven.movie.common.base;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes10.dex */
public final class HLWBasePresenter_MembersInjector<M extends IModel, V extends IView> implements MembersInjector<HLWBasePresenter<M, V>> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HLWBasePresenter) ((HLWBasePresenter) obj));
    }

    public HLWBasePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static <M extends IModel, V extends IView> MembersInjector<HLWBasePresenter<M, V>> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new HLWBasePresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(HLWBasePresenter<M, V> hLWBasePresenter) {
        injectMErrorHandler(hLWBasePresenter, this.mErrorHandlerProvider.get());
        injectMApplication(hLWBasePresenter, this.mApplicationProvider.get());
        injectMImageLoader(hLWBasePresenter, this.mImageLoaderProvider.get());
        injectMAppManager(hLWBasePresenter, this.mAppManagerProvider.get());
        injectMRepositoryManager(hLWBasePresenter, this.mRepositoryManagerProvider.get());
    }

    public static <M extends IModel, V extends IView> void injectMErrorHandler(HLWBasePresenter<M, V> hLWBasePresenter, RxErrorHandler rxErrorHandler) {
        hLWBasePresenter.mErrorHandler = rxErrorHandler;
    }

    public static <M extends IModel, V extends IView> void injectMApplication(HLWBasePresenter<M, V> hLWBasePresenter, Application application) {
        hLWBasePresenter.mApplication = application;
    }

    public static <M extends IModel, V extends IView> void injectMImageLoader(HLWBasePresenter<M, V> hLWBasePresenter, ImageLoader imageLoader) {
        hLWBasePresenter.mImageLoader = imageLoader;
    }

    public static <M extends IModel, V extends IView> void injectMAppManager(HLWBasePresenter<M, V> hLWBasePresenter, AppManager appManager) {
        hLWBasePresenter.mAppManager = appManager;
    }

    public static <M extends IModel, V extends IView> void injectMRepositoryManager(HLWBasePresenter<M, V> hLWBasePresenter, IRepositoryManager iRepositoryManager) {
        hLWBasePresenter.mRepositoryManager = iRepositoryManager;
    }
}
