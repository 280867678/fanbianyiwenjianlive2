package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes6.dex */
public class zzau {
    public final Uri zza;
    public final List zze;
    public final zzfss<zzax> zzg;
    @Deprecated
    public final List zzh;
    @Nullable
    public final Object zzi;
    @Nullable
    public final String zzb = null;
    @Nullable
    public final zzao zzc = null;
    @Nullable
    public final zzae zzd = null;
    @Nullable
    public final String zzf = null;

    public /* synthetic */ zzau(Uri uri, String str, zzao zzaoVar, zzae zzaeVar, List list, String str2, zzfss zzfssVar, Object obj, zzat zzatVar) {
        this.zza = uri;
        this.zze = list;
        this.zzg = zzfssVar;
        zzfsp zzi = zzfss.zzi();
        if (zzfssVar.size() <= 0) {
            this.zzh = zzi.zzf();
            this.zzi = null;
            return;
        }
        zzax zzaxVar = (zzax) zzfssVar.get(0);
        throw null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzau)) {
            return false;
        }
        zzau zzauVar = (zzau) obj;
        if (this.zza.equals(zzauVar.zza)) {
            String str = zzauVar.zzb;
            if (zzfn.zzP(null, null)) {
                zzao zzaoVar = zzauVar.zzc;
                if (zzfn.zzP(null, null)) {
                    zzae zzaeVar = zzauVar.zzd;
                    if (zzfn.zzP(null, null) && this.zze.equals(zzauVar.zze)) {
                        String str2 = zzauVar.zzf;
                        if (zzfn.zzP(null, null) && this.zzg.equals(zzauVar.zzg)) {
                            Object obj2 = zzauVar.zzi;
                            if (zzfn.zzP(null, null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.zza.hashCode() * 923521) + this.zze.hashCode()) * 961) + this.zzg.hashCode()) * 31;
    }
}
