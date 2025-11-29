package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SVideoColumnPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoColumnFragment_MembersInjector */
/* loaded from: classes5.dex */
public final class SVideoColumnFragment_MembersInjector implements MembersInjector<SVideoColumnFragment> {
    private final Provider<SVideoColumnPresenter> mPresenterProvider;

    public SVideoColumnFragment_MembersInjector(Provider<SVideoColumnPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVideoColumnFragment> create(Provider<SVideoColumnPresenter> provider) {
        return new SVideoColumnFragment_MembersInjector(provider);
    }

    public void injectMembers(SVideoColumnFragment sVideoColumnFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoColumnFragment, this.mPresenterProvider.get());
    }
}
