package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzbrq implements zzbrt<zzcop> {
    @Override // com.google.android.gms.internal.ads.zzbrt
    public final /* bridge */ /* synthetic */ void zza(zzcop zzcopVar, Map map) {
        zzcop zzcopVar2 = zzcopVar;
        if (map.keySet().contains(TtmlNode.START)) {
            zzcopVar2.zzP().zzk();
        } else if (map.keySet().contains("stop")) {
            zzcopVar2.zzP().zzl();
        } else if (map.keySet().contains("cancel")) {
            zzcopVar2.zzP().zzj();
        }
    }
}
