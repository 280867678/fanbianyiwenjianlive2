package com.jess.arms.integration.lifecycle;

import dagger.internal.Factory;

/* loaded from: classes7.dex */
public final class FragmentLifecycleForRxLifecycle_Factory implements Factory<FragmentLifecycleForRxLifecycle> {
    private static final FragmentLifecycleForRxLifecycle_Factory INSTANCE = new FragmentLifecycleForRxLifecycle_Factory();

    @Override // javax.inject.Provider
    public FragmentLifecycleForRxLifecycle get() {
        return provideInstance();
    }

    public static FragmentLifecycleForRxLifecycle provideInstance() {
        return new FragmentLifecycleForRxLifecycle();
    }

    public static FragmentLifecycleForRxLifecycle_Factory create() {
        return INSTANCE;
    }

    public static FragmentLifecycleForRxLifecycle newFragmentLifecycleForRxLifecycle() {
        return new FragmentLifecycleForRxLifecycle();
    }
}
