package com.google.firebase.p211a;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* renamed from: com.google.firebase.a.a */
/* loaded from: classes.dex */
public class C4007a<T> {

    /* renamed from: a */
    private final Class<T> f22846a;

    /* renamed from: b */
    private final T f22847b;

    @KeepForSdk
    public C4007a(Class<T> cls, T t) {
        this.f22846a = (Class) C2793aa.m19050a(cls);
        this.f22847b = (T) C2793aa.m19050a(t);
    }

    @KeepForSdk
    /* renamed from: a */
    public Class<T> m14307a() {
        return this.f22846a;
    }

    @KeepForSdk
    /* renamed from: b */
    public T m14306b() {
        return this.f22847b;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f22846a, this.f22847b);
    }
}
