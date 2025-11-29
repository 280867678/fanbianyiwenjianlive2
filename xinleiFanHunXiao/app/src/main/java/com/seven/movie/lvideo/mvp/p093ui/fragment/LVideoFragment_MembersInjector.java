package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class LVideoFragment_MembersInjector implements MembersInjector<LVideoFragment> {
    private final Provider<LVideoPresenter> mPresenterProvider;

    public LVideoFragment_MembersInjector(Provider<LVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVideoFragment> create(Provider<LVideoPresenter> provider) {
        return new LVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(LVideoFragment lVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVideoFragment, this.mPresenterProvider.get());
    }
}
