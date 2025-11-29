package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jn */
/* loaded from: classes.dex */
public final class C4106jn implements AbstractC3959ec {

    /* renamed from: a */
    private final /* synthetic */ String f23354a;

    /* renamed from: b */
    private final /* synthetic */ C4103jl f23355b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4106jn(C4103jl jlVar, String str) {
        this.f23355b = jlVar;
        this.f23354a = str;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3959ec
    /* renamed from: a */
    public final void mo18542a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.f23355b.m18601a(i, th, bArr, this.f23354a);
    }
}
