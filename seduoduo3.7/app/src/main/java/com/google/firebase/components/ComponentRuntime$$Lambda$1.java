package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ComponentRuntime$$Lambda$1 implements Provider {

    /* renamed from: a */
    public final ComponentRuntime f26785a;

    /* renamed from: b */
    public final Component f26786b;

    public ComponentRuntime$$Lambda$1(ComponentRuntime componentRuntime, Component component) {
        this.f26785a = componentRuntime;
        this.f26786b = component;
    }

    /* renamed from: a */
    public static Provider m16594a(ComponentRuntime componentRuntime, Component component) {
        return new ComponentRuntime$$Lambda$1(componentRuntime, component);
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        Object a;
        a = r1.m16625b().mo15468a(new RestrictedComponentContainer(this.f26786b, this.f26785a));
        return a;
    }
}
