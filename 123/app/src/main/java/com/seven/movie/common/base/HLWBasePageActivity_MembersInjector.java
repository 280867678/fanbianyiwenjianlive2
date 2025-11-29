package com.seven.movie.common.base;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.common.mvp.IPagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class HLWBasePageActivity_MembersInjector<P extends IPagePresenter> implements MembersInjector<HLWBasePageActivity<P>> {
    private final Provider<P> mPresenterProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HLWBasePageActivity) ((HLWBasePageActivity) obj));
    }

    public HLWBasePageActivity_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPagePresenter> MembersInjector<HLWBasePageActivity<P>> create(Provider<P> provider) {
        return new HLWBasePageActivity_MembersInjector(provider);
    }

    public void injectMembers(HLWBasePageActivity<P> hLWBasePageActivity) {
        BaseActivity_MembersInjector.injectMPresenter(hLWBasePageActivity, this.mPresenterProvider.get());
    }
}
