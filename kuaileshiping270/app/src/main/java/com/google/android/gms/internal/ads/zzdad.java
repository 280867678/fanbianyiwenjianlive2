package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final /* synthetic */ class zzdad implements Runnable {
    public final /* synthetic */ AtomicReference zza;

    public /* synthetic */ zzdad(AtomicReference atomicReference) {
        this.zza = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdae.zzi(this.zza);
    }
}
