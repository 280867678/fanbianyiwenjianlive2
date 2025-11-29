package com.seven.movie.community.mvp.p073ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.PostCommunityPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity_MembersInjector */
/* loaded from: classes11.dex */
public final class PostCommunityActivity_MembersInjector implements MembersInjector<PostCommunityActivity> {
    private final Provider<PostCommunityPresenter> mPresenterProvider;

    public PostCommunityActivity_MembersInjector(Provider<PostCommunityPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PostCommunityActivity> create(Provider<PostCommunityPresenter> provider) {
        return new PostCommunityActivity_MembersInjector(provider);
    }

    public void injectMembers(PostCommunityActivity postCommunityActivity) {
        BaseActivity_MembersInjector.injectMPresenter(postCommunityActivity, this.mPresenterProvider.get());
    }
}
