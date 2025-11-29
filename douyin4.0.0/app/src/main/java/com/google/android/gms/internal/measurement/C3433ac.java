package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ac */
/* loaded from: classes.dex */
public final class C3433ac extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ Long f21944c;

    /* renamed from: d */
    private final /* synthetic */ String f21945d;

    /* renamed from: e */
    private final /* synthetic */ String f21946e;

    /* renamed from: f */
    private final /* synthetic */ Bundle f21947f;

    /* renamed from: g */
    private final /* synthetic */ boolean f21948g;

    /* renamed from: h */
    private final /* synthetic */ boolean f21949h;

    /* renamed from: i */
    private final /* synthetic */ C3781mi f21950i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3433ac(C3781mi miVar, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(miVar);
        this.f21950i = miVar;
        this.f21944c = l;
        this.f21945d = str;
        this.f21946e = str2;
        this.f21947f = bundle;
        this.f21948g = z;
        this.f21949h = z2;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        Long l = this.f21944c;
        long longValue = l == null ? this.f22504a : l.longValue();
        kzVar = this.f21950i.f22503r;
        kzVar.logEvent(this.f21945d, this.f21946e, this.f21947f, this.f21948g, this.f21949h, longValue);
    }
}
