package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C3156aa;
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
public abstract class AbstractC4124ke {

    /* renamed from: a */
    String f23401a;

    /* renamed from: b */
    int f23402b;

    /* renamed from: c */
    Boolean f23403c;

    /* renamed from: d */
    Boolean f23404d;

    /* renamed from: e */
    Long f23405e;

    /* renamed from: f */
    Long f23406f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4124ke(String str, int i) {
        this.f23401a = str;
        this.f23402b = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract int mo18430a();

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: a */
    public static Boolean m18427a(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: a */
    public static Boolean m18424a(String str, zzbj.zzf zzfVar, C3952dw dwVar) {
        String str2;
        List<String> list;
        C3156aa.m21635a(zzfVar);
        if (str == null || !zzfVar.m19749a() || zzfVar.m19748b() == zzbj.zzf.zzb.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        if (zzfVar.m19748b() == zzbj.zzf.zzb.IN_LIST) {
            if (zzfVar.m19742h() == 0) {
                return null;
            }
        } else if (!zzfVar.m19747c()) {
            return null;
        }
        zzbj.zzf.zzb b = zzfVar.m19748b();
        boolean f = zzfVar.m19744f();
        if (f || b == zzbj.zzf.zzb.REGEXP || b == zzbj.zzf.zzb.IN_LIST) {
            str2 = zzfVar.m19746d();
        } else {
            str2 = zzfVar.m19746d().toUpperCase(Locale.ENGLISH);
        }
        if (zzfVar.m19742h() == 0) {
            list = null;
        } else {
            List<String> g = zzfVar.m19743g();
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
        return m18425a(str, b, f, str2, list, b == zzbj.zzf.zzb.REGEXP ? str2 : null, dwVar);
    }

    /* renamed from: a */
    private static Boolean m18425a(String str, zzbj.zzf.zzb zzbVar, boolean z, String str2, List<String> list, String str3, C3952dw dwVar) {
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
                        dwVar.m19021e().m19013a("Invalid regular expression in REGEXP audience filter. expression", str3);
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
    public static Boolean m18428a(long j, zzbj.zzd zzdVar) {
        try {
            return m18423a(new BigDecimal(j), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Boolean m18429a(double d, zzbj.zzd zzdVar) {
        try {
            return m18423a(new BigDecimal(d), zzdVar, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Boolean m18426a(String str, zzbj.zzd zzdVar) {
        if (!C4108jp.m18530a(str)) {
            return null;
        }
        try {
            return m18423a(new BigDecimal(str), zzdVar, 0.0d);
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
    private static java.lang.Boolean m18423a(java.math.BigDecimal r7, com.google.android.gms.internal.measurement.zzbj.zzd r8, double r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AbstractC4124ke.m18423a(java.math.BigDecimal, com.google.android.gms.internal.measurement.zzbj$zzd, double):java.lang.Boolean");
    }
}
