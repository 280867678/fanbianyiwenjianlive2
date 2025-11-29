package com.google.android.datatransport;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public abstract class Event<T> {
    /* renamed from: a */
    public static <T> Event<T> m31180a(T t) {
        return new AutoValue_Event(null, t, Priority.HIGHEST);
    }

    @Nullable
    /* renamed from: a */
    public abstract Integer mo31181a();

    /* renamed from: b */
    public abstract T mo31179b();

    /* renamed from: c */
    public abstract Priority mo31178c();
}
