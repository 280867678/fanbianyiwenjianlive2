package com.seven.movie.search.mvp.p101ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.search.mvp.presenter.AVSearchFilterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.AVSearchFilterFragment_MembersInjector */
/* loaded from: classes3.dex */
public final class AVSearchFilterFragment_MembersInjector implements MembersInjector<AVSearchFilterFragment> {
    private final Provider<AVSearchFilterPresenter> mPresenterProvider;

    public AVSearchFilterFragment_MembersInjector(Provider<AVSearchFilterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AVSearchFilterFragment> create(Provider<AVSearchFilterPresenter> provider) {
        return new AVSearchFilterFragment_MembersInjector(provider);
    }

    public void injectMembers(AVSearchFilterFragment aVSearchFilterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(aVSearchFilterFragment, this.mPresenterProvider.get());
    }
}
