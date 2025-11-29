package com.seven.movie.community.mvp.p073ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityEditPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityEditFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityEditFragment_MembersInjector implements MembersInjector<CommunityEditFragment> {
    private final Provider<CommunityEditPresenter> mPresenterProvider;

    public CommunityEditFragment_MembersInjector(Provider<CommunityEditPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityEditFragment> create(Provider<CommunityEditPresenter> provider) {
        return new CommunityEditFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityEditFragment communityEditFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityEditFragment, this.mPresenterProvider.get());
    }
}
