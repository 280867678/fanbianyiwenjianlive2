package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.InvestRecordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class InvestRecordActivity_MembersInjector implements MembersInjector<InvestRecordActivity> {
    private final Provider<InvestRecordPresenter> mPresenterProvider;

    public InvestRecordActivity_MembersInjector(Provider<InvestRecordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<InvestRecordActivity> create(Provider<InvestRecordPresenter> provider) {
        return new InvestRecordActivity_MembersInjector(provider);
    }

    public void injectMembers(InvestRecordActivity investRecordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(investRecordActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
