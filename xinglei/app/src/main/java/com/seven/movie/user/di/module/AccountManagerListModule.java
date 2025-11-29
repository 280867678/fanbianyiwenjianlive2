package com.seven.movie.user.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.AccountManagerListContract;
import com.seven.movie.user.mvp.model.AccountManagerListModel;
import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes5.dex */
public class AccountManagerListModule {
    private AccountManagerListContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public AccountManagerListContract.Model provideAccountManagerListModel(AccountManagerListModel accountManagerListModel) {
        return accountManagerListModel;
    }

    public AccountManagerListModule(AccountManagerListContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public AccountManagerListContract.View provideAccountManagerListView() {
        return this.view;
    }
}
