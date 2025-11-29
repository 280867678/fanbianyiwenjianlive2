package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbs;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* access modifiers changed from: package-private */
public final class zzgo {
    private static zzea<zzbs> zza(zzea<zzbs> zzea) {
        try {
            return new zzea<>(zzgk.zzam(zzmg(zzgk.zzb(zzea.getObject()))), zzea.zzbfk());
        } catch (UnsupportedEncodingException e) {
            zzdj.zzb("Escape URI: unsupported encoding", e);
            return zzea;
        }
    }

    static zzea<zzbs> zza(zzea<zzbs> zzea, int... iArr) {
        String sb;
        for (int i : iArr) {
            if (!(zzgk.zzg(zzea.getObject()) instanceof String)) {
                sb = "Escaping can only be applied to strings.";
            } else if (i != 12) {
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Unsupported Value Escaping: ");
                sb2.append(i);
                sb = sb2.toString();
            } else {
                zzea = zza(zzea);
            }
            zzdj.e(sb);
        }
        return zzea;
    }

    static String zzmg(String str) throws UnsupportedEncodingException {
        return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
    }
}
