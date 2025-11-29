package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.AttentionAndFanPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.AttentionAndFanFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class AttentionAndFanFragment_MembersInjector implements MembersInjector<AttentionAndFanFragment> {
    private final Provider<AttentionAndFanPresenter> mPresenterProvider;

    public AttentionAndFanFragment_MembersInjector(Provider<AttentionAndFanPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AttentionAndFanFragment> create(Provider<AttentionAndFanPresenter> provider) {
        return new AttentionAndFanFragment_MembersInjector(provider);
    }

    public void injectMembers(AttentionAndFanFragment attentionAndFanFragment) {
        BaseFragment_MembersInjector.injectMPresenter(attentionAndFanFragment, this.mPresenterProvider.get());
    }
}
