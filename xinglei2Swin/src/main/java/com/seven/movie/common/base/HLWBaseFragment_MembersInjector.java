package com.seven.movie.common.base;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HLWBaseFragment_MembersInjector<P extends IPresenter> implements MembersInjector<HLWBaseFragment<P>> {
    private final Provider<P> mPresenterProvider;

    public HLWBaseFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPresenter> MembersInjector<HLWBaseFragment<P>> create(Provider<P> provider) {
        return new HLWBaseFragment_MembersInjector(provider);
    }

    public void injectMembers(HLWBaseFragment<P> hLWBaseFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hLWBaseFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
