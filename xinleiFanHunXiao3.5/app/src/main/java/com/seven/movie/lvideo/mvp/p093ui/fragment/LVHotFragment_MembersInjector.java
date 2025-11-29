package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LVHotPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class LVHotFragment_MembersInjector implements MembersInjector<LVHotFragment> {
    private final Provider<LVHotPresenter> mPresenterProvider;

    public LVHotFragment_MembersInjector(Provider<LVHotPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVHotFragment> create(Provider<LVHotPresenter> provider) {
        return new LVHotFragment_MembersInjector(provider);
    }

    public void injectMembers(LVHotFragment lVHotFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVHotFragment, this.mPresenterProvider.get());
    }
}
