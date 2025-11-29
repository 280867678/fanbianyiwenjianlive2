package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class NewerHomeFragment_MembersInjector implements MembersInjector<NewerHomeFragment> {
    private final Provider<NewerHomePresenter> mPresenterProvider;

    public NewerHomeFragment_MembersInjector(Provider<NewerHomePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<NewerHomeFragment> create(Provider<NewerHomePresenter> provider) {
        return new NewerHomeFragment_MembersInjector(provider);
    }

    public void injectMembers(NewerHomeFragment newerHomeFragment) {
        BaseFragment_MembersInjector.injectMPresenter(newerHomeFragment, this.mPresenterProvider.get());
    }
}
