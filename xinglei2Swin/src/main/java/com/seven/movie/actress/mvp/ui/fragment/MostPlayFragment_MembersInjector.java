package com.seven.movie.actress.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MostPlayFragment_MembersInjector implements MembersInjector<MostPlayFragment> {
    private final Provider<MostPlayPresenter> mPresenterProvider;

    public MostPlayFragment_MembersInjector(Provider<MostPlayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MostPlayFragment> create(Provider<MostPlayPresenter> provider) {
        return new MostPlayFragment_MembersInjector(provider);
    }

    public void injectMembers(MostPlayFragment mostPlayFragment) {
        BaseFragment_MembersInjector.injectMPresenter(mostPlayFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
