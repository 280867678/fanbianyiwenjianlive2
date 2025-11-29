package com.seven.movie.common.base;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class HLWBaseFragment_MembersInjector<P extends IPresenter> implements MembersInjector<HLWBaseFragment<P>> {
    private final Provider<P> mPresenterProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HLWBaseFragment) ((HLWBaseFragment) obj));
    }

    public HLWBaseFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPresenter> MembersInjector<HLWBaseFragment<P>> create(Provider<P> provider) {
        return new HLWBaseFragment_MembersInjector(provider);
    }

    public void injectMembers(HLWBaseFragment<P> hLWBaseFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hLWBaseFragment, this.mPresenterProvider.get());
    }
}
