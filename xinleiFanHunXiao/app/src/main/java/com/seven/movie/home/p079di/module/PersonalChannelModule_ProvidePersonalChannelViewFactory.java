package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.PersonalChannelContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.home.di.module.PersonalChannelModule_ProvidePersonalChannelViewFactory */
/* loaded from: classes12.dex */
public final class PersonalChannelModule_ProvidePersonalChannelViewFactory implements Factory<PersonalChannelContract.View> {
    private final PersonalChannelModule module;

    public PersonalChannelModule_ProvidePersonalChannelViewFactory(PersonalChannelModule personalChannelModule) {
        this.module = personalChannelModule;
    }

    @Override // javax.inject.Provider
    public PersonalChannelContract.View get() {
        return provideInstance(this.module);
    }

    public static PersonalChannelContract.View provideInstance(PersonalChannelModule personalChannelModule) {
        return proxyProvidePersonalChannelView(personalChannelModule);
    }

    public static PersonalChannelModule_ProvidePersonalChannelViewFactory create(PersonalChannelModule personalChannelModule) {
        return new PersonalChannelModule_ProvidePersonalChannelViewFactory(personalChannelModule);
    }

    public static PersonalChannelContract.View proxyProvidePersonalChannelView(PersonalChannelModule personalChannelModule) {
        return (PersonalChannelContract.View) Preconditions.checkNotNull(personalChannelModule.providePersonalChannelView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
