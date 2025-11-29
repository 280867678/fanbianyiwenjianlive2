package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class NewerHomeFragment_MembersInjector implements MembersInjector<NewerHomeFragment> {
    private final Provider<NewerHomePresenter> mPresenterProvider;

    public NewerHomeFragment_MembersInjector(Provider<NewerHomePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<NewerHomeFragment> create(Provider<NewerHomePresenter> provider) {
        return new NewerHomeFragment_MembersInjector(provider);
    }

    public void injectMembers(NewerHomeFragment newerHomeFragment) {
        BaseFragment_MembersInjector.injectMPresenter(newerHomeFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
