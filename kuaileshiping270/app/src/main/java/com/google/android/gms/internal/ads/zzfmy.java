package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.util.VisibleForTesting;

@VisibleForTesting
/* loaded from: classes6.dex */
public final class zzfmy implements zzfmz {
    public static final zzajp zza;

    static {
        zzaiz zza2 = zzajp.zza();
        zza2.zzt(ExifInterface.LONGITUDE_EAST);
        zza = zza2.zzah();
    }

    @Override // com.google.android.gms.internal.ads.zzfmz
    public final zzajp zza() {
        return zza;
    }
}
