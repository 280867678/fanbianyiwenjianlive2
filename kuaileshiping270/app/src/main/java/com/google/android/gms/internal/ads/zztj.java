package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.model.DataUrlLoader;
import java.io.IOException;
import java.net.URLDecoder;

/* loaded from: classes6.dex */
public final class zztj extends zzdf {
    @Nullable
    public zzdm zza;
    @Nullable
    public byte[] zzb;
    public int zzc;
    public int zzd;

    public zztj() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.zzdg
    public final int zzg(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.zzd;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(zzfn.zzC(this.zzb), this.zzc, bArr, i, min);
        this.zzc += min;
        this.zzd -= min;
        zzc(min);
        return min;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final long zzh(zzdm zzdmVar) throws IOException {
        zze(zzdmVar);
        this.zza = zzdmVar;
        Uri uri = zzdmVar.zza;
        String scheme = uri.getScheme();
        boolean equals = "data".equals(scheme);
        String valueOf = String.valueOf(scheme);
        zzdy.zze(equals, valueOf.length() != 0 ? "Unsupported scheme: ".concat(valueOf) : new String("Unsupported scheme: "));
        String[] zzac = zzfn.zzac(uri.getSchemeSpecificPart(), ",");
        if (zzac.length == 2) {
            String str = zzac[1];
            if (zzac[0].contains(DataUrlLoader.BASE64_TAG)) {
                try {
                    this.zzb = Base64.decode(str, 0);
                } catch (IllegalArgumentException e) {
                    String valueOf2 = String.valueOf(str);
                    throw zzbj.zzb(valueOf2.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(valueOf2) : new String("Error while parsing Base64 encoded string: "), e);
                }
            } else {
                this.zzb = zzfn.zzW(URLDecoder.decode(str, zzfpt.zza.name()));
            }
            long j = zzdmVar.zzf;
            int length = this.zzb.length;
            if (j <= length) {
                int i = (int) j;
                this.zzc = i;
                int i2 = length - i;
                this.zzd = i2;
                long j2 = zzdmVar.zzg;
                if (j2 != -1) {
                    this.zzd = (int) Math.min(i2, j2);
                }
                zzf(zzdmVar);
                long j3 = zzdmVar.zzg;
                return j3 != -1 ? j3 : this.zzd;
            }
            this.zzb = null;
            throw new zzdj(2008);
        }
        String valueOf3 = String.valueOf(uri);
        String.valueOf(valueOf3).length();
        throw zzbj.zzb("Unexpected URI format: ".concat(String.valueOf(valueOf3)), null);
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    @Nullable
    public final Uri zzi() {
        zzdm zzdmVar = this.zza;
        if (zzdmVar != null) {
            return zzdmVar.zza;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final void zzj() {
        if (this.zzb != null) {
            this.zzb = null;
            zzd();
        }
        this.zza = null;
    }
}
