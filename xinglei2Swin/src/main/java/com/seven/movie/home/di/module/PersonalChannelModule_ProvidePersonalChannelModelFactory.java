package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.PersonalChannelContract$Model;
import com.seven.movie.home.mvp.model.PersonalChannelModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class PersonalChannelModule_ProvidePersonalChannelModelFactory implements Factory<PersonalChannelContract$Model> {
    private final Provider<PersonalChannelModel> modelProvider;
    private final PersonalChannelModule module;

    public PersonalChannelModule_ProvidePersonalChannelModelFactory(PersonalChannelModule personalChannelModule, Provider<PersonalChannelModel> provider) {
        this.module = personalChannelModule;
        this.modelProvider = provider;
    }

    public PersonalChannelContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PersonalChannelContract$Model provideInstance(PersonalChannelModule personalChannelModule, Provider<PersonalChannelModel> provider) {
        return proxyProvidePersonalChannelModel(personalChannelModule, (PersonalChannelModel) provider.get());
    }

    public static PersonalChannelModule_ProvidePersonalChannelModelFactory create(PersonalChannelModule personalChannelModule, Provider<PersonalChannelModel> provider) {
        return new PersonalChannelModule_ProvidePersonalChannelModelFactory(personalChannelModule, provider);
    }

    public static PersonalChannelContract$Model proxyProvidePersonalChannelModel(PersonalChannelModule personalChannelModule, PersonalChannelModel personalChannelModel) {
        return (PersonalChannelContract$Model) Preconditions.checkNotNull(personalChannelModule.providePersonalChannelModel(personalChannelModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
