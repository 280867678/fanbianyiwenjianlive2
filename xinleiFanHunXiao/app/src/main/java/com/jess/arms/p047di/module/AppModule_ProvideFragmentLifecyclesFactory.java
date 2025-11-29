package com.jess.arms.p047di.module;

import androidx.fragment.app.FragmentManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;

/* renamed from: com.jess.arms.di.module.AppModule_ProvideFragmentLifecyclesFactory */
/* loaded from: classes7.dex */
public final class AppModule_ProvideFragmentLifecyclesFactory implements Factory<List<FragmentManager.FragmentLifecycleCallbacks>> {
    private static final AppModule_ProvideFragmentLifecyclesFactory INSTANCE = new AppModule_ProvideFragmentLifecyclesFactory();

    @Override // javax.inject.Provider
    public List<FragmentManager.FragmentLifecycleCallbacks> get() {
        return provideInstance();
    }

    public static List<FragmentManager.FragmentLifecycleCallbacks> provideInstance() {
        return proxyProvideFragmentLifecycles();
    }

    public static AppModule_ProvideFragmentLifecyclesFactory create() {
        return INSTANCE;
    }

    public static List<FragmentManager.FragmentLifecycleCallbacks> proxyProvideFragmentLifecycles() {
        return (List) Preconditions.checkNotNull(AppModule.provideFragmentLifecycles(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
