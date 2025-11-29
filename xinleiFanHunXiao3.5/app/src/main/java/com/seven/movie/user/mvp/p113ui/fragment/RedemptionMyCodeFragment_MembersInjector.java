package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.RedemptionMyCodePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.RedemptionMyCodeFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class RedemptionMyCodeFragment_MembersInjector implements MembersInjector<RedemptionMyCodeFragment> {
    private final Provider<RedemptionMyCodePresenter> mPresenterProvider;

    public RedemptionMyCodeFragment_MembersInjector(Provider<RedemptionMyCodePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<RedemptionMyCodeFragment> create(Provider<RedemptionMyCodePresenter> provider) {
        return new RedemptionMyCodeFragment_MembersInjector(provider);
    }

    public void injectMembers(RedemptionMyCodeFragment redemptionMyCodeFragment) {
        BaseFragment_MembersInjector.injectMPresenter(redemptionMyCodeFragment, this.mPresenterProvider.get());
    }
}
