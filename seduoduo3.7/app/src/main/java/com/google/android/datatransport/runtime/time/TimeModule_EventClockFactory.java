package com.google.android.datatransport.runtime.time;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes.dex */
public final class TimeModule_EventClockFactory implements Factory<Clock> {

    /* renamed from: a */
    public static final TimeModule_EventClockFactory f13691a = new TimeModule_EventClockFactory();

    /* renamed from: a */
    public static TimeModule_EventClockFactory m30827a() {
        return f13691a;
    }

    /* renamed from: b */
    public static Clock m30826b() {
        Clock a = TimeModule.m30829a();
        Preconditions.m6125a(a, "Cannot return null from a non-@Nullable @Provides method");
        return a;
    }

    @Override // javax.inject.Provider
    public Clock get() {
        return m30826b();
    }
}
