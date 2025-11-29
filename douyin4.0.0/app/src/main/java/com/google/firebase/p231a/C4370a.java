package com.google.firebase.p231a;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* renamed from: com.google.firebase.a.a */
/* loaded from: classes2.dex */
public class C4370a<T> {

    /* renamed from: a */
    private final Class<T> f24872a;

    /* renamed from: b */
    private final T f24873b;

    @KeepForSdk
    public C4370a(Class<T> cls, T t) {
        this.f24872a = (Class) C3156aa.m21635a(cls);
        this.f24873b = (T) C3156aa.m21635a(t);
    }

    @KeepForSdk
    /* renamed from: a */
    public Class<T> m16892a() {
        return this.f24872a;
    }

    @KeepForSdk
    /* renamed from: b */
    public T m16891b() {
        return this.f24873b;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f24872a, this.f24873b);
    }
}
