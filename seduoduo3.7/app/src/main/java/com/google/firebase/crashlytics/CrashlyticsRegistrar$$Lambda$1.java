package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsRegistrar$$Lambda$1 implements ComponentFactory {

    /* renamed from: a */
    public final CrashlyticsRegistrar f26816a;

    public CrashlyticsRegistrar$$Lambda$1(CrashlyticsRegistrar crashlyticsRegistrar) {
        this.f26816a = crashlyticsRegistrar;
    }

    /* renamed from: a */
    public static ComponentFactory m16553a(CrashlyticsRegistrar crashlyticsRegistrar) {
        return new CrashlyticsRegistrar$$Lambda$1(crashlyticsRegistrar);
    }

    @Override // com.google.firebase.components.ComponentFactory
    /* renamed from: a */
    public Object mo15468a(ComponentContainer componentContainer) {
        FirebaseCrashlytics a;
        a = this.f26816a.m16555a(componentContainer);
        return a;
    }
}
