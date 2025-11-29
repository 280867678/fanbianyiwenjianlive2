package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.ColumnPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.ColumnFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class ColumnFragment_MembersInjector implements MembersInjector<ColumnFragment> {
    private final Provider<ColumnPresenter> mPresenterProvider;

    public ColumnFragment_MembersInjector(Provider<ColumnPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ColumnFragment> create(Provider<ColumnPresenter> provider) {
        return new ColumnFragment_MembersInjector(provider);
    }

    public void injectMembers(ColumnFragment columnFragment) {
        BaseFragment_MembersInjector.injectMPresenter(columnFragment, this.mPresenterProvider.get());
    }
}
