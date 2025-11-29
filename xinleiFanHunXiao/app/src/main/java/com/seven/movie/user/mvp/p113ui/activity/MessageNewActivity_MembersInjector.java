package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.MessageNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.MessageNewActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class MessageNewActivity_MembersInjector implements MembersInjector<MessageNewActivity> {
    private final Provider<MessageNewPresenter> mPresenterProvider;

    public MessageNewActivity_MembersInjector(Provider<MessageNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MessageNewActivity> create(Provider<MessageNewPresenter> provider) {
        return new MessageNewActivity_MembersInjector(provider);
    }

    public void injectMembers(MessageNewActivity messageNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(messageNewActivity, this.mPresenterProvider.get());
    }
}
