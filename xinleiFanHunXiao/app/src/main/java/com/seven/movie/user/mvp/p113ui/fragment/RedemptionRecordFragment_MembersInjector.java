package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.RedemptionRecordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.RedemptionRecordFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class RedemptionRecordFragment_MembersInjector implements MembersInjector<RedemptionRecordFragment> {
    private final Provider<RedemptionRecordPresenter> mPresenterProvider;

    public RedemptionRecordFragment_MembersInjector(Provider<RedemptionRecordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<RedemptionRecordFragment> create(Provider<RedemptionRecordPresenter> provider) {
        return new RedemptionRecordFragment_MembersInjector(provider);
    }

    public void injectMembers(RedemptionRecordFragment redemptionRecordFragment) {
        BaseFragment_MembersInjector.injectMPresenter(redemptionRecordFragment, this.mPresenterProvider.get());
    }
}
