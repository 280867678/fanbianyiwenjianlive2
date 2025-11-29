package com.google.firebase.events;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public class Event<T> {

    /* renamed from: a */
    public final Class<T> f27500a;

    /* renamed from: b */
    public final T f27501b;

    /* renamed from: a */
    public T m15615a() {
        return this.f27501b;
    }

    /* renamed from: b */
    public Class<T> m15614b() {
        return this.f27500a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f27500a, this.f27501b);
    }
}
