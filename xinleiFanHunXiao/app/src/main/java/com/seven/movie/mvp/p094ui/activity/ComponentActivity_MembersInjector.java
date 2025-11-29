package com.seven.movie.mvp.p094ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.mvp.presenter.ComponentPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.mvp.ui.activity.ComponentActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class ComponentActivity_MembersInjector implements MembersInjector<ComponentActivity> {
    private final Provider<ComponentPresenter> mPresenterProvider;

    public ComponentActivity_MembersInjector(Provider<ComponentPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ComponentActivity> create(Provider<ComponentPresenter> provider) {
        return new ComponentActivity_MembersInjector(provider);
    }

    public void injectMembers(ComponentActivity componentActivity) {
        BaseActivity_MembersInjector.injectMPresenter(componentActivity, this.mPresenterProvider.get());
    }
}
