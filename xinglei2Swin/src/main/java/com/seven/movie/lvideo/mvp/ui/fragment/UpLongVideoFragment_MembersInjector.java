package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.UpLongVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UpLongVideoFragment_MembersInjector implements MembersInjector<UpLongVideoFragment> {
    private final Provider<UpLongVideoPresenter> mPresenterProvider;

    public UpLongVideoFragment_MembersInjector(Provider<UpLongVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UpLongVideoFragment> create(Provider<UpLongVideoPresenter> provider) {
        return new UpLongVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(UpLongVideoFragment upLongVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(upLongVideoFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
