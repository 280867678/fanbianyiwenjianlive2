package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.ModifyNickNamePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ModifyNickNameActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class ModifyNickNameActivity_MembersInjector implements MembersInjector<ModifyNickNameActivity> {
    private final Provider<ModifyNickNamePresenter> mPresenterProvider;

    public ModifyNickNameActivity_MembersInjector(Provider<ModifyNickNamePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ModifyNickNameActivity> create(Provider<ModifyNickNamePresenter> provider) {
        return new ModifyNickNameActivity_MembersInjector(provider);
    }

    public void injectMembers(ModifyNickNameActivity modifyNickNameActivity) {
        BaseActivity_MembersInjector.injectMPresenter(modifyNickNameActivity, this.mPresenterProvider.get());
    }
}
