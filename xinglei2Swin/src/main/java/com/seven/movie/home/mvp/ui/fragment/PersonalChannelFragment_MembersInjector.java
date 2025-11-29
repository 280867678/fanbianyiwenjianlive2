package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.PersonalChannelPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PersonalChannelFragment_MembersInjector implements MembersInjector<PersonalChannelFragment> {
    private final Provider<PersonalChannelPresenter> mPresenterProvider;

    public PersonalChannelFragment_MembersInjector(Provider<PersonalChannelPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PersonalChannelFragment> create(Provider<PersonalChannelPresenter> provider) {
        return new PersonalChannelFragment_MembersInjector(provider);
    }

    public void injectMembers(PersonalChannelFragment personalChannelFragment) {
        BaseFragment_MembersInjector.injectMPresenter(personalChannelFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
