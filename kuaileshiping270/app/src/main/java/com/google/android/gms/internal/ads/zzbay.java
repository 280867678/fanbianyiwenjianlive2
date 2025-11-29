package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzbay {
    public final zzbbc zza;
    @GuardedBy("this")
    public final zzbcl zzb;
    public final boolean zzc;

    public zzbay() {
        this.zzb = zzbcm.zzd();
        this.zzc = false;
        this.zza = new zzbbc();
    }

    public static zzbay zza() {
        return new zzbay();
    }

    private final synchronized String zzd(int i) {
        return String.format("id=%s,timestamp=%s,event=%s,data=%s\n", this.zzb.zzk(), Long.valueOf(zzt.zzA().elapsedRealtime()), Integer.valueOf(i - 1), Base64.encodeToString(this.zzb.zzah().zzar(), 3));
    }

    private final synchronized void zze(int i) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(externalStorageDirectory, "clearcut_events.txt"), true);
                try {
                    try {
                        fileOutputStream.write(zzd(i).getBytes());
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                            zze.zza("Could not close Clearcut output stream.");
                        }
                    } catch (IOException unused2) {
                        zze.zza("Could not write Clearcut to file.");
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                            zze.zza("Could not close Clearcut output stream.");
                        }
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused4) {
                        zze.zza("Could not close Clearcut output stream.");
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused5) {
                zze.zza("Could not find file for Clearcut");
            }
        }
    }

    private final synchronized void zzf(int i) {
        zzbcl zzbclVar = this.zzb;
        zzbclVar.zzd();
        List<String> zzb = zzblj.zzb();
        ArrayList arrayList = new ArrayList();
        for (String str : zzb) {
            for (String str2 : str.split(",")) {
                try {
                    arrayList.add(Long.valueOf(str2));
                } catch (NumberFormatException unused) {
                    zze.zza("Experiment ID is not a number");
                }
            }
        }
        zzbclVar.zzc(arrayList);
        zzbbb zzbbbVar = new zzbbb(this.zza, this.zzb.zzah().zzar(), null);
        int i2 = i - 1;
        zzbbbVar.zza(i2);
        zzbbbVar.zzb();
        String valueOf = String.valueOf(Integer.toString(i2, 10));
        zze.zza(valueOf.length() != 0 ? "Logging Event with event code : ".concat(valueOf) : new String("Logging Event with event code : "));
    }

    public final synchronized void zzb(zzbax zzbaxVar) {
        if (this.zzc) {
            try {
                zzbaxVar.zza(this.zzb);
            } catch (NullPointerException e) {
                zzt.zzo().zzs(e, "AdMobClearcutLogger.modify");
            }
        }
    }

    public final synchronized void zzc(int i) {
        if (this.zzc) {
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzdw)).booleanValue()) {
                zze(i);
            } else {
                zzf(i);
            }
        }
    }

    public zzbay(zzbbc zzbbcVar) {
        this.zzb = zzbcm.zzd();
        this.zza = zzbbcVar;
        this.zzc = ((Boolean) zzbgq.zzc().zzb(zzblj.zzdv)).booleanValue();
    }
}
