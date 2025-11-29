package com.seven.movie.player.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class BasePlayerFragment_MembersInjector<P extends IPresenter> implements MembersInjector<BasePlayerFragment<P>> {
    private final Provider<P> mPresenterProvider;

    public BasePlayerFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPresenter> MembersInjector<BasePlayerFragment<P>> create(Provider<P> provider) {
        return new BasePlayerFragment_MembersInjector(provider);
    }

    public void injectMembers(BasePlayerFragment<P> basePlayerFragment) {
        BaseFragment_MembersInjector.injectMPresenter(basePlayerFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
