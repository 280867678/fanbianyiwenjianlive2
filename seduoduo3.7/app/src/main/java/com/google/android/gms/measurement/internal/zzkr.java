package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkr implements zzfc {

    /* renamed from: a */
    public final /* synthetic */ String f21938a;

    /* renamed from: b */
    public final /* synthetic */ zzkp f21939b;

    public zzkr(zzkp zzkpVar, String str) {
        this.f21939b = zzkpVar;
        this.f21938a = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzfc
    /* renamed from: a */
    public final void mo22064a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.f21939b.m22131a(i, th, bArr, this.f21938a);
    }
}
