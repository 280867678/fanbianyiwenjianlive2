package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.AccountManagerListContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class AccountManagerListPresenter_Factory implements Factory<AccountManagerListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AccountManagerListContract.Model> modelProvider;
    private final Provider<AccountManagerListContract.View> rootViewProvider;

    public AccountManagerListPresenter_Factory(Provider<AccountManagerListContract.Model> provider, Provider<AccountManagerListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public AccountManagerListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AccountManagerListPresenter provideInstance(Provider<AccountManagerListContract.Model> provider, Provider<AccountManagerListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        AccountManagerListPresenter accountManagerListPresenter = new AccountManagerListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(accountManagerListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(accountManagerListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(accountManagerListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(accountManagerListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(accountManagerListPresenter, provider7.get());
        AccountManagerListPresenter_MembersInjector.injectMErrorHandler(accountManagerListPresenter, provider3.get());
        AccountManagerListPresenter_MembersInjector.injectMApplication(accountManagerListPresenter, provider4.get());
        AccountManagerListPresenter_MembersInjector.injectMImageLoader(accountManagerListPresenter, provider5.get());
        AccountManagerListPresenter_MembersInjector.injectMAppManager(accountManagerListPresenter, provider6.get());
        return accountManagerListPresenter;
    }

    public static AccountManagerListPresenter_Factory create(Provider<AccountManagerListContract.Model> provider, Provider<AccountManagerListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AccountManagerListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AccountManagerListPresenter newAccountManagerListPresenter(AccountManagerListContract.Model model, AccountManagerListContract.View view) {
        return new AccountManagerListPresenter(model, view);
    }
}
