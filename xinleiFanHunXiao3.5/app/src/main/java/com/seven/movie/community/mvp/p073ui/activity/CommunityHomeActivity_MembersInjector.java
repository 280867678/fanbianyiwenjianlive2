package com.seven.movie.community.mvp.p073ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityHomePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityHomeActivity_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityHomeActivity_MembersInjector implements MembersInjector<CommunityHomeActivity> {
    private final Provider<CommunityHomePresenter> mPresenterProvider;

    public CommunityHomeActivity_MembersInjector(Provider<CommunityHomePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityHomeActivity> create(Provider<CommunityHomePresenter> provider) {
        return new CommunityHomeActivity_MembersInjector(provider);
    }

    public void injectMembers(CommunityHomeActivity communityHomeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityHomeActivity, this.mPresenterProvider.get());
    }
}
