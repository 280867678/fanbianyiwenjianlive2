package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbp extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ Bundle f20288e;

    /* renamed from: f */
    public final /* synthetic */ Activity f20289f;

    /* renamed from: g */
    public final /* synthetic */ zzag.zzc f20290g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbp(zzag.zzc zzcVar, Bundle bundle, Activity activity) {
        super(zzag.this);
        this.f20290g = zzcVar;
        this.f20288e = bundle;
        this.f20289f = activity;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        Bundle bundle;
        zzv zzvVar;
        if (this.f20288e != null) {
            bundle = new Bundle();
            if (this.f20288e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f20288e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        zzvVar = zzag.this.f20188l;
        zzvVar.onActivityCreated(ObjectWrapper.m24693a(this.f20289f), bundle, this.f20191b);
    }
}
