package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbd extends zzag.zzb {

    /* renamed from: f */
    public final /* synthetic */ String f20251f;

    /* renamed from: g */
    public final /* synthetic */ Object f20252g;

    /* renamed from: j */
    public final /* synthetic */ zzag f20255j;

    /* renamed from: e */
    public final /* synthetic */ int f20250e = 5;

    /* renamed from: h */
    public final /* synthetic */ Object f20253h = null;

    /* renamed from: i */
    public final /* synthetic */ Object f20254i = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbd(zzag zzagVar, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(false);
        this.f20255j = zzagVar;
        this.f20251f = str;
        this.f20252g = obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20255j.f20188l;
        zzvVar.logHealthData(this.f20250e, this.f20251f, ObjectWrapper.m24693a(this.f20252g), ObjectWrapper.m24693a((Object) null), ObjectWrapper.m24693a((Object) null));
    }
}
