package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.AccountManagerListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class AccountManagerListActivity_MembersInjector implements MembersInjector<AccountManagerListActivity> {
    private final Provider<AccountManagerListPresenter> mPresenterProvider;

    public AccountManagerListActivity_MembersInjector(Provider<AccountManagerListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AccountManagerListActivity> create(Provider<AccountManagerListPresenter> provider) {
        return new AccountManagerListActivity_MembersInjector(provider);
    }

    public void injectMembers(AccountManagerListActivity accountManagerListActivity) {
        BaseActivity_MembersInjector.injectMPresenter(accountManagerListActivity, this.mPresenterProvider.get());
    }
}
