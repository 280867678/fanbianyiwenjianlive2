package com.google.firebase.i;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f7086a;

    /* renamed from: b  reason: collision with root package name */
    private final T f7087b;

    @KeepForSdk
    public a(Class<T> cls, T t) {
        this.f7086a = (Class) a0.a(cls);
        this.f7087b = (T) a0.a(t);
    }

    @KeepForSdk
    public T a() {
        return this.f7087b;
    }

    @KeepForSdk
    public Class<T> b() {
        return this.f7086a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f7086a, this.f7087b);
    }
}
