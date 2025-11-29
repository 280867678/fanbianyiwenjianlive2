package com.seven.movie.community.mvp.p073ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityTagDetailActivity_MembersInjector implements MembersInjector<CommunityTagDetailActivity> {
    private final Provider<CommunityTagDetailPresenter> mPresenterProvider;

    public CommunityTagDetailActivity_MembersInjector(Provider<CommunityTagDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityTagDetailActivity> create(Provider<CommunityTagDetailPresenter> provider) {
        return new CommunityTagDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(CommunityTagDetailActivity communityTagDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityTagDetailActivity, this.mPresenterProvider.get());
    }
}
