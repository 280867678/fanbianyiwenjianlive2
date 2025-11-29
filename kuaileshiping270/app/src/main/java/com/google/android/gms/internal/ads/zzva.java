package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.WindowManager;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzva implements zzuz {
    public final WindowManager zza;

    public zzva(WindowManager windowManager) {
        this.zza = windowManager;
    }

    @Nullable
    public static zzuz zzc(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            return new zzva(windowManager);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzuz
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzuz
    public final void zzb(zzux zzuxVar) {
        zzvd.zzb(zzuxVar.zza, this.zza.getDefaultDisplay());
    }
}
