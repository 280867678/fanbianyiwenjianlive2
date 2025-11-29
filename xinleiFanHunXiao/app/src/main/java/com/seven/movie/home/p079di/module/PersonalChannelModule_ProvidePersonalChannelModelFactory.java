package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.PersonalChannelContract;
import com.seven.movie.home.mvp.model.PersonalChannelModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.di.module.PersonalChannelModule_ProvidePersonalChannelModelFactory */
/* loaded from: classes12.dex */
public final class PersonalChannelModule_ProvidePersonalChannelModelFactory implements Factory<PersonalChannelContract.Model> {
    private final Provider<PersonalChannelModel> modelProvider;
    private final PersonalChannelModule module;

    public PersonalChannelModule_ProvidePersonalChannelModelFactory(PersonalChannelModule personalChannelModule, Provider<PersonalChannelModel> provider) {
        this.module = personalChannelModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PersonalChannelContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PersonalChannelContract.Model provideInstance(PersonalChannelModule personalChannelModule, Provider<PersonalChannelModel> provider) {
        return proxyProvidePersonalChannelModel(personalChannelModule, provider.get());
    }

    public static PersonalChannelModule_ProvidePersonalChannelModelFactory create(PersonalChannelModule personalChannelModule, Provider<PersonalChannelModel> provider) {
        return new PersonalChannelModule_ProvidePersonalChannelModelFactory(personalChannelModule, provider);
    }

    public static PersonalChannelContract.Model proxyProvidePersonalChannelModel(PersonalChannelModule personalChannelModule, PersonalChannelModel personalChannelModel) {
        return (PersonalChannelContract.Model) Preconditions.checkNotNull(personalChannelModule.providePersonalChannelModel(personalChannelModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
