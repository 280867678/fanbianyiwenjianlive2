package com.seven.movie.actress.mvp.p059ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.MostPlayFragment_MembersInjector */
/* loaded from: classes8.dex */
public final class MostPlayFragment_MembersInjector implements MembersInjector<MostPlayFragment> {
    private final Provider<MostPlayPresenter> mPresenterProvider;

    public MostPlayFragment_MembersInjector(Provider<MostPlayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MostPlayFragment> create(Provider<MostPlayPresenter> provider) {
        return new MostPlayFragment_MembersInjector(provider);
    }

    public void injectMembers(MostPlayFragment mostPlayFragment) {
        BaseFragment_MembersInjector.injectMPresenter(mostPlayFragment, this.mPresenterProvider.get());
    }
}
