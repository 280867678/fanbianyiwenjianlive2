package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzfqa {
    public final String zza;
    public final zzfpy zzb;
    public zzfpy zzc;

    public /* synthetic */ zzfqa(String str, zzfpz zzfpzVar) {
        zzfpy zzfpyVar = new zzfpy(null);
        this.zzb = zzfpyVar;
        this.zzc = zzfpyVar;
        if (str != null) {
            this.zza = str;
            return;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzfpy zzfpyVar = this.zzb.zzb;
        String str = "";
        while (zzfpyVar != null) {
            Object obj = zzfpyVar.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String deepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
            }
            zzfpyVar = zzfpyVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzfqa zza(@CheckForNull Object obj) {
        zzfpy zzfpyVar = new zzfpy(null);
        this.zzc.zzb = zzfpyVar;
        this.zzc = zzfpyVar;
        zzfpyVar.zza = obj;
        return this;
    }
}
