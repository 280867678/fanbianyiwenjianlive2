package com.google.android.datatransport.runtime.time;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes.dex */
public final class TimeModule_UptimeClockFactory implements Factory<Clock> {

    /* renamed from: a */
    public static final TimeModule_UptimeClockFactory f13692a = new TimeModule_UptimeClockFactory();

    /* renamed from: a */
    public static TimeModule_UptimeClockFactory m30825a() {
        return f13692a;
    }

    /* renamed from: b */
    public static Clock m30824b() {
        Clock b = TimeModule.m30828b();
        Preconditions.m6125a(b, "Cannot return null from a non-@Nullable @Provides method");
        return b;
    }

    @Override // javax.inject.Provider
    public Clock get() {
        return m30824b();
    }
}
