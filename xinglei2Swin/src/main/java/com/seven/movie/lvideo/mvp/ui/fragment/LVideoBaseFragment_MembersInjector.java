package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVideoBaseFragment_MembersInjector<P extends BaseLVideoPresenter> implements MembersInjector<LVideoBaseFragment<P>> {
    private final Provider<P> mPresenterProvider;

    public LVideoBaseFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends BaseLVideoPresenter> MembersInjector<LVideoBaseFragment<P>> create(Provider<P> provider) {
        return new LVideoBaseFragment_MembersInjector(provider);
    }

    public void injectMembers(LVideoBaseFragment<P> lVideoBaseFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVideoBaseFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
