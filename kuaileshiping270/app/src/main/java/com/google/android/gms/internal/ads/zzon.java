package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final /* synthetic */ class zzon implements zzox {
    public static final /* synthetic */ zzon zza = new zzon();

    @Override // com.google.android.gms.internal.ads.zzox
    public final int zza(Object obj) {
        int i = zzoy.zza;
        String str = ((zzoh) obj).zza;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (zzfn.zza >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
