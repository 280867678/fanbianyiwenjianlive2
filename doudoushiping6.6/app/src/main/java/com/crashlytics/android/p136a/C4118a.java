package com.crashlytics.android.p136a;

import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17623k;
import io.fabric.sdk.android.services.common.IdManager;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.crashlytics.android.a.a */
/* loaded from: classes2.dex */
public class C4118a extends AbstractC17568i<Boolean> implements AbstractC17623k {

    /* renamed from: a */
    public static final String f11992a = "Beta";

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: a */
    public String mo18019a() {
        return "1.2.10.27";
    }

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: b */
    public String mo18014b() {
        return "com.crashlytics.sdk.android:beta";
    }

    /* renamed from: c */
    public static C4118a m56883c() {
        return (C4118a) C17558d.m18081a(C4118a.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public Boolean mo18008i() {
        C17558d.m18063i().mo18001a(f11992a, "Beta kit initializing...");
        return true;
    }

    @Override // io.fabric.sdk.android.services.common.AbstractC17623k
    /* renamed from: f */
    public Map<IdManager.DeviceIdentifierType, String> mo17808f() {
        return Collections.emptyMap();
    }
}
