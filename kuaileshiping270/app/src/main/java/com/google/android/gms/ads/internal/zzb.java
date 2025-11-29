package com.google.android.gms.ads.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zzt;
import com.google.android.gms.internal.ads.zzcde;
import com.google.android.gms.internal.ads.zzcgf;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
/* loaded from: classes6.dex */
public final class zzb {
    public final Context zza;
    public boolean zzb;
    @Nullable
    public final zzcgf zzc;
    public final zzcde zzd = new zzcde(false, Collections.emptyList());

    public zzb(Context context, @Nullable zzcgf zzcgfVar, @Nullable zzcde zzcdeVar) {
        this.zza = context;
        this.zzc = zzcgfVar;
    }

    private final boolean zzd() {
        zzcgf zzcgfVar = this.zzc;
        return (zzcgfVar != null && zzcgfVar.zza().zzf) || this.zzd.zza;
    }

    public final void zza() {
        this.zzb = true;
    }

    public final void zzb(@Nullable String str) {
        List<String> list;
        if (zzd()) {
            if (str == null) {
                str = "";
            }
            zzcgf zzcgfVar = this.zzc;
            if (zzcgfVar != null) {
                zzcgfVar.zzd(str, null, 3);
                return;
            }
            zzcde zzcdeVar = this.zzd;
            if (zzcdeVar.zza && (list = zzcdeVar.zzb) != null) {
                for (String str2 : list) {
                    if (!TextUtils.isEmpty(str2)) {
                        String replace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                        zzt.zzp();
                        zzt.zzO(this.zza, "", replace);
                    }
                }
            }
        }
    }

    public final boolean zzc() {
        return !zzd() || this.zzb;
    }
}
