package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes6.dex */
public final class zzcmc implements zzavw {
    @Nullable
    public final zzawl<zzavw> zza;
    public final Context zzb;
    public final zzavw zzc;
    public final String zzd;
    public final int zze;
    public InputStream zzg;
    public boolean zzh;
    public Uri zzi;
    public volatile zzbak zzj;
    public final zzcml zzr;
    public boolean zzk = false;
    public boolean zzl = false;
    public boolean zzm = false;
    public boolean zzn = false;
    public long zzo = 0;
    public final AtomicLong zzq = new AtomicLong(-1);
    public zzfxa<Long> zzp = null;
    public final boolean zzf = ((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue();

    /* JADX WARN: Multi-variable type inference failed */
    public zzcmc(Context context, Context context2, zzavw zzavwVar, String str, int i, zzawl<zzavw> zzawlVar, zzcml zzcmlVar) {
        this.zzb = context;
        this.zzc = context2;
        this.zza = i;
        this.zzr = zzawlVar;
        this.zzd = zzavwVar;
        this.zze = str;
    }

    private final void zzl(zzavy zzavyVar) {
        zzawl<zzavw> zzawlVar = this.zza;
        if (zzawlVar != null) {
            ((zzcmn) zzawlVar).zzk(this, zzavyVar);
        }
    }

    private final boolean zzm() {
        if (!this.zzf) {
            return false;
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzcS)).booleanValue() && !this.zzm) {
            return true;
        }
        return ((Boolean) zzbgq.zzc().zzb(zzblj.zzcT)).booleanValue() && !this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final int zza(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        zzawl<zzavw> zzawlVar;
        if (this.zzh) {
            InputStream inputStream = this.zzg;
            if (inputStream != null) {
                i3 = inputStream.read(bArr, i, i2);
            } else {
                i3 = this.zzc.zza(bArr, i, i2);
            }
            if ((!this.zzf || this.zzg != null) && (zzawlVar = this.zza) != null) {
                ((zzcmn) zzawlVar).zzW(this, i3);
            }
            return i3;
        }
        throw new IOException("Attempt to read closed CacheDataSource.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ea  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.StringBuilder] */
    @Override // com.google.android.gms.internal.ads.zzavw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zzb(com.google.android.gms.internal.ads.zzavy r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcmc.zzb(com.google.android.gms.internal.ads.zzavy):long");
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final Uri zzc() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final void zzd() throws IOException {
        if (this.zzh) {
            this.zzh = false;
            this.zzi = null;
            InputStream inputStream = this.zzg;
            if (inputStream != null) {
                IOUtils.closeQuietly(inputStream);
                this.zzg = null;
                return;
            }
            this.zzc.zzd();
            return;
        }
        throw new IOException("Attempt to close an already closed CacheDataSource.");
    }

    public final long zze() {
        return this.zzo;
    }

    public final long zzf() {
        if (this.zzj == null) {
            return -1L;
        }
        if (this.zzq.get() != -1) {
            return this.zzq.get();
        }
        synchronized (this) {
            if (this.zzp == null) {
                this.zzp = zzcjm.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzcmb
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzcmc.this.zzg();
                    }
                });
            }
        }
        if (!this.zzp.isDone()) {
            return -1L;
        }
        try {
            this.zzq.compareAndSet(-1L, this.zzp.get().longValue());
            return this.zzq.get();
        } catch (InterruptedException | ExecutionException unused) {
            return -1L;
        }
    }

    public final /* synthetic */ Long zzg() throws Exception {
        return Long.valueOf(zzt.zzc().zza(this.zzj));
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return this.zzn;
    }

    public final boolean zzj() {
        return this.zzm;
    }

    public final boolean zzk() {
        return this.zzl;
    }
}
