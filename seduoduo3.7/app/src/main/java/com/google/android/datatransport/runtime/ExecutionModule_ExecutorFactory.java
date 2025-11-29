package com.google.android.datatransport.runtime;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ExecutionModule_ExecutorFactory implements Factory<Executor> {

    /* renamed from: a */
    public static final ExecutionModule_ExecutorFactory f13485a = new ExecutionModule_ExecutorFactory();

    /* renamed from: a */
    public static ExecutionModule_ExecutorFactory m31063a() {
        return f13485a;
    }

    /* renamed from: b */
    public static Executor m31062b() {
        Executor a = ExecutionModule.m31064a();
        Preconditions.m6125a(a, "Cannot return null from a non-@Nullable @Provides method");
        return a;
    }

    @Override // javax.inject.Provider
    public Executor get() {
        return m31062b();
    }
}
