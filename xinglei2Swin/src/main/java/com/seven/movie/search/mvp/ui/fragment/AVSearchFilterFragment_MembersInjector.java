package com.seven.movie.search.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.AVSearchFilterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class AVSearchFilterFragment_MembersInjector implements MembersInjector<AVSearchFilterFragment> {
    private final Provider<AVSearchFilterPresenter> mPresenterProvider;

    public AVSearchFilterFragment_MembersInjector(Provider<AVSearchFilterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AVSearchFilterFragment> create(Provider<AVSearchFilterPresenter> provider) {
        return new AVSearchFilterFragment_MembersInjector(provider);
    }

    public void injectMembers(AVSearchFilterFragment aVSearchFilterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(aVSearchFilterFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
