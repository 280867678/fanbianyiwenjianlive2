package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.p031h5.OnH5AdsEventListener;
import com.google.android.gms.common.internal.Preconditions;

@RequiresApi(api = 21)
/* loaded from: classes6.dex */
public final class zzbsv {
    public final Context zza;
    public final OnH5AdsEventListener zzb;
    @Nullable
    public zzbsr zzc;

    public zzbsv(Context context, OnH5AdsEventListener onH5AdsEventListener) {
        Preconditions.checkState(Build.VERSION.SDK_INT >= 21, "Android version must be Lollipop or higher");
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(onH5AdsEventListener);
        this.zza = context;
        this.zzb = onH5AdsEventListener;
        zzblj.zzc(context);
    }

    public static final boolean zzc(String str) {
        if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgU)).booleanValue()) {
            return false;
        }
        Preconditions.checkNotNull(str);
        if (str.length() > ((Integer) zzbgq.zzc().zzb(zzblj.zzgW)).intValue()) {
            zzciz.zze("H5 GMSG exceeds max length");
            return false;
        }
        Uri parse = Uri.parse(str);
        return "gmsg".equals(parse.getScheme()) && "mobileads.google.com".equals(parse.getHost()) && "/h5ads".equals(parse.getPath());
    }

    private final void zzd() {
        if (this.zzc == null) {
            this.zzc = zzbgo.zza().zzk(this.zza, new zzbxe(), this.zzb);
        }
    }

    public final void zza() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgU)).booleanValue()) {
            zzd();
            zzbsr zzbsrVar = this.zzc;
            if (zzbsrVar != null) {
                try {
                    zzbsrVar.zze();
                } catch (RemoteException e) {
                    zzciz.zzl("#007 Could not call remote method.", e);
                }
            }
        }
    }

    public final boolean zzb(String str) {
        if (!zzc(str)) {
            return false;
        }
        zzd();
        zzbsr zzbsrVar = this.zzc;
        if (zzbsrVar == null) {
            return false;
        }
        try {
            zzbsrVar.zzf(str);
            return true;
        } catch (RemoteException e) {
            zzciz.zzl("#007 Could not call remote method.", e);
            return true;
        }
    }
}
