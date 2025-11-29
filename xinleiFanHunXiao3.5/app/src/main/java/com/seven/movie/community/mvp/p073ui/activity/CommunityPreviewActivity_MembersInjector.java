package com.seven.movie.community.mvp.p073ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityPreviewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityPreviewActivity_MembersInjector implements MembersInjector<CommunityPreviewActivity> {
    private final Provider<CommunityPreviewPresenter> mPresenterProvider;

    public CommunityPreviewActivity_MembersInjector(Provider<CommunityPreviewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityPreviewActivity> create(Provider<CommunityPreviewPresenter> provider) {
        return new CommunityPreviewActivity_MembersInjector(provider);
    }

    public void injectMembers(CommunityPreviewActivity communityPreviewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityPreviewActivity, this.mPresenterProvider.get());
    }
}
