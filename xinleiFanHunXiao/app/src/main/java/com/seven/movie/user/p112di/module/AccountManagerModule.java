package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.AccountManagerContract;
import com.seven.movie.user.mvp.model.AccountManagerModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.AccountManagerModule */
/* loaded from: classes5.dex */
public class AccountManagerModule {
    private AccountManagerContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public AccountManagerContract.Model provideAccountManagerModel(AccountManagerModel accountManagerModel) {
        return accountManagerModel;
    }

    public AccountManagerModule(AccountManagerContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public AccountManagerContract.View provideAccountManagerView() {
        return this.view;
    }
}
