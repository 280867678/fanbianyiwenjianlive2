package com.seven.movie.actress.mvp.p059ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.actress.mvp.presenter.ActressClassifyPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressClassifyFragment_MembersInjector */
/* loaded from: classes8.dex */
public final class ActressClassifyFragment_MembersInjector implements MembersInjector<ActressClassifyFragment> {
    private final Provider<ActressClassifyPresenter> mPresenterProvider;

    public ActressClassifyFragment_MembersInjector(Provider<ActressClassifyPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ActressClassifyFragment> create(Provider<ActressClassifyPresenter> provider) {
        return new ActressClassifyFragment_MembersInjector(provider);
    }

    public void injectMembers(ActressClassifyFragment actressClassifyFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressClassifyFragment, this.mPresenterProvider.get());
    }
}
