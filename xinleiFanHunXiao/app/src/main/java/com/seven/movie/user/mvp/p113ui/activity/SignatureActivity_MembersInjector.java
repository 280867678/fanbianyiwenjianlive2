package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.SignaturePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.SignatureActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class SignatureActivity_MembersInjector implements MembersInjector<SignatureActivity> {
    private final Provider<SignaturePresenter> mPresenterProvider;

    public SignatureActivity_MembersInjector(Provider<SignaturePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SignatureActivity> create(Provider<SignaturePresenter> provider) {
        return new SignatureActivity_MembersInjector(provider);
    }

    public void injectMembers(SignatureActivity signatureActivity) {
        BaseActivity_MembersInjector.injectMPresenter(signatureActivity, this.mPresenterProvider.get());
    }
}
