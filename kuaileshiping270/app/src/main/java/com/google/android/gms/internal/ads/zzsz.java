package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public final class zzsz extends zzdf {
    public final AssetManager zza;
    @Nullable
    public Uri zzb;
    @Nullable
    public InputStream zzc;
    public long zzd;
    public boolean zze;

    public zzsz(Context context) {
        super(false);
        this.zza = context.getAssets();
    }

    @Override // com.google.android.gms.internal.ads.zzdg
    public final int zzg(byte[] bArr, int i, int i2) throws zzsy {
        if (i2 == 0) {
            return 0;
        }
        long j = this.zzd;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new zzsy(e, 2000);
            }
        }
        InputStream inputStream = this.zzc;
        int i3 = zzfn.zza;
        int read = inputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.zzd;
        if (j2 != -1) {
            this.zzd = j2 - read;
        }
        zzc(read);
        return read;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final long zzh(zzdm zzdmVar) throws zzsy {
        try {
            Uri uri = zzdmVar.zza;
            this.zzb = uri;
            String path = uri.getPath();
            if (path != null) {
                if (path.startsWith("/android_asset/")) {
                    path = path.substring(15);
                } else if (path.startsWith("/")) {
                    path = path.substring(1);
                }
                zze(zzdmVar);
                InputStream open = this.zza.open(path, 1);
                this.zzc = open;
                if (open.skip(zzdmVar.zzf) >= zzdmVar.zzf) {
                    long j = zzdmVar.zzg;
                    if (j != -1) {
                        this.zzd = j;
                    } else {
                        long available = this.zzc.available();
                        this.zzd = available;
                        if (available == 2147483647L) {
                            this.zzd = -1L;
                        }
                    }
                    this.zze = true;
                    zzf(zzdmVar);
                    return this.zzd;
                }
                throw new zzsy(null, 2008);
            }
            throw null;
        } catch (zzsy e) {
            throw e;
        } catch (IOException e2) {
            throw new zzsy(e2, true != (e2 instanceof FileNotFoundException) ? 2000 : 2005);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    @Nullable
    public final Uri zzi() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final void zzj() throws zzsy {
        this.zzb = null;
        try {
            try {
                InputStream inputStream = this.zzc;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.zzc = null;
                if (this.zze) {
                    this.zze = false;
                    zzd();
                }
            } catch (IOException e) {
                throw new zzsy(e, 2000);
            }
        } catch (Throwable th) {
            this.zzc = null;
            if (this.zze) {
                this.zze = false;
                zzd();
            }
            throw th;
        }
    }
}
