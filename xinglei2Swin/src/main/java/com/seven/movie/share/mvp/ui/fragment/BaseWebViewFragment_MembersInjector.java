package com.seven.movie.share.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class BaseWebViewFragment_MembersInjector<P extends IPresenter> implements MembersInjector<BaseWebViewFragment<P>> {
    private final Provider<P> mPresenterProvider;

    public BaseWebViewFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPresenter> MembersInjector<BaseWebViewFragment<P>> create(Provider<P> provider) {
        return new BaseWebViewFragment_MembersInjector(provider);
    }

    public void injectMembers(BaseWebViewFragment<P> baseWebViewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(baseWebViewFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
