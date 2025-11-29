package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.AccountManagerContract;
import com.seven.movie.user.mvp.model.AccountManagerModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.AccountManagerModule_ProvideAccountManagerModelFactory */
/* loaded from: classes6.dex */
public final class AccountManagerModule_ProvideAccountManagerModelFactory implements Factory<AccountManagerContract.Model> {
    private final Provider<AccountManagerModel> modelProvider;
    private final AccountManagerModule module;

    public AccountManagerModule_ProvideAccountManagerModelFactory(AccountManagerModule accountManagerModule, Provider<AccountManagerModel> provider) {
        this.module = accountManagerModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public AccountManagerContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static AccountManagerContract.Model provideInstance(AccountManagerModule accountManagerModule, Provider<AccountManagerModel> provider) {
        return proxyProvideAccountManagerModel(accountManagerModule, provider.get());
    }

    public static AccountManagerModule_ProvideAccountManagerModelFactory create(AccountManagerModule accountManagerModule, Provider<AccountManagerModel> provider) {
        return new AccountManagerModule_ProvideAccountManagerModelFactory(accountManagerModule, provider);
    }

    public static AccountManagerContract.Model proxyProvideAccountManagerModel(AccountManagerModule accountManagerModule, AccountManagerModel accountManagerModel) {
        return (AccountManagerContract.Model) Preconditions.checkNotNull(accountManagerModule.provideAccountManagerModel(accountManagerModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
