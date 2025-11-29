package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzanz {
    public static final String zza = "zzanz";
    public final zzams zzb;
    public final String zzc;
    public final String zzd;
    public final Class<?>[] zzf;
    public volatile Method zze = null;
    public final CountDownLatch zzg = new CountDownLatch(1);

    public zzanz(zzams zzamsVar, String str, String str2, Class<?>... clsArr) {
        this.zzb = zzamsVar;
        this.zzc = str;
        this.zzd = str2;
        this.zzf = clsArr;
        zzamsVar.zzk().submit(new zzany(this));
    }

    public static /* bridge */ /* synthetic */ void zzb(zzanz zzanzVar) {
        CountDownLatch countDownLatch;
        Class loadClass;
        try {
            loadClass = zzanzVar.zzb.zzi().loadClass(zzanzVar.zzc(zzanzVar.zzb.zzu(), zzanzVar.zzc));
        } catch (zzalx | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException unused) {
        } catch (NullPointerException unused2) {
            countDownLatch = zzanzVar.zzg;
        } catch (Throwable th) {
            zzanzVar.zzg.countDown();
            throw th;
        }
        if (loadClass == null) {
            countDownLatch = zzanzVar.zzg;
        } else {
            zzanzVar.zze = loadClass.getMethod(zzanzVar.zzc(zzanzVar.zzb.zzu(), zzanzVar.zzd), zzanzVar.zzf);
            if (zzanzVar.zze == null) {
                countDownLatch = zzanzVar.zzg;
            }
            countDownLatch = zzanzVar.zzg;
        }
        countDownLatch.countDown();
    }

    private final String zzc(byte[] bArr, String str) throws zzalx, UnsupportedEncodingException {
        return new String(this.zzb.zze().zzb(bArr, str), "UTF-8");
    }

    public final Method zza() {
        if (this.zze != null) {
            return this.zze;
        }
        try {
            if (!this.zzg.await(2L, TimeUnit.SECONDS)) {
                return null;
            }
            return this.zze;
        } catch (InterruptedException unused) {
            return null;
        }
    }
}
