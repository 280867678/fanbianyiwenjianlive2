package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SVideoSingleClassifyListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoSingleClassifyListFragment_MembersInjector */
/* loaded from: classes5.dex */
public final class SVideoSingleClassifyListFragment_MembersInjector implements MembersInjector<SVideoSingleClassifyListFragment> {
    private final Provider<SVideoSingleClassifyListPresenter> mPresenterProvider;

    public SVideoSingleClassifyListFragment_MembersInjector(Provider<SVideoSingleClassifyListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVideoSingleClassifyListFragment> create(Provider<SVideoSingleClassifyListPresenter> provider) {
        return new SVideoSingleClassifyListFragment_MembersInjector(provider);
    }

    public void injectMembers(SVideoSingleClassifyListFragment sVideoSingleClassifyListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoSingleClassifyListFragment, this.mPresenterProvider.get());
    }
}
