package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoCollectFragment_MembersInjector */
/* loaded from: classes4.dex */
public final class SVideoCollectFragment_MembersInjector implements MembersInjector<SVideoCollectFragment> {
    private final Provider<SVideoCollectPresenter> mPresenterProvider;

    public SVideoCollectFragment_MembersInjector(Provider<SVideoCollectPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVideoCollectFragment> create(Provider<SVideoCollectPresenter> provider) {
        return new SVideoCollectFragment_MembersInjector(provider);
    }

    public void injectMembers(SVideoCollectFragment sVideoCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoCollectFragment, this.mPresenterProvider.get());
    }
}
