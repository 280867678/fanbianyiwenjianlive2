package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@Deprecated
/* loaded from: classes6.dex */
public final class zzblp {
    public static final void zza(zzblo zzbloVar, @Nullable zzblm zzblmVar) {
        if (zzblmVar.zza() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        } else if (!TextUtils.isEmpty(zzblmVar.zzb())) {
            zzbloVar.zzd(zzblmVar.zza(), zzblmVar.zzb(), zzblmVar.zzc(), zzblmVar.zzd());
        } else {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
    }
}
