package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVHotRankPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVHotRankFragment_MembersInjector implements MembersInjector<LVHotRankFragment> {
    private final Provider<LVHotRankPresenter> mPresenterProvider;

    public LVHotRankFragment_MembersInjector(Provider<LVHotRankPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVHotRankFragment> create(Provider<LVHotRankPresenter> provider) {
        return new LVHotRankFragment_MembersInjector(provider);
    }

    public void injectMembers(LVHotRankFragment lVHotRankFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVHotRankFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
