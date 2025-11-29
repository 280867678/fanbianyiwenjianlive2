package com.seven.movie.player.mvp.p099ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment_MembersInjector */
/* loaded from: classes3.dex */
public final class HPlayerFragment_MembersInjector implements MembersInjector<HPlayerFragment> {
    private final Provider<HPlayerNewPresenter> mPresenterProvider;

    public HPlayerFragment_MembersInjector(Provider<HPlayerNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HPlayerFragment> create(Provider<HPlayerNewPresenter> provider) {
        return new HPlayerFragment_MembersInjector(provider);
    }

    public void injectMembers(HPlayerFragment hPlayerFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hPlayerFragment, this.mPresenterProvider.get());
    }
}
