package com.seven.movie.pay.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.IncomeRecordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class IncomeRecordFragment_MembersInjector implements MembersInjector<IncomeRecordFragment> {
    private final Provider<IncomeRecordPresenter> mPresenterProvider;

    public IncomeRecordFragment_MembersInjector(Provider<IncomeRecordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<IncomeRecordFragment> create(Provider<IncomeRecordPresenter> provider) {
        return new IncomeRecordFragment_MembersInjector(provider);
    }

    public void injectMembers(IncomeRecordFragment incomeRecordFragment) {
        BaseFragment_MembersInjector.injectMPresenter(incomeRecordFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
