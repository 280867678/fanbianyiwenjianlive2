package com.google.android.gms.internal;

import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zzs;
import java.util.HashSet;
import java.util.Set;

public final class zzard {
    private final zzaqc zzdoh;
    private volatile Boolean zzdvl;
    private String zzdvm;
    private Set<Integer> zzdvn;

    protected zzard(zzaqc zzaqc) {
        zzbq.checkNotNull(zzaqc);
        this.zzdoh = zzaqc;
    }

    public static boolean zzyq() {
        return zzarl.zzdvx.get().booleanValue();
    }

    public static int zzyr() {
        return zzarl.zzdwu.get().intValue();
    }

    public static long zzys() {
        return zzarl.zzdwf.get().longValue();
    }

    public static long zzyt() {
        return zzarl.zzdwi.get().longValue();
    }

    public static int zzyu() {
        return zzarl.zzdwk.get().intValue();
    }

    public static int zzyv() {
        return zzarl.zzdwl.get().intValue();
    }

    public static String zzyw() {
        return zzarl.zzdwn.get();
    }

    public static String zzyx() {
        return zzarl.zzdwm.get();
    }

    public static String zzyy() {
        return zzarl.zzdwo.get();
    }

    public static long zzza() {
        return zzarl.zzdxc.get().longValue();
    }

    public final boolean zzyp() {
        if (this.zzdvl == null) {
            synchronized (this) {
                if (this.zzdvl == null) {
                    ApplicationInfo applicationInfo = this.zzdoh.getContext().getApplicationInfo();
                    String zzamo = zzs.zzamo();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.zzdvl = Boolean.valueOf(str != null && str.equals(zzamo));
                    }
                    if ((this.zzdvl == null || !this.zzdvl.booleanValue()) && "com.google.android.gms.analytics".equals(zzamo)) {
                        this.zzdvl = Boolean.TRUE;
                    }
                    if (this.zzdvl == null) {
                        this.zzdvl = Boolean.TRUE;
                        this.zzdoh.zzwt().zzdy("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.zzdvl.booleanValue();
    }

    public final Set<Integer> zzyz() {
        String str;
        String str2 = zzarl.zzdwx.get();
        if (this.zzdvn == null || (str = this.zzdvm) == null || !str.equals(str2)) {
            String[] split = TextUtils.split(str2, ",");
            HashSet hashSet = new HashSet();
            for (String str3 : split) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str3)));
                } catch (NumberFormatException unused) {
                }
            }
            this.zzdvm = str2;
            this.zzdvn = hashSet;
        }
        return this.zzdvn;
    }
}
