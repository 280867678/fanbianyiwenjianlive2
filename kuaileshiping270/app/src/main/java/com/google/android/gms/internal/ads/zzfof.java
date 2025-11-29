package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.Sonic;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class zzfof {
    public static final HashMap<String, Class<?>> zza = new HashMap<>();
    public final Context zzb;
    public final zzfog zzc;
    public final zzfmh zzd;
    public final zzfmc zze;
    @Nullable
    public zzfnu zzf;
    public final Object zzg = new Object();

    public zzfof(@NonNull Context context, @NonNull zzfog zzfogVar, @NonNull zzfmh zzfmhVar, @NonNull zzfmc zzfmcVar) {
        this.zzb = context;
        this.zzc = zzfogVar;
        this.zzd = zzfmhVar;
        this.zze = zzfmcVar;
    }

    private final synchronized Class<?> zzd(@NonNull zzfnv zzfnvVar) throws zzfoe {
        String zzk = zzfnvVar.zza().zzk();
        Class<?> cls = zza.get(zzk);
        if (cls != null) {
            return cls;
        }
        try {
            if (this.zze.zza(zzfnvVar.zzc())) {
                try {
                    File zzb = zzfnvVar.zzb();
                    if (!zzb.exists()) {
                        zzb.mkdirs();
                    }
                    Class<?> loadClass = new DexClassLoader(zzfnvVar.zzc().getAbsolutePath(), zzb.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    zza.put(zzk, loadClass);
                    return loadClass;
                } catch (ClassNotFoundException | IllegalArgumentException | SecurityException e) {
                    throw new zzfoe(2008, e);
                }
            } else {
                throw new zzfoe(2026, "VM did not pass signature verification");
            }
        } catch (GeneralSecurityException e2) {
            throw new zzfoe(2026, e2);
        }
    }

    @Nullable
    public final zzfmk zza() {
        zzfnu zzfnuVar;
        synchronized (this.zzg) {
            zzfnuVar = this.zzf;
        }
        return zzfnuVar;
    }

    @Nullable
    public final zzfnv zzb() {
        synchronized (this.zzg) {
            zzfnu zzfnuVar = this.zzf;
            if (zzfnuVar == null) {
                return null;
            }
            return zzfnuVar.zzf();
        }
    }

    public final boolean zzc(@NonNull zzfnv zzfnvVar) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzfnu zzfnuVar = new zzfnu(zzd(zzfnvVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzfnvVar.zze(), null, new Bundle(), 2), zzfnvVar, this.zzc, this.zzd);
                if (zzfnuVar.zzh()) {
                    int zze = zzfnuVar.zze();
                    if (zze == 0) {
                        synchronized (this.zzg) {
                            zzfnu zzfnuVar2 = this.zzf;
                            if (zzfnuVar2 != null) {
                                try {
                                    zzfnuVar2.zzg();
                                } catch (zzfoe e) {
                                    this.zzd.zzc(e.zza(), -1L, e);
                                }
                            }
                            this.zzf = zzfnuVar;
                        }
                        this.zzd.zzd(3000, System.currentTimeMillis() - currentTimeMillis);
                        return true;
                    }
                    StringBuilder sb = new StringBuilder(15);
                    sb.append("ci: ");
                    sb.append(zze);
                    throw new zzfoe(4001, sb.toString());
                }
                throw new zzfoe((int) Sonic.AMDF_FREQUENCY, "init failed");
            } catch (Exception e2) {
                throw new zzfoe(2004, e2);
            }
        } catch (zzfoe e3) {
            this.zzd.zzc(e3.zza(), System.currentTimeMillis() - currentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzc(4010, System.currentTimeMillis() - currentTimeMillis, e4);
            return false;
        }
    }
}
