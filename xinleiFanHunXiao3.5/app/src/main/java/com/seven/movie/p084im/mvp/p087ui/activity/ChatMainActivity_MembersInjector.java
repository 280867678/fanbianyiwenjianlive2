package com.seven.movie.p084im.mvp.p087ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.p084im.mvp.presenter.ChatMainPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.im.mvp.ui.activity.ChatMainActivity_MembersInjector */
/* loaded from: classes13.dex */
public final class ChatMainActivity_MembersInjector implements MembersInjector<ChatMainActivity> {
    private final Provider<ChatMainPresenter> mPresenterProvider;

    public ChatMainActivity_MembersInjector(Provider<ChatMainPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ChatMainActivity> create(Provider<ChatMainPresenter> provider) {
        return new ChatMainActivity_MembersInjector(provider);
    }

    public void injectMembers(ChatMainActivity chatMainActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chatMainActivity, this.mPresenterProvider.get());
    }
}
