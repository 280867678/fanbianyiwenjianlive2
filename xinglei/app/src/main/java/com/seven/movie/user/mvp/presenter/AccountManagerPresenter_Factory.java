package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.AccountManagerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class AccountManagerPresenter_Factory implements Factory<AccountManagerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AccountManagerContract.Model> modelProvider;
    private final Provider<AccountManagerContract.View> rootViewProvider;

    public AccountManagerPresenter_Factory(Provider<AccountManagerContract.Model> provider, Provider<AccountManagerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public AccountManagerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AccountManagerPresenter provideInstance(Provider<AccountManagerContract.Model> provider, Provider<AccountManagerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        AccountManagerPresenter accountManagerPresenter = new AccountManagerPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(accountManagerPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(accountManagerPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(accountManagerPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(accountManagerPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(accountManagerPresenter, provider7.get());
        AccountManagerPresenter_MembersInjector.injectMErrorHandler(accountManagerPresenter, provider3.get());
        AccountManagerPresenter_MembersInjector.injectMApplication(accountManagerPresenter, provider4.get());
        AccountManagerPresenter_MembersInjector.injectMImageLoader(accountManagerPresenter, provider5.get());
        AccountManagerPresenter_MembersInjector.injectMAppManager(accountManagerPresenter, provider6.get());
        return accountManagerPresenter;
    }

    public static AccountManagerPresenter_Factory create(Provider<AccountManagerContract.Model> provider, Provider<AccountManagerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AccountManagerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AccountManagerPresenter newAccountManagerPresenter(AccountManagerContract.Model model, AccountManagerContract.View view) {
        return new AccountManagerPresenter(model, view);
    }
}
