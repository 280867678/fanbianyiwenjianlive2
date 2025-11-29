package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.GroupMoreFlowPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.GroupMoreFlowFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class GroupMoreFlowFragment_MembersInjector implements MembersInjector<GroupMoreFlowFragment> {
    private final Provider<GroupMoreFlowPresenter> mPresenterProvider;

    public GroupMoreFlowFragment_MembersInjector(Provider<GroupMoreFlowPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GroupMoreFlowFragment> create(Provider<GroupMoreFlowPresenter> provider) {
        return new GroupMoreFlowFragment_MembersInjector(provider);
    }

    public void injectMembers(GroupMoreFlowFragment groupMoreFlowFragment) {
        BaseFragment_MembersInjector.injectMPresenter(groupMoreFlowFragment, this.mPresenterProvider.get());
    }
}
