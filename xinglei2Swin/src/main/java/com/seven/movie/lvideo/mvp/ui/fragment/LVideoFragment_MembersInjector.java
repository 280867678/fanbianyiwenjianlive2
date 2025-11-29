package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVideoFragment_MembersInjector implements MembersInjector<LVideoFragment> {
    private final Provider<LVideoPresenter> mPresenterProvider;

    public LVideoFragment_MembersInjector(Provider<LVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVideoFragment> create(Provider<LVideoPresenter> provider) {
        return new LVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(LVideoFragment lVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVideoFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
