package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LVideoInfoListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoInfoListFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class LVideoInfoListFragment_MembersInjector implements MembersInjector<LVideoInfoListFragment> {
    private final Provider<LVideoInfoListPresenter> mPresenterProvider;

    public LVideoInfoListFragment_MembersInjector(Provider<LVideoInfoListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVideoInfoListFragment> create(Provider<LVideoInfoListPresenter> provider) {
        return new LVideoInfoListFragment_MembersInjector(provider);
    }

    public void injectMembers(LVideoInfoListFragment lVideoInfoListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVideoInfoListFragment, this.mPresenterProvider.get());
    }
}
