package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class zzdhf implements Runnable {
    public final WeakReference<zzdhg> zza;

    public /* synthetic */ zzdhf(zzdhg zzdhgVar, zzdhe zzdheVar) {
        this.zza = new WeakReference<>(zzdhgVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdhg zzdhgVar = this.zza.get();
        if (zzdhgVar != null) {
            zzdhgVar.zzo(zzdhd.zza);
        }
    }
}
