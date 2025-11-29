package com.jess.arms.integration;

import dagger.internal.Factory;

/* loaded from: classes7.dex */
public final class FragmentLifecycle_Factory implements Factory<FragmentLifecycle> {
    private static final FragmentLifecycle_Factory INSTANCE = new FragmentLifecycle_Factory();

    @Override // javax.inject.Provider
    public FragmentLifecycle get() {
        return provideInstance();
    }

    public static FragmentLifecycle provideInstance() {
        return new FragmentLifecycle();
    }

    public static FragmentLifecycle_Factory create() {
        return INSTANCE;
    }

    public static FragmentLifecycle newFragmentLifecycle() {
        return new FragmentLifecycle();
    }
}
