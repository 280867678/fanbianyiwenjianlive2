package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SVideoSearchResultNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchResultFragment_MembersInjector */
/* loaded from: classes4.dex */
public final class SVideoSearchResultFragment_MembersInjector implements MembersInjector<SVideoSearchResultFragment> {
    private final Provider<SVideoSearchResultNewPresenter> mPresenterProvider;

    public SVideoSearchResultFragment_MembersInjector(Provider<SVideoSearchResultNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVideoSearchResultFragment> create(Provider<SVideoSearchResultNewPresenter> provider) {
        return new SVideoSearchResultFragment_MembersInjector(provider);
    }

    public void injectMembers(SVideoSearchResultFragment sVideoSearchResultFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoSearchResultFragment, this.mPresenterProvider.get());
    }
}
