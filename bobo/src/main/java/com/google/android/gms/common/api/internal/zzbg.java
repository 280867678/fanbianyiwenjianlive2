package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* access modifiers changed from: package-private */
public final class zzbg extends zzby {
    private WeakReference<zzba> zzfsn;

    zzbg(zzba zzba) {
        this.zzfsn = new WeakReference<>(zzba);
    }

    @Override // com.google.android.gms.common.api.internal.zzby
    public final void zzahg() {
        zzba zzba = this.zzfsn.get();
        if (zzba != null) {
            zzba.resume();
        }
    }
}
