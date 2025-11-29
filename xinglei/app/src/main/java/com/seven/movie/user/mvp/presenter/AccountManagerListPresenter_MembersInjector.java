package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class AccountManagerListPresenter_MembersInjector implements MembersInjector<AccountManagerListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public AccountManagerListPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<AccountManagerListPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new AccountManagerListPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(AccountManagerListPresenter accountManagerListPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(accountManagerListPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(accountManagerListPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(accountManagerListPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(accountManagerListPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(accountManagerListPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(accountManagerListPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(accountManagerListPresenter, this.mApplicationProvider.get());
        injectMImageLoader(accountManagerListPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(accountManagerListPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(AccountManagerListPresenter accountManagerListPresenter, RxErrorHandler rxErrorHandler) {
        accountManagerListPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(AccountManagerListPresenter accountManagerListPresenter, Application application) {
        accountManagerListPresenter.mApplication = application;
    }

    public static void injectMImageLoader(AccountManagerListPresenter accountManagerListPresenter, ImageLoader imageLoader) {
        accountManagerListPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(AccountManagerListPresenter accountManagerListPresenter, AppManager appManager) {
        accountManagerListPresenter.mAppManager = appManager;
    }
}
