package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LVideoSingleVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoSingleVideoFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class LVideoSingleVideoFragment_MembersInjector implements MembersInjector<LVideoSingleVideoFragment> {
    private final Provider<LVideoSingleVideoPresenter> mPresenterProvider;

    public LVideoSingleVideoFragment_MembersInjector(Provider<LVideoSingleVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVideoSingleVideoFragment> create(Provider<LVideoSingleVideoPresenter> provider) {
        return new LVideoSingleVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(LVideoSingleVideoFragment lVideoSingleVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVideoSingleVideoFragment, this.mPresenterProvider.get());
    }
}
