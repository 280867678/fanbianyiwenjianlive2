package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ComponentRuntime$$Lambda$4 implements Provider {

    /* renamed from: a */
    public final Set f26787a;

    public ComponentRuntime$$Lambda$4(Set set) {
        this.f26787a = set;
    }

    /* renamed from: a */
    public static Provider m16593a(Set set) {
        return new ComponentRuntime$$Lambda$4(set);
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        return ComponentRuntime.m16598a(this.f26787a);
    }
}
