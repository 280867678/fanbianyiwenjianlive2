package com.seven.movie.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.mvp.presenter.ComponentPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ComponentActivity_MembersInjector implements MembersInjector<ComponentActivity> {
    private final Provider<ComponentPresenter> mPresenterProvider;

    public ComponentActivity_MembersInjector(Provider<ComponentPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ComponentActivity> create(Provider<ComponentPresenter> provider) {
        return new ComponentActivity_MembersInjector(provider);
    }

    public void injectMembers(ComponentActivity componentActivity) {
        BaseActivity_MembersInjector.injectMPresenter(componentActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
