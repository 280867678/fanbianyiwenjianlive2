package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* access modifiers changed from: package-private */
public final class zzel extends zzbr {
    private static final String ID = zzbg.REGEX_GROUP.toString();
    private static final String zzkhw = zzbh.ARG0.toString();
    private static final String zzkhx = zzbh.ARG1.toString();
    private static final String zzkhy = zzbh.IGNORE_CASE.toString();
    private static final String zzkhz = zzbh.GROUP.toString();

    public zzel() {
        super(ID, zzkhw, zzkhx);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        zzbs zzbs = map.get(zzkhw);
        zzbs zzbs2 = map.get(zzkhx);
        if (zzbs == null || zzbs == zzgk.zzbgs() || zzbs2 == null || zzbs2 == zzgk.zzbgs()) {
            return zzgk.zzbgs();
        }
        int i = 64;
        if (zzgk.zzf(map.get(zzkhy)).booleanValue()) {
            i = 66;
        }
        int i2 = 1;
        zzbs zzbs3 = map.get(zzkhz);
        if (zzbs3 != null) {
            Long zzd = zzgk.zzd(zzbs3);
            if (zzd == zzgk.zzbgn()) {
                return zzgk.zzbgs();
            }
            i2 = zzd.intValue();
            if (i2 < 0) {
                return zzgk.zzbgs();
            }
        }
        try {
            String zzb = zzgk.zzb(zzbs);
            String zzb2 = zzgk.zzb(zzbs2);
            String str = null;
            Matcher matcher = Pattern.compile(zzb2, i).matcher(zzb);
            if (matcher.find() && matcher.groupCount() >= i2) {
                str = matcher.group(i2);
            }
            return str == null ? zzgk.zzbgs() : zzgk.zzam(str);
        } catch (PatternSyntaxException unused) {
            return zzgk.zzbgs();
        }
    }
}
