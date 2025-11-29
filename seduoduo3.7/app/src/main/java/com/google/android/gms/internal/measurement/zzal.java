package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzal extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ String f20207e;

    /* renamed from: f */
    public final /* synthetic */ String f20208f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f20209g;

    /* renamed from: h */
    public final /* synthetic */ zzag f20210h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzal(zzag zzagVar, String str, String str2, Bundle bundle) {
        super(zzagVar);
        this.f20210h = zzagVar;
        this.f20207e = str;
        this.f20208f = str2;
        this.f20209g = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20210h.f20188l;
        zzvVar.clearConditionalUserProperty(this.f20207e, this.f20208f, this.f20209g);
    }
}
