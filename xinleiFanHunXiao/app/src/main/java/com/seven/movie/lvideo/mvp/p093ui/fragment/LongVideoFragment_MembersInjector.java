package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LongVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LongVideoFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class LongVideoFragment_MembersInjector implements MembersInjector<LongVideoFragment> {
    private final Provider<LongVideoPresenter> mPresenterProvider;

    public LongVideoFragment_MembersInjector(Provider<LongVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LongVideoFragment> create(Provider<LongVideoPresenter> provider) {
        return new LongVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(LongVideoFragment longVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(longVideoFragment, this.mPresenterProvider.get());
    }
}
