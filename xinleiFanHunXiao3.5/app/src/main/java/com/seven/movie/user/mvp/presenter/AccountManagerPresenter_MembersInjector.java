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
public final class AccountManagerPresenter_MembersInjector implements MembersInjector<AccountManagerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public AccountManagerPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<AccountManagerPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new AccountManagerPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(AccountManagerPresenter accountManagerPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(accountManagerPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(accountManagerPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(accountManagerPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(accountManagerPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(accountManagerPresenter, this.mRepositoryManagerProvider.get());
        injectMErrorHandler(accountManagerPresenter, this.mErrorHandlerProvider.get());
        injectMApplication(accountManagerPresenter, this.mApplicationProvider.get());
        injectMImageLoader(accountManagerPresenter, this.mImageLoaderProvider.get());
        injectMAppManager(accountManagerPresenter, this.mAppManagerProvider.get());
    }

    public static void injectMErrorHandler(AccountManagerPresenter accountManagerPresenter, RxErrorHandler rxErrorHandler) {
        accountManagerPresenter.mErrorHandler = rxErrorHandler;
    }

    public static void injectMApplication(AccountManagerPresenter accountManagerPresenter, Application application) {
        accountManagerPresenter.mApplication = application;
    }

    public static void injectMImageLoader(AccountManagerPresenter accountManagerPresenter, ImageLoader imageLoader) {
        accountManagerPresenter.mImageLoader = imageLoader;
    }

    public static void injectMAppManager(AccountManagerPresenter accountManagerPresenter, AppManager appManager) {
        accountManagerPresenter.mAppManager = appManager;
    }
}
