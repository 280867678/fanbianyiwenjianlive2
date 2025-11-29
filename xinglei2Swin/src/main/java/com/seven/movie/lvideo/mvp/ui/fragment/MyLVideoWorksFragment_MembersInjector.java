package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.MyLVideoWorksPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MyLVideoWorksFragment_MembersInjector implements MembersInjector<MyLVideoWorksFragment> {
    private final Provider<MyLVideoWorksPresenter> mPresenterProvider;

    public MyLVideoWorksFragment_MembersInjector(Provider<MyLVideoWorksPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyLVideoWorksFragment> create(Provider<MyLVideoWorksPresenter> provider) {
        return new MyLVideoWorksFragment_MembersInjector(provider);
    }

    public void injectMembers(MyLVideoWorksFragment myLVideoWorksFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myLVideoWorksFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
