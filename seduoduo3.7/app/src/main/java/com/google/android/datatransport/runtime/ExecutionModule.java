package com.google.android.datatransport.runtime;

import dagger.Module;
import dagger.Provides;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

@Module
/* loaded from: classes.dex */
public abstract class ExecutionModule {
    @Provides
    @Singleton
    /* renamed from: a */
    public static Executor m31064a() {
        return new SafeLoggingExecutor(Executors.newSingleThreadExecutor());
    }
}
