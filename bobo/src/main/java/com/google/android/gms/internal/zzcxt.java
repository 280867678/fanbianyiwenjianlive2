package com.google.android.gms.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zzu;
import com.google.android.gms.common.util.zzy;
import java.util.HashMap;
import java.util.Map;

public final class zzcxt {
    private static boolean DEBUG = false;
    private static String TAG = "WakeLock";
    private static String zzkcd = "*gcore*:";
    private final Context mContext;
    private final String zzgdn;
    private final String zzgdp;
    private final PowerManager.WakeLock zzkce;
    private WorkSource zzkcf;
    private final int zzkcg;
    private final String zzkch;
    private boolean zzkci;
    private final Map<String, Integer[]> zzkcj;
    private int zzkck;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public zzcxt(Context context, int i, String str) {
        this(context, 1, str, null, context == null ? null : context.getPackageName());
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private zzcxt(Context context, int i, String str, String str2, String str3) {
        this(context, 1, str, null, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private zzcxt(Context context, int i, String str, String str2, String str3, String str4) {
        this.zzkci = true;
        this.zzkcj = new HashMap();
        zzbq.zzh(str, "Wake lock name can NOT be empty");
        this.zzkcg = i;
        this.zzkch = null;
        this.zzgdp = null;
        this.mContext = context.getApplicationContext();
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String valueOf = String.valueOf(zzkcd);
            String valueOf2 = String.valueOf(str);
            this.zzgdn = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        } else {
            this.zzgdn = str;
        }
        this.zzkce = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (zzy.zzcy(this.mContext)) {
            this.zzkcf = zzy.zzaa(context, zzu.zzgs(str3) ? context.getPackageName() : str3);
            WorkSource workSource = this.zzkcf;
            if (workSource != null && zzy.zzcy(this.mContext)) {
                WorkSource workSource2 = this.zzkcf;
                if (workSource2 != null) {
                    workSource2.add(workSource);
                } else {
                    this.zzkcf = workSource;
                }
                try {
                    this.zzkce.setWorkSource(this.zzkcf);
                } catch (IllegalArgumentException e) {
                    Log.wtf(TAG, e.toString());
                }
            }
        }
    }

    private final String zzkz(String str) {
        if (!this.zzkci) {
            return this.zzkch;
        }
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return this.zzkch;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004d, code lost:
        if (r13 == false) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (r11.zzkck == 0) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0057, code lost:
        com.google.android.gms.common.stats.zze.zzamf();
        com.google.android.gms.common.stats.zze.zza(r11.mContext, com.google.android.gms.common.stats.zzc.zza(r11.zzkce, r4), 7, r11.zzgdn, r4, null, r11.zzkcg, com.google.android.gms.common.util.zzy.zzb(r11.zzkcf), 1000);
        r11.zzkck++;
     */
    public final void acquire(long j) {
        String zzkz = zzkz(null);
        synchronized (this) {
            boolean z = false;
            if ((!this.zzkcj.isEmpty() || this.zzkck > 0) && !this.zzkce.isHeld()) {
                this.zzkcj.clear();
                this.zzkck = 0;
            }
            if (this.zzkci) {
                Integer[] numArr = this.zzkcj.get(zzkz);
                if (numArr == null) {
                    this.zzkcj.put(zzkz, new Integer[]{1});
                    z = true;
                } else {
                    numArr[0] = Integer.valueOf(numArr[0].intValue() + 1);
                }
            }
            if (!this.zzkci) {
            }
        }
        this.zzkce.acquire(1000);
    }

    public final boolean isHeld() {
        return this.zzkce.isHeld();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0033, code lost:
        if (r1 == false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003b, code lost:
        if (r10.zzkck == 1) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003d, code lost:
        com.google.android.gms.common.stats.zze.zzamf();
        com.google.android.gms.common.stats.zze.zza(r10.mContext, com.google.android.gms.common.stats.zzc.zza(r10.zzkce, r5), 8, r10.zzgdn, r5, null, r10.zzkcg, com.google.android.gms.common.util.zzy.zzb(r10.zzkcf));
        r10.zzkck--;
     */
    public final void release() {
        String zzkz = zzkz(null);
        synchronized (this) {
            if (this.zzkci) {
                Integer[] numArr = this.zzkcj.get(zzkz);
                boolean z = false;
                if (numArr != null) {
                    if (numArr[0].intValue() == 1) {
                        this.zzkcj.remove(zzkz);
                        z = true;
                    } else {
                        numArr[0] = Integer.valueOf(numArr[0].intValue() - 1);
                    }
                }
            }
            if (!this.zzkci) {
            }
        }
        try {
            this.zzkce.release();
        } catch (RuntimeException unused) {
        }
    }

    public final void setReferenceCounted(boolean z) {
        this.zzkce.setReferenceCounted(false);
        this.zzkci = false;
    }
}
