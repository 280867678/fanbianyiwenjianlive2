package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityHomePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityHomeActivity_MembersInjector implements MembersInjector<CommunityHomeActivity> {
    private final Provider<CommunityHomePresenter> mPresenterProvider;

    public CommunityHomeActivity_MembersInjector(Provider<CommunityHomePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityHomeActivity> create(Provider<CommunityHomePresenter> provider) {
        return new CommunityHomeActivity_MembersInjector(provider);
    }

    public void injectMembers(CommunityHomeActivity communityHomeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityHomeActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
