package com.seven.movie.content.mvp.p075ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.content.mvp.presenter.MyCollectPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.content.mvp.ui.fragment.MyCollectFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class MyCollectFragment_MembersInjector implements MembersInjector<MyCollectFragment> {
    private final Provider<MyCollectPresenter> mPresenterProvider;

    public MyCollectFragment_MembersInjector(Provider<MyCollectPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyCollectFragment> create(Provider<MyCollectPresenter> provider) {
        return new MyCollectFragment_MembersInjector(provider);
    }

    public void injectMembers(MyCollectFragment myCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myCollectFragment, this.mPresenterProvider.get());
    }
}
