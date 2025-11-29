package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* loaded from: classes6.dex */
public final class zzbwv extends zzcje {
    public final zzbwu zza;

    public zzbwv(zzbwu zzbwuVar, @Nullable String str) {
        super(str);
        this.zza = zzbwuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcje, com.google.android.gms.internal.ads.zzcir
    @WorkerThread
    public final void zza(String str) {
        String valueOf = String.valueOf(str);
        zzciz.zze(valueOf.length() != 0 ? "LeibnizHttpUrlPinger pinging URL: ".concat(valueOf) : new String("LeibnizHttpUrlPinger pinging URL: "));
        if (!"oda".equals(Uri.parse(str).getScheme())) {
            zzciz.zze("URL does not match oda:// scheme, falling back on HttpUrlPinger");
            super.zza(str);
        }
    }
}
