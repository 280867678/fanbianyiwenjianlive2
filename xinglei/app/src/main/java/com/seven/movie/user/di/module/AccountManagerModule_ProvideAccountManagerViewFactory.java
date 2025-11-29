package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.AccountManagerContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes6.dex */
public final class AccountManagerModule_ProvideAccountManagerViewFactory implements Factory<AccountManagerContract.View> {
    private final AccountManagerModule module;

    public AccountManagerModule_ProvideAccountManagerViewFactory(AccountManagerModule accountManagerModule) {
        this.module = accountManagerModule;
    }

    @Override // javax.inject.Provider
    public AccountManagerContract.View get() {
        return provideInstance(this.module);
    }

    public static AccountManagerContract.View provideInstance(AccountManagerModule accountManagerModule) {
        return proxyProvideAccountManagerView(accountManagerModule);
    }

    public static AccountManagerModule_ProvideAccountManagerViewFactory create(AccountManagerModule accountManagerModule) {
        return new AccountManagerModule_ProvideAccountManagerViewFactory(accountManagerModule);
    }

    public static AccountManagerContract.View proxyProvideAccountManagerView(AccountManagerModule accountManagerModule) {
        return (AccountManagerContract.View) Preconditions.checkNotNull(accountManagerModule.provideAccountManagerView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
