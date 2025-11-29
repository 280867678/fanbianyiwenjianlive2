package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzbj;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public abstract class ea {

    /* renamed from: a  reason: collision with root package name */
    String f6475a;

    /* renamed from: b  reason: collision with root package name */
    int f6476b;

    /* renamed from: c  reason: collision with root package name */
    Boolean f6477c;

    /* renamed from: d  reason: collision with root package name */
    Boolean f6478d;
    Long e;
    Long f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ea(String str, int i) {
        this.f6475a = str;
        this.f6476b = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public static Boolean a(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int a();

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public static Boolean a(String str, zzbj.zzf zzfVar, w3 w3Var) {
        String str2;
        List<String> list;
        a0.a(zzfVar);
        if (str == null || !zzfVar.zza() || zzfVar.n() == zzbj.zzf.zzb.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        if (zzfVar.n() == zzbj.zzf.zzb.IN_LIST) {
            if (zzfVar.v() == 0) {
                return null;
            }
        } else if (!zzfVar.o()) {
            return null;
        }
        zzbj.zzf.zzb n = zzfVar.n();
        boolean r = zzfVar.r();
        if (r || n == zzbj.zzf.zzb.REGEXP || n == zzbj.zzf.zzb.IN_LIST) {
            str2 = zzfVar.p();
        } else {
            str2 = zzfVar.p().toUpperCase(Locale.ENGLISH);
        }
        if (zzfVar.v() == 0) {
            list = null;
        } else {
            list = zzfVar.s();
            if (!r) {
                ArrayList arrayList = new ArrayList(list.size());
                for (String str3 : list) {
                    arrayList.add(str3.toUpperCase(Locale.ENGLISH));
                }
                list = Collections.unmodifiableList(arrayList);
            }
        }
        return a(str, n, r, str2, list, n == zzbj.zzf.zzb.REGEXP ? str2 : null, w3Var);
    }

    private static Boolean a(String str, zzbj.zzf.zzb zzbVar, boolean z, String str2, List<String> list, String str3, w3 w3Var) {
        if (str == null) {
            return null;
        }
        if (zzbVar == zzbj.zzf.zzb.IN_LIST) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && zzbVar != zzbj.zzf.zzb.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (aa.f6426a[zzbVar.ordinal()]) {
            case 1:
                try {
                    return Boolean.valueOf(Pattern.compile(str3, z ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (w3Var != null) {
                        w3Var.x().a("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean a(long j, zzbj.zzd zzdVar) {
        try {
            return a(new BigDecimal(j), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean a(double d2, zzbj.zzd zzdVar) {
        try {
            return a(new BigDecimal(d2), zzdVar, Math.ulp(d2));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean a(String str, zzbj.zzd zzdVar) {
        if (!p9.a(str)) {
            return null;
        }
        try {
            return a(new BigDecimal(str), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0085, code lost:
        if (r2 != null) goto L_0x0087;
     */
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Boolean a(java.math.BigDecimal r9, com.google.android.gms.internal.measurement.zzbj.zzd r10, double r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.ea.a(java.math.BigDecimal, com.google.android.gms.internal.measurement.zzbj$zzd, double):java.lang.Boolean");
    }
}
