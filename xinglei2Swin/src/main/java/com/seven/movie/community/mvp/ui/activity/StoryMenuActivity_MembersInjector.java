package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.StoryMenuPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class StoryMenuActivity_MembersInjector implements MembersInjector<StoryMenuActivity> {
    private final Provider<StoryMenuPresenter> mPresenterProvider;

    public StoryMenuActivity_MembersInjector(Provider<StoryMenuPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<StoryMenuActivity> create(Provider<StoryMenuPresenter> provider) {
        return new StoryMenuActivity_MembersInjector(provider);
    }

    public void injectMembers(StoryMenuActivity storyMenuActivity) {
        BaseActivity_MembersInjector.injectMPresenter(storyMenuActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
