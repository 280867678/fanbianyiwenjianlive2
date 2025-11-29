package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class ModifyPayPasswordActivity_MembersInjector implements MembersInjector<ModifyPayPasswordActivity> {
    private final Provider<ModifyPayPasswordPresenter> mPresenterProvider;

    public ModifyPayPasswordActivity_MembersInjector(Provider<ModifyPayPasswordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ModifyPayPasswordActivity> create(Provider<ModifyPayPasswordPresenter> provider) {
        return new ModifyPayPasswordActivity_MembersInjector(provider);
    }

    public void injectMembers(ModifyPayPasswordActivity modifyPayPasswordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(modifyPayPasswordActivity, this.mPresenterProvider.get());
    }
}
