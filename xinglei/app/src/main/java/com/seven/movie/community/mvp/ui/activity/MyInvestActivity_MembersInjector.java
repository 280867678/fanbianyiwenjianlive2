package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.MyInvestPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class MyInvestActivity_MembersInjector implements MembersInjector<MyInvestActivity> {
    private final Provider<MyInvestPresenter> mPresenterProvider;

    public MyInvestActivity_MembersInjector(Provider<MyInvestPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyInvestActivity> create(Provider<MyInvestPresenter> provider) {
        return new MyInvestActivity_MembersInjector(provider);
    }

    public void injectMembers(MyInvestActivity myInvestActivity) {
        BaseActivity_MembersInjector.injectMPresenter(myInvestActivity, this.mPresenterProvider.get());
    }
}
