package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

final class zze implements zzi {
    private /* synthetic */ ViewGroup val$container;
    private /* synthetic */ Bundle zzail;
    private /* synthetic */ zza zzgwh;
    private /* synthetic */ FrameLayout zzgwj;
    private /* synthetic */ LayoutInflater zzgwk;

    zze(zza zza, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.zzgwh = zza;
        this.zzgwj = frameLayout;
        this.zzgwk = layoutInflater;
        this.val$container = viewGroup;
        this.zzail = bundle;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 2;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        this.zzgwj.removeAllViews();
        this.zzgwj.addView(zza.zzb(this.zzgwh).onCreateView(this.zzgwk, this.val$container, this.zzail));
    }
}
