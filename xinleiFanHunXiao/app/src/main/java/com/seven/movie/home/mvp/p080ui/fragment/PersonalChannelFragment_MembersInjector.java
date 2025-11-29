package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.PersonalChannelPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.PersonalChannelFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class PersonalChannelFragment_MembersInjector implements MembersInjector<PersonalChannelFragment> {
    private final Provider<PersonalChannelPresenter> mPresenterProvider;

    public PersonalChannelFragment_MembersInjector(Provider<PersonalChannelPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PersonalChannelFragment> create(Provider<PersonalChannelPresenter> provider) {
        return new PersonalChannelFragment_MembersInjector(provider);
    }

    public void injectMembers(PersonalChannelFragment personalChannelFragment) {
        BaseFragment_MembersInjector.injectMPresenter(personalChannelFragment, this.mPresenterProvider.get());
    }
}
