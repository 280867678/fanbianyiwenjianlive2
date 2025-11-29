package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityDetailActivity_MembersInjector implements MembersInjector<CommunityDetailActivity> {
    private final Provider<CommunityDetailPresenter> mPresenterProvider;

    public CommunityDetailActivity_MembersInjector(Provider<CommunityDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityDetailActivity> create(Provider<CommunityDetailPresenter> provider) {
        return new CommunityDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(CommunityDetailActivity communityDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityDetailActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
