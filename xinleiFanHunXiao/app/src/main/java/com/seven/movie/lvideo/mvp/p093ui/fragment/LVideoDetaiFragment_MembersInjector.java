package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LVideoDetaiPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoDetaiFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class LVideoDetaiFragment_MembersInjector implements MembersInjector<LVideoDetaiFragment> {
    private final Provider<LVideoDetaiPresenter> mPresenterProvider;

    public LVideoDetaiFragment_MembersInjector(Provider<LVideoDetaiPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVideoDetaiFragment> create(Provider<LVideoDetaiPresenter> provider) {
        return new LVideoDetaiFragment_MembersInjector(provider);
    }

    public void injectMembers(LVideoDetaiFragment lVideoDetaiFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVideoDetaiFragment, this.mPresenterProvider.get());
    }
}
