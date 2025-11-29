package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityTagDetailActivity_MembersInjector implements MembersInjector<CommunityTagDetailActivity> {
    private final Provider<CommunityTagDetailPresenter> mPresenterProvider;

    public CommunityTagDetailActivity_MembersInjector(Provider<CommunityTagDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityTagDetailActivity> create(Provider<CommunityTagDetailPresenter> provider) {
        return new CommunityTagDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(CommunityTagDetailActivity communityTagDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityTagDetailActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
