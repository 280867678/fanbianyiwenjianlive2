package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsCore$$Lambda$1 implements BreadcrumbHandler {

    /* renamed from: a */
    public final CrashlyticsCore f26992a;

    public CrashlyticsCore$$Lambda$1(CrashlyticsCore crashlyticsCore) {
        this.f26992a = crashlyticsCore;
    }

    /* renamed from: a */
    public static BreadcrumbHandler m16328a(CrashlyticsCore crashlyticsCore) {
        return new CrashlyticsCore$$Lambda$1(crashlyticsCore);
    }

    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler
    /* renamed from: a */
    public void mo16327a(String str) {
        this.f26992a.m16338a(str);
    }
}
