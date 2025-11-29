package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jn */
/* loaded from: classes.dex */
public final class C3743jn implements AbstractC3596ec {

    /* renamed from: a */
    private final /* synthetic */ String f21328a;

    /* renamed from: b */
    private final /* synthetic */ C3740jl f21329b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3743jn(C3740jl jlVar, String str) {
        this.f21329b = jlVar;
        this.f21328a = str;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3596ec
    /* renamed from: a */
    public final void mo15957a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.f21329b.m16016a(i, th, bArr, this.f21328a);
    }
}
