package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.GroupMoreFlowPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class GroupMoreFlowFragment_MembersInjector implements MembersInjector<GroupMoreFlowFragment> {
    private final Provider<GroupMoreFlowPresenter> mPresenterProvider;

    public GroupMoreFlowFragment_MembersInjector(Provider<GroupMoreFlowPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GroupMoreFlowFragment> create(Provider<GroupMoreFlowPresenter> provider) {
        return new GroupMoreFlowFragment_MembersInjector(provider);
    }

    public void injectMembers(GroupMoreFlowFragment groupMoreFlowFragment) {
        BaseFragment_MembersInjector.injectMPresenter(groupMoreFlowFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
