package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ac */
/* loaded from: classes.dex */
public final class C3070ac extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ Long f19918c;

    /* renamed from: d */
    private final /* synthetic */ String f19919d;

    /* renamed from: e */
    private final /* synthetic */ String f19920e;

    /* renamed from: f */
    private final /* synthetic */ Bundle f19921f;

    /* renamed from: g */
    private final /* synthetic */ boolean f19922g;

    /* renamed from: h */
    private final /* synthetic */ boolean f19923h;

    /* renamed from: i */
    private final /* synthetic */ C3418mi f19924i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3070ac(C3418mi miVar, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(miVar);
        this.f19924i = miVar;
        this.f19918c = l;
        this.f19919d = str;
        this.f19920e = str2;
        this.f19921f = bundle;
        this.f19922g = z;
        this.f19923h = z2;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        Long l = this.f19918c;
        long longValue = l == null ? this.f20478a : l.longValue();
        kzVar = this.f19924i.f20477r;
        kzVar.logEvent(this.f19919d, this.f19920e, this.f19921f, this.f19922g, this.f19923h, longValue);
    }
}
