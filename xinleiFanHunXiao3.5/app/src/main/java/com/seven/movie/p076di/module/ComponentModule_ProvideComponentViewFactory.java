package com.seven.movie.p076di.module;

import com.seven.movie.mvp.contract.ComponentContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.di.module.ComponentModule_ProvideComponentViewFactory */
/* loaded from: classes11.dex */
public final class ComponentModule_ProvideComponentViewFactory implements Factory<ComponentContract.View> {
    private final ComponentModule module;

    public ComponentModule_ProvideComponentViewFactory(ComponentModule componentModule) {
        this.module = componentModule;
    }

    @Override // javax.inject.Provider
    public ComponentContract.View get() {
        return provideInstance(this.module);
    }

    public static ComponentContract.View provideInstance(ComponentModule componentModule) {
        return proxyProvideComponentView(componentModule);
    }

    public static ComponentModule_ProvideComponentViewFactory create(ComponentModule componentModule) {
        return new ComponentModule_ProvideComponentViewFactory(componentModule);
    }

    public static ComponentContract.View proxyProvideComponentView(ComponentModule componentModule) {
        return (ComponentContract.View) Preconditions.checkNotNull(componentModule.provideComponentView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
