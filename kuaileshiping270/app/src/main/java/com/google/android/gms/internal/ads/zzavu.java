package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzavu implements zzavw {
    public final byte[] zza;
    public Uri zzb;
    public int zzc;
    public int zzd;

    public zzavu(byte[] bArr) {
        if (bArr != null) {
            zzawm.zzc(bArr.length > 0);
            this.zza = bArr;
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final int zza(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.zzd;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(this.zza, this.zzc, bArr, i, min);
        this.zzc += min;
        this.zzd -= min;
        return min;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final long zzb(zzavy zzavyVar) throws IOException {
        this.zzb = zzavyVar.zza;
        long j = zzavyVar.zzc;
        int i = (int) j;
        this.zzc = i;
        long j2 = zzavyVar.zzd;
        int length = (int) (j2 == -1 ? this.zza.length - j : j2);
        this.zzd = length;
        if (length > 0 && i + length <= this.zza.length) {
            return length;
        }
        int length2 = this.zza.length;
        StringBuilder sb = new StringBuilder(77);
        sb.append("Unsatisfiable range: [");
        sb.append(i);
        sb.append(", ");
        sb.append(j2);
        sb.append("], length: ");
        sb.append(length2);
        throw new IOException(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final Uri zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final void zzd() throws IOException {
        this.zzb = null;
    }
}
