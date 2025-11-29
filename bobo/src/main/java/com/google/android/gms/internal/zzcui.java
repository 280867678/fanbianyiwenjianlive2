package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.UserManager;
import android.support.v4.content.PermissionChecker;

public abstract class zzcui<T> {
    private static Context zzair = null;
    private static boolean zzcek = false;
    private static final Object zzjwy = new Object();
    private static Boolean zzjwz = null;
    private final zzcup zzjxa;
    final String zzjxb;
    private final String zzjxc;
    private final T zzjxd;
    private T zzjxe;

    private zzcui(zzcup zzcup, String str, T t) {
        this.zzjxe = null;
        if (zzcup.zza(zzcup) == null && zzcup.zzb(zzcup) == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        } else if (zzcup.zza(zzcup) == null || zzcup.zzb(zzcup) == null) {
            this.zzjxa = zzcup;
            String valueOf = String.valueOf(zzcup.zzc(zzcup));
            String valueOf2 = String.valueOf(str);
            this.zzjxc = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            String valueOf3 = String.valueOf(zzcup.zzd(zzcup));
            String valueOf4 = String.valueOf(str);
            this.zzjxb = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
            this.zzjxd = t;
        } else {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
    }

    /* synthetic */ zzcui(zzcup zzcup, String str, Object obj, zzcum zzcum) {
        this(zzcup, str, obj);
    }

    /* access modifiers changed from: private */
    public static zzcui<String> zza(zzcup zzcup, String str, String str2) {
        return new zzcun(zzcup, str, str2);
    }

    private static <V> V zza(zzcuo<V> zzcuo) {
        long clearCallingIdentity;
        try {
            return zzcuo.zzbct();
        } catch (SecurityException unused) {
            clearCallingIdentity = Binder.clearCallingIdentity();
            V zzbct = zzcuo.zzbct();
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return zzbct;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @TargetApi(24)
    private final T zzbcp() {
        if (!zzg("gms:phenotype:phenotype_flag:debug_bypass_phenotype", false)) {
            if (zzcup.zzb(this.zzjxa) != null) {
                String str = (String) zza(new zzcuj(this, zzctv.zza(zzair.getContentResolver(), zzcup.zzb(this.zzjxa))));
                if (str != null) {
                    return zzkt(str);
                }
            } else if (zzcup.zza(this.zzjxa) == null || (Build.VERSION.SDK_INT >= 24 && !zzair.isDeviceProtectedStorage() && !((UserManager) zzair.getSystemService(UserManager.class)).isUserUnlocked())) {
                return null;
            } else {
                SharedPreferences sharedPreferences = zzair.getSharedPreferences(zzcup.zza(this.zzjxa), 0);
                if (sharedPreferences.contains(this.zzjxb)) {
                    return zzb(sharedPreferences);
                }
            }
        }
        return null;
    }

    private final T zzbcq() {
        String str;
        if (zzcup.zzf(this.zzjxa) || !zzbcr() || (str = (String) zza(new zzcuk(this))) == null) {
            return null;
        }
        return zzkt(str);
    }

    private static boolean zzbcr() {
        if (zzjwz == null) {
            Context context = zzair;
            boolean z = false;
            if (context == null) {
                return false;
            }
            if (PermissionChecker.checkCallingOrSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0) {
                z = true;
            }
            zzjwz = Boolean.valueOf(z);
        }
        return zzjwz.booleanValue();
    }

    public static void zzdz(Context context) {
        if (zzair == null) {
            synchronized (zzjwy) {
                if (Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                }
                if (zzair != context) {
                    zzjwz = null;
                }
                zzair = context;
            }
            zzcek = false;
        }
    }

    static boolean zzg(String str, boolean z) {
        if (zzbcr()) {
            return ((Boolean) zza(new zzcul(str, false))).booleanValue();
        }
        return false;
    }

    public final T get() {
        if (zzair != null) {
            if (zzcup.zze(this.zzjxa)) {
                T zzbcq = zzbcq();
                if (zzbcq != null) {
                    return zzbcq;
                }
                T zzbcp = zzbcp();
                if (zzbcp != null) {
                    return zzbcp;
                }
            } else {
                T zzbcp2 = zzbcp();
                if (zzbcp2 != null) {
                    return zzbcp2;
                }
                T zzbcq2 = zzbcq();
                if (zzbcq2 != null) {
                    return zzbcq2;
                }
            }
            return this.zzjxd;
        }
        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
    }

    public abstract T zzb(SharedPreferences sharedPreferences);

    /* access modifiers changed from: package-private */
    public final /* synthetic */ String zzbcs() {
        return zzdmf.zza(zzair.getContentResolver(), this.zzjxc, (String) null);
    }

    public abstract T zzkt(String str);
}
