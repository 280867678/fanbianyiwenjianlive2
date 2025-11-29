package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SVideoSearchFilterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment_MembersInjector */
/* loaded from: classes5.dex */
public final class SVideoSearchFilterFragment_MembersInjector implements MembersInjector<SVideoSearchFilterFragment> {
    private final Provider<SVideoSearchFilterPresenter> mPresenterProvider;

    public SVideoSearchFilterFragment_MembersInjector(Provider<SVideoSearchFilterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVideoSearchFilterFragment> create(Provider<SVideoSearchFilterPresenter> provider) {
        return new SVideoSearchFilterFragment_MembersInjector(provider);
    }

    public void injectMembers(SVideoSearchFilterFragment sVideoSearchFilterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoSearchFilterFragment, this.mPresenterProvider.get());
    }
}
