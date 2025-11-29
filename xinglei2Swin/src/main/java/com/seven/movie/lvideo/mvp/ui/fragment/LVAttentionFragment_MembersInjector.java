package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVAttentionPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVAttentionFragment_MembersInjector implements MembersInjector<LVAttentionFragment> {
    private final Provider<LVAttentionPresenter> mPresenterProvider;

    public LVAttentionFragment_MembersInjector(Provider<LVAttentionPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVAttentionFragment> create(Provider<LVAttentionPresenter> provider) {
        return new LVAttentionFragment_MembersInjector(provider);
    }

    public void injectMembers(LVAttentionFragment lVAttentionFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVAttentionFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
