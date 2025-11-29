package com.seven.movie.common.base;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class BaseFilterFragment_MembersInjector<P extends IPresenter> implements MembersInjector<BaseFilterFragment<P>> {
    private final Provider<P> mPresenterProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((BaseFilterFragment) ((BaseFilterFragment) obj));
    }

    public BaseFilterFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPresenter> MembersInjector<BaseFilterFragment<P>> create(Provider<P> provider) {
        return new BaseFilterFragment_MembersInjector(provider);
    }

    public void injectMembers(BaseFilterFragment<P> baseFilterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(baseFilterFragment, this.mPresenterProvider.get());
    }
}
