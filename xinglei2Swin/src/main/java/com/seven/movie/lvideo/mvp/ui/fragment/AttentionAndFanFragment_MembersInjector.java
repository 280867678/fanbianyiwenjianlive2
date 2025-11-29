package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.AttentionAndFanPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class AttentionAndFanFragment_MembersInjector implements MembersInjector<AttentionAndFanFragment> {
    private final Provider<AttentionAndFanPresenter> mPresenterProvider;

    public AttentionAndFanFragment_MembersInjector(Provider<AttentionAndFanPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AttentionAndFanFragment> create(Provider<AttentionAndFanPresenter> provider) {
        return new AttentionAndFanFragment_MembersInjector(provider);
    }

    public void injectMembers(AttentionAndFanFragment attentionAndFanFragment) {
        BaseFragment_MembersInjector.injectMPresenter(attentionAndFanFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
