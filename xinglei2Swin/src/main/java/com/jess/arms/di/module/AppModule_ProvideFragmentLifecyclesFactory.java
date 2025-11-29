package com.jess.arms.di.module;

import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;

public final class AppModule_ProvideFragmentLifecyclesFactory implements Factory<List<FragmentLifecycleCallbacks>> {
    private static final AppModule_ProvideFragmentLifecyclesFactory INSTANCE = new AppModule_ProvideFragmentLifecyclesFactory();

    public List<FragmentLifecycleCallbacks> get() {
        return provideInstance();
    }

    public static List<FragmentLifecycleCallbacks> provideInstance() {
        return proxyProvideFragmentLifecycles();
    }

    public static AppModule_ProvideFragmentLifecyclesFactory create() {
        return INSTANCE;
    }

    public static List<FragmentLifecycleCallbacks> proxyProvideFragmentLifecycles() {
        return (List) Preconditions.checkNotNull(AppModule.provideFragmentLifecycles(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
