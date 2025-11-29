package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.AccountManagerPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AccountManagerActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class AccountManagerActivity_MembersInjector implements MembersInjector<AccountManagerActivity> {
    private final Provider<AccountManagerPresenter> mPresenterProvider;

    public AccountManagerActivity_MembersInjector(Provider<AccountManagerPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AccountManagerActivity> create(Provider<AccountManagerPresenter> provider) {
        return new AccountManagerActivity_MembersInjector(provider);
    }

    public void injectMembers(AccountManagerActivity accountManagerActivity) {
        BaseActivity_MembersInjector.injectMPresenter(accountManagerActivity, this.mPresenterProvider.get());
    }
}
