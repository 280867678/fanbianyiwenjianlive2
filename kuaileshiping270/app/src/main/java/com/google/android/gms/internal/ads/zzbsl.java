package com.google.android.gms.internal.ads;

import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.p031h5.OnH5AdsEventListener;

@RequiresApi(api = 21)
/* loaded from: classes6.dex */
public final class zzbsl extends zzbsn {
    public final OnH5AdsEventListener zza;

    public zzbsl(OnH5AdsEventListener onH5AdsEventListener) {
        this.zza = onH5AdsEventListener;
    }

    @Override // com.google.android.gms.internal.ads.zzbso
    public final void zzb(String str) {
        this.zza.onH5AdsEvent(str);
    }
}
