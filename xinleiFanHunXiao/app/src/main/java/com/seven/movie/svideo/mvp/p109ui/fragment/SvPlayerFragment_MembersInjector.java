package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SvPlayerPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SvPlayerFragment_MembersInjector */
/* loaded from: classes5.dex */
public final class SvPlayerFragment_MembersInjector implements MembersInjector<SvPlayerFragment> {
    private final Provider<SvPlayerPresenter> mPresenterProvider;

    public SvPlayerFragment_MembersInjector(Provider<SvPlayerPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SvPlayerFragment> create(Provider<SvPlayerPresenter> provider) {
        return new SvPlayerFragment_MembersInjector(provider);
    }

    public void injectMembers(SvPlayerFragment svPlayerFragment) {
        BaseFragment_MembersInjector.injectMPresenter(svPlayerFragment, this.mPresenterProvider.get());
    }
}
