package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.AccountManagerListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.AccountManagerListModule_ProvideAccountManagerListViewFactory */
/* loaded from: classes6.dex */
public final class AccountManagerListModule_ProvideAccountManagerListViewFactory implements Factory<AccountManagerListContract.View> {
    private final AccountManagerListModule module;

    public AccountManagerListModule_ProvideAccountManagerListViewFactory(AccountManagerListModule accountManagerListModule) {
        this.module = accountManagerListModule;
    }

    @Override // javax.inject.Provider
    public AccountManagerListContract.View get() {
        return provideInstance(this.module);
    }

    public static AccountManagerListContract.View provideInstance(AccountManagerListModule accountManagerListModule) {
        return proxyProvideAccountManagerListView(accountManagerListModule);
    }

    public static AccountManagerListModule_ProvideAccountManagerListViewFactory create(AccountManagerListModule accountManagerListModule) {
        return new AccountManagerListModule_ProvideAccountManagerListViewFactory(accountManagerListModule);
    }

    public static AccountManagerListContract.View proxyProvideAccountManagerListView(AccountManagerListModule accountManagerListModule) {
        return (AccountManagerListContract.View) Preconditions.checkNotNull(accountManagerListModule.provideAccountManagerListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
