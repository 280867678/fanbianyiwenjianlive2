package com.seven.movie.agent.mvp.p063ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.agent.mvp.presenter.IncomeRecordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.IncomeRecordFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class IncomeRecordFragment_MembersInjector implements MembersInjector<IncomeRecordFragment> {
    private final Provider<IncomeRecordPresenter> mPresenterProvider;

    public IncomeRecordFragment_MembersInjector(Provider<IncomeRecordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<IncomeRecordFragment> create(Provider<IncomeRecordPresenter> provider) {
        return new IncomeRecordFragment_MembersInjector(provider);
    }

    public void injectMembers(IncomeRecordFragment incomeRecordFragment) {
        BaseFragment_MembersInjector.injectMPresenter(incomeRecordFragment, this.mPresenterProvider.get());
    }
}
