package com.google.firebase.components;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class Component$$Lambda$2 implements ComponentFactory {

    /* renamed from: a */
    public final Object f26775a;

    public Component$$Lambda$2(Object obj) {
        this.f26775a = obj;
    }

    /* renamed from: a */
    public static ComponentFactory m16616a(Object obj) {
        return new Component$$Lambda$2(obj);
    }

    @Override // com.google.firebase.components.ComponentFactory
    /* renamed from: a */
    public Object mo15468a(ComponentContainer componentContainer) {
        Object obj = this.f26775a;
        Component.m16621c(obj, componentContainer);
        return obj;
    }
}
