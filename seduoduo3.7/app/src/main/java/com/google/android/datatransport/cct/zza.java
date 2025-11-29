package com.google.android.datatransport.cct;

import com.google.android.datatransport.cct.zzc;
import com.google.android.datatransport.runtime.retries.Function;

/* loaded from: classes.dex */
public final /* synthetic */ class zza implements Function {

    /* renamed from: a */
    public final zzc f13428a;

    public zza(zzc zzcVar) {
        this.f13428a = zzcVar;
    }

    /* renamed from: a */
    public static Function m31100a(zzc zzcVar) {
        return new zza(zzcVar);
    }

    @Override // com.google.android.datatransport.runtime.retries.Function
    public Object apply(Object obj) {
        zzc.zzb a;
        a = this.f13428a.m31098a((zzc.zza) obj);
        return a;
    }
}
