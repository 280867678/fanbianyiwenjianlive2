package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.HistoryPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.HistoryFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class HistoryFragment_MembersInjector implements MembersInjector<HistoryFragment> {
    private final Provider<HistoryPresenter> mPresenterProvider;

    public HistoryFragment_MembersInjector(Provider<HistoryPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HistoryFragment> create(Provider<HistoryPresenter> provider) {
        return new HistoryFragment_MembersInjector(provider);
    }

    public void injectMembers(HistoryFragment historyFragment) {
        BaseFragment_MembersInjector.injectMPresenter(historyFragment, this.mPresenterProvider.get());
    }
}
