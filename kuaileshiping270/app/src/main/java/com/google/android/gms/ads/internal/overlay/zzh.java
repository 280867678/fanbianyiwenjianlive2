package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzcop;

@VisibleForTesting
/* loaded from: classes6.dex */
public final class zzh {
    public final int zza;
    public final ViewGroup.LayoutParams zzb;
    public final ViewGroup zzc;
    public final Context zzd;

    public zzh(zzcop zzcopVar) throws zzf {
        this.zzb = zzcopVar.getLayoutParams();
        ViewParent parent = zzcopVar.getParent();
        this.zzd = zzcopVar.zzG();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new zzf("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.zzc = viewGroup;
        this.zza = viewGroup.indexOfChild(zzcopVar.zzH());
        this.zzc.removeView(zzcopVar.zzH());
        zzcopVar.zzap(true);
    }
}
