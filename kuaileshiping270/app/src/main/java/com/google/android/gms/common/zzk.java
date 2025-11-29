package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public abstract class zzk extends zzi {
    public static final WeakReference<byte[]> zzb = new WeakReference<>(null);
    public WeakReference<byte[]> zza = zzb;

    public zzk(byte[] bArr) {
        super(bArr);
    }

    public abstract byte[] zzb();

    @Override // com.google.android.gms.common.zzi
    public final byte[] zzc() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.zza.get();
            if (bArr == null) {
                bArr = zzb();
                this.zza = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }
}
