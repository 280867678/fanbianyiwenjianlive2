package com.seven.movie.common.base;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.common.mvp.IPagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class HLWBasePageFragment_MembersInjector<P extends IPagePresenter> implements MembersInjector<HLWBasePageFragment<P>> {
    private final Provider<P> mPresenterProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HLWBasePageFragment) ((HLWBasePageFragment) obj));
    }

    public HLWBasePageFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPagePresenter> MembersInjector<HLWBasePageFragment<P>> create(Provider<P> provider) {
        return new HLWBasePageFragment_MembersInjector(provider);
    }

    public void injectMembers(HLWBasePageFragment<P> hLWBasePageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hLWBasePageFragment, this.mPresenterProvider.get());
    }
}
