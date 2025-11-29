package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaug {
    public final zzarj[] zza;
    public final zzark zzb;
    public zzarj zzc;

    public zzaug(zzarj[] zzarjVarArr, zzark zzarkVar) {
        this.zza = zzarjVarArr;
        this.zzb = zzarkVar;
    }

    public final void zza() {
        if (this.zzc != null) {
            this.zzc = null;
        }
    }

    public final zzarj zzb(zzari zzariVar, Uri uri) throws IOException, InterruptedException {
        zzarj zzarjVar = this.zzc;
        if (zzarjVar != null) {
            return zzarjVar;
        }
        zzarj[] zzarjVarArr = this.zza;
        int length = zzarjVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            zzarj zzarjVar2 = zzarjVarArr[i];
            try {
            } catch (EOFException unused) {
            } catch (Throwable th) {
                zzariVar.zze();
                throw th;
            }
            if (zzarjVar2.zzg(zzariVar)) {
                this.zzc = zzarjVar2;
                zzariVar.zze();
                break;
            }
            continue;
            zzariVar.zze();
            i++;
        }
        zzarj zzarjVar3 = this.zzc;
        if (zzarjVar3 != null) {
            zzarjVar3.zzd(this.zzb);
            return this.zzc;
        }
        String zzk = zzaxb.zzk(this.zza);
        StringBuilder sb = new StringBuilder(zzk.length() + 58);
        sb.append("None of the available extractors (");
        sb.append(zzk);
        sb.append(") could read the stream.");
        throw new zzave(sb.toString(), uri);
    }
}
