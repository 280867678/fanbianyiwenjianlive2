package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public abstract class zzgpj {
    public static zzgpj zzb(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            return new zzgpe(cls.getSimpleName());
        }
        return new zzgpg(cls.getSimpleName());
    }

    public abstract void zza(String str);
}
