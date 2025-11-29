package com.seven.movie.di.module;

import com.seven.movie.mvp.contract.ComponentContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class ComponentModule_ProvideComponentViewFactory implements Factory<ComponentContract$View> {
    private final ComponentModule module;

    public ComponentModule_ProvideComponentViewFactory(ComponentModule componentModule) {
        this.module = componentModule;
    }

    public ComponentContract$View get() {
        return provideInstance(this.module);
    }

    public static ComponentContract$View provideInstance(ComponentModule componentModule) {
        return proxyProvideComponentView(componentModule);
    }

    public static ComponentModule_ProvideComponentViewFactory create(ComponentModule componentModule) {
        return new ComponentModule_ProvideComponentViewFactory(componentModule);
    }

    public static ComponentContract$View proxyProvideComponentView(ComponentModule componentModule) {
        return (ComponentContract$View) Preconditions.checkNotNull(componentModule.provideComponentView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
