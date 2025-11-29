package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.UpLongVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.UpLongVideoFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class UpLongVideoFragment_MembersInjector implements MembersInjector<UpLongVideoFragment> {
    private final Provider<UpLongVideoPresenter> mPresenterProvider;

    public UpLongVideoFragment_MembersInjector(Provider<UpLongVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UpLongVideoFragment> create(Provider<UpLongVideoPresenter> provider) {
        return new UpLongVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(UpLongVideoFragment upLongVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(upLongVideoFragment, this.mPresenterProvider.get());
    }
}
