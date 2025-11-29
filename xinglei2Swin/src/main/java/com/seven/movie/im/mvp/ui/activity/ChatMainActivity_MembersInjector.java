package com.seven.movie.im.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.im.mvp.presenter.ChatMainPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ChatMainActivity_MembersInjector implements MembersInjector<ChatMainActivity> {
    private final Provider<ChatMainPresenter> mPresenterProvider;

    public ChatMainActivity_MembersInjector(Provider<ChatMainPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ChatMainActivity> create(Provider<ChatMainPresenter> provider) {
        return new ChatMainActivity_MembersInjector(provider);
    }

    public void injectMembers(ChatMainActivity chatMainActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chatMainActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
