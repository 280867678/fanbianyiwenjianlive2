package com.seven.movie.common.base;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.common.mvp.IPagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HLWBasePageFragment_MembersInjector<P extends IPagePresenter> implements MembersInjector<HLWBasePageFragment<P>> {
    private final Provider<P> mPresenterProvider;

    public HLWBasePageFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPagePresenter> MembersInjector<HLWBasePageFragment<P>> create(Provider<P> provider) {
        return new HLWBasePageFragment_MembersInjector(provider);
    }

    public void injectMembers(HLWBasePageFragment<P> hLWBasePageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hLWBasePageFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
