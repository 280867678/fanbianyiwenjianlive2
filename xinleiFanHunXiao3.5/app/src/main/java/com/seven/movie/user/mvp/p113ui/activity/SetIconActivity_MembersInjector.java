package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.SetIconPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.SetIconActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class SetIconActivity_MembersInjector implements MembersInjector<SetIconActivity> {
    private final Provider<SetIconPresenter> mPresenterProvider;

    public SetIconActivity_MembersInjector(Provider<SetIconPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SetIconActivity> create(Provider<SetIconPresenter> provider) {
        return new SetIconActivity_MembersInjector(provider);
    }

    public void injectMembers(SetIconActivity setIconActivity) {
        BaseActivity_MembersInjector.injectMPresenter(setIconActivity, this.mPresenterProvider.get());
    }
}
