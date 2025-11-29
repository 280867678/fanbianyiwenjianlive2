package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzbv;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzv {

    /* renamed from: a */
    public String f22015a;

    /* renamed from: b */
    public int f22016b;

    /* renamed from: c */
    public Boolean f22017c;

    /* renamed from: d */
    public Boolean f22018d;

    /* renamed from: e */
    public Long f22019e;

    /* renamed from: f */
    public Long f22020f;

    public zzv(String str, int i) {
        this.f22015a = str;
        this.f22016b = i;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static Boolean m21938a(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* renamed from: a */
    public abstract int mo21941a();

    /* renamed from: b */
    public abstract boolean mo21933b();

    /* renamed from: c */
    public abstract boolean mo21932c();

    @VisibleForTesting
    /* renamed from: a */
    public static Boolean m21935a(String str, zzbv.zzf zzfVar, zzex zzexVar) {
        String str2;
        List<String> list;
        Preconditions.m24858a(zzfVar);
        if (str == null || !zzfVar.m24490b() || zzfVar.m24489o() == zzbv.zzf.zzb.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        if (zzfVar.m24489o() == zzbv.zzf.zzb.IN_LIST) {
            if (zzfVar.m24483u() == 0) {
                return null;
            }
        } else if (!zzfVar.m24488p()) {
            return null;
        }
        zzbv.zzf.zzb o = zzfVar.m24489o();
        boolean s = zzfVar.m24485s();
        if (s || o == zzbv.zzf.zzb.REGEXP || o == zzbv.zzf.zzb.IN_LIST) {
            str2 = zzfVar.m24487q();
        } else {
            str2 = zzfVar.m24487q().toUpperCase(Locale.ENGLISH);
        }
        String str3 = str2;
        if (zzfVar.m24483u() == 0) {
            list = null;
        } else {
            List<String> t = zzfVar.m24484t();
            if (!s) {
                ArrayList arrayList = new ArrayList(t.size());
                for (String str4 : t) {
                    arrayList.add(str4.toUpperCase(Locale.ENGLISH));
                }
                t = Collections.unmodifiableList(arrayList);
            }
            list = t;
        }
        return m21936a(str, o, s, str3, list, o == zzbv.zzf.zzb.REGEXP ? str3 : null, zzexVar);
    }

    /* renamed from: a */
    public static Boolean m21936a(String str, zzbv.zzf.zzb zzbVar, boolean z, String str2, List<String> list, String str3, zzex zzexVar) {
        if (str == null) {
            return null;
        }
        if (zzbVar == zzbv.zzf.zzb.IN_LIST) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && zzbVar != zzbv.zzf.zzb.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (zzr.f22005a[zzbVar.ordinal()]) {
            case 1:
                try {
                    return Boolean.valueOf(Pattern.compile(str3, z ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (zzexVar != null) {
                        zzexVar.m22573v().m22566a("Invalid regular expression in REGEXP audience filter. expression", str3);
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

    /* renamed from: a */
    public static Boolean m21939a(long j, zzbv.zzd zzdVar) {
        try {
            return m21934a(new BigDecimal(j), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Boolean m21940a(double d, zzbv.zzd zzdVar) {
        try {
            return m21934a(new BigDecimal(d), zzdVar, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Boolean m21937a(String str, zzbv.zzd zzdVar) {
        if (!zzkt.m22051a(str)) {
            return null;
        }
        try {
            return m21934a(new BigDecimal(str), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
        if (r2 != null) goto L35;
     */
    @com.google.android.gms.common.util.VisibleForTesting
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Boolean m21934a(java.math.BigDecimal r9, com.google.android.gms.internal.measurement.zzbv.zzd r10, double r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzv.m21934a(java.math.BigDecimal, com.google.android.gms.internal.measurement.zzbv$zzd, double):java.lang.Boolean");
    }
}
