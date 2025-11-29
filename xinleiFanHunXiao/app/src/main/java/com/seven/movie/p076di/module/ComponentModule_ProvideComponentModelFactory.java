package com.seven.movie.p076di.module;

import com.seven.movie.mvp.contract.ComponentContract;
import com.seven.movie.mvp.model.ComponentModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.di.module.ComponentModule_ProvideComponentModelFactory */
/* loaded from: classes11.dex */
public final class ComponentModule_ProvideComponentModelFactory implements Factory<ComponentContract.Model> {
    private final Provider<ComponentModel> modelProvider;
    private final ComponentModule module;

    public ComponentModule_ProvideComponentModelFactory(ComponentModule componentModule, Provider<ComponentModel> provider) {
        this.module = componentModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ComponentContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ComponentContract.Model provideInstance(ComponentModule componentModule, Provider<ComponentModel> provider) {
        return proxyProvideComponentModel(componentModule, provider.get());
    }

    public static ComponentModule_ProvideComponentModelFactory create(ComponentModule componentModule, Provider<ComponentModel> provider) {
        return new ComponentModule_ProvideComponentModelFactory(componentModule, provider);
    }

    public static ComponentContract.Model proxyProvideComponentModel(ComponentModule componentModule, ComponentModel componentModel) {
        return (ComponentContract.Model) Preconditions.checkNotNull(componentModule.provideComponentModel(componentModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
