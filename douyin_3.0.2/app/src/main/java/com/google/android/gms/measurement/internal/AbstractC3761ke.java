package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2793aa;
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
/* renamed from: com.google.android.gms.measurement.internal.ke */
/* loaded from: classes.dex */
public abstract class AbstractC3761ke {

    /* renamed from: a */
    String f21375a;

    /* renamed from: b */
    int f21376b;

    /* renamed from: c */
    Boolean f21377c;

    /* renamed from: d */
    Boolean f21378d;

    /* renamed from: e */
    Long f21379e;

    /* renamed from: f */
    Long f21380f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3761ke(String str, int i) {
        this.f21375a = str;
        this.f21376b = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract int mo15845a();

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: a */
    public static Boolean m15842a(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: a */
    public static Boolean m15839a(String str, zzbj.zzf zzfVar, C3589dw dwVar) {
        String str2;
        List<String> list;
        C2793aa.m19050a(zzfVar);
        if (str == null || !zzfVar.m17164a() || zzfVar.m17163b() == zzbj.zzf.zzb.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        if (zzfVar.m17163b() == zzbj.zzf.zzb.IN_LIST) {
            if (zzfVar.m17157h() == 0) {
                return null;
            }
        } else if (!zzfVar.m17162c()) {
            return null;
        }
        zzbj.zzf.zzb b = zzfVar.m17163b();
        boolean f = zzfVar.m17159f();
        if (f || b == zzbj.zzf.zzb.REGEXP || b == zzbj.zzf.zzb.IN_LIST) {
            str2 = zzfVar.m17161d();
        } else {
            str2 = zzfVar.m17161d().toUpperCase(Locale.ENGLISH);
        }
        if (zzfVar.m17157h() == 0) {
            list = null;
        } else {
            List<String> g = zzfVar.m17158g();
            if (f) {
                list = g;
            } else {
                ArrayList arrayList = new ArrayList(g.size());
                for (String str3 : g) {
                    arrayList.add(str3.toUpperCase(Locale.ENGLISH));
                }
                list = Collections.unmodifiableList(arrayList);
            }
        }
        return m15840a(str, b, f, str2, list, b == zzbj.zzf.zzb.REGEXP ? str2 : null, dwVar);
    }

    /* renamed from: a */
    private static Boolean m15840a(String str, zzbj.zzf.zzb zzbVar, boolean z, String str2, List<String> list, String str3, C3589dw dwVar) {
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
        switch (zzbVar) {
            case REGEXP:
                try {
                    return Boolean.valueOf(Pattern.compile(str3, z ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (dwVar != null) {
                        dwVar.m16436e().m16428a("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case BEGINS_WITH:
                return Boolean.valueOf(str.startsWith(str2));
            case ENDS_WITH:
                return Boolean.valueOf(str.endsWith(str2));
            case PARTIAL:
                return Boolean.valueOf(str.contains(str2));
            case EXACT:
                return Boolean.valueOf(str.equals(str2));
            case IN_LIST:
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Boolean m15843a(long j, zzbj.zzd zzdVar) {
        try {
            return m15838a(new BigDecimal(j), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Boolean m15844a(double d, zzbj.zzd zzdVar) {
        try {
            return m15838a(new BigDecimal(d), zzdVar, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Boolean m15841a(String str, zzbj.zzd zzdVar) {
        if (!C3745jp.m15945a(str)) {
            return null;
        }
        try {
            return m15838a(new BigDecimal(str), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
        if (r2 != null) goto L_0x0088;
     */
    @com.google.android.gms.common.util.VisibleForTesting
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Boolean m15838a(java.math.BigDecimal r7, com.google.android.gms.internal.measurement.zzbj.zzd r8, double r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AbstractC3761ke.m15838a(java.math.BigDecimal, com.google.android.gms.internal.measurement.zzbj$zzd, double):java.lang.Boolean");
    }
}
