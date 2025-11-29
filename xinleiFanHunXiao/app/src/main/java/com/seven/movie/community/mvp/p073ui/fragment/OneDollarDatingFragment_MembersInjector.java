package com.seven.movie.community.mvp.p073ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class OneDollarDatingFragment_MembersInjector implements MembersInjector<OneDollarDatingFragment> {
    private final Provider<OneDollarDatingPresenter> mPresenterProvider;

    public OneDollarDatingFragment_MembersInjector(Provider<OneDollarDatingPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<OneDollarDatingFragment> create(Provider<OneDollarDatingPresenter> provider) {
        return new OneDollarDatingFragment_MembersInjector(provider);
    }

    public void injectMembers(OneDollarDatingFragment oneDollarDatingFragment) {
        BaseFragment_MembersInjector.injectMPresenter(oneDollarDatingFragment, this.mPresenterProvider.get());
    }
}
