package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.AccountManagerListContract;
import com.seven.movie.user.mvp.model.AccountManagerListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.AccountManagerListModule_ProvideAccountManagerListModelFactory */
/* loaded from: classes6.dex */
public final class AccountManagerListModule_ProvideAccountManagerListModelFactory implements Factory<AccountManagerListContract.Model> {
    private final Provider<AccountManagerListModel> modelProvider;
    private final AccountManagerListModule module;

    public AccountManagerListModule_ProvideAccountManagerListModelFactory(AccountManagerListModule accountManagerListModule, Provider<AccountManagerListModel> provider) {
        this.module = accountManagerListModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public AccountManagerListContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static AccountManagerListContract.Model provideInstance(AccountManagerListModule accountManagerListModule, Provider<AccountManagerListModel> provider) {
        return proxyProvideAccountManagerListModel(accountManagerListModule, provider.get());
    }

    public static AccountManagerListModule_ProvideAccountManagerListModelFactory create(AccountManagerListModule accountManagerListModule, Provider<AccountManagerListModel> provider) {
        return new AccountManagerListModule_ProvideAccountManagerListModelFactory(accountManagerListModule, provider);
    }

    public static AccountManagerListContract.Model proxyProvideAccountManagerListModel(AccountManagerListModule accountManagerListModule, AccountManagerListModel accountManagerListModel) {
        return (AccountManagerListContract.Model) Preconditions.checkNotNull(accountManagerListModule.provideAccountManagerListModel(accountManagerListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
