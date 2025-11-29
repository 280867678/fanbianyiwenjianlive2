package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.HotTopListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HotTopListFragment_MembersInjector implements MembersInjector<HotTopListFragment> {
    private final Provider<HotTopListPresenter> mPresenterProvider;

    public HotTopListFragment_MembersInjector(Provider<HotTopListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HotTopListFragment> create(Provider<HotTopListPresenter> provider) {
        return new HotTopListFragment_MembersInjector(provider);
    }

    public void injectMembers(HotTopListFragment hotTopListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hotTopListFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
