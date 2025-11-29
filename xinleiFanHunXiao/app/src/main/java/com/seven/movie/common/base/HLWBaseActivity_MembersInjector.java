package com.seven.movie.common.base;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class HLWBaseActivity_MembersInjector<P extends IPresenter> implements MembersInjector<HLWBaseActivity<P>> {
    private final Provider<P> mPresenterProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HLWBaseActivity) ((HLWBaseActivity) obj));
    }

    public HLWBaseActivity_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPresenter> MembersInjector<HLWBaseActivity<P>> create(Provider<P> provider) {
        return new HLWBaseActivity_MembersInjector(provider);
    }

    public void injectMembers(HLWBaseActivity<P> hLWBaseActivity) {
        BaseActivity_MembersInjector.injectMPresenter(hLWBaseActivity, this.mPresenterProvider.get());
    }
}
