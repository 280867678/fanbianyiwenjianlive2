package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.PostCommunityPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PostCommunityActivity_MembersInjector implements MembersInjector<PostCommunityActivity> {
    private final Provider<PostCommunityPresenter> mPresenterProvider;

    public PostCommunityActivity_MembersInjector(Provider<PostCommunityPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PostCommunityActivity> create(Provider<PostCommunityPresenter> provider) {
        return new PostCommunityActivity_MembersInjector(provider);
    }

    public void injectMembers(PostCommunityActivity postCommunityActivity) {
        BaseActivity_MembersInjector.injectMPresenter(postCommunityActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
