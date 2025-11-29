package com.google.android.gms.tagmanager;

import android.util.Base64;
import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzbk extends zzbr {
    private static final String ID = zzbg.ENCODE.toString();
    private static final String zzkfo = zzbh.ARG0.toString();
    private static final String zzkfp = zzbh.NO_PADDING.toString();
    private static final String zzkfq = zzbh.INPUT_FORMAT.toString();
    private static final String zzkfr = zzbh.OUTPUT_FORMAT.toString();

    public zzbk() {
        super(ID, zzkfo);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        String str;
        byte[] bArr;
        String str2;
        zzbs zzbs = map.get(zzkfo);
        if (zzbs == null || zzbs == zzgk.zzbgs()) {
            return zzgk.zzbgs();
        }
        String zzb = zzgk.zzb(zzbs);
        zzbs zzbs2 = map.get(zzkfq);
        String zzb2 = zzbs2 == null ? "text" : zzgk.zzb(zzbs2);
        zzbs zzbs3 = map.get(zzkfr);
        String zzb3 = zzbs3 == null ? "base16" : zzgk.zzb(zzbs3);
        int i = 2;
        zzbs zzbs4 = map.get(zzkfp);
        if (zzbs4 != null && zzgk.zzf(zzbs4).booleanValue()) {
            i = 3;
        }
        try {
            if ("text".equals(zzb2)) {
                bArr = zzb.getBytes();
            } else if ("base16".equals(zzb2)) {
                bArr = zzo.decode(zzb);
            } else if ("base64".equals(zzb2)) {
                bArr = Base64.decode(zzb, i);
            } else if ("base64url".equals(zzb2)) {
                bArr = Base64.decode(zzb, i | 8);
            } else {
                String valueOf = String.valueOf(zzb2);
                zzdj.e(valueOf.length() != 0 ? "Encode: unknown input format: ".concat(valueOf) : new String("Encode: unknown input format: "));
                return zzgk.zzbgs();
            }
            if ("base16".equals(zzb3)) {
                str2 = zzo.zzk(bArr);
            } else if ("base64".equals(zzb3)) {
                str2 = Base64.encodeToString(bArr, i);
            } else if ("base64url".equals(zzb3)) {
                str2 = Base64.encodeToString(bArr, i | 8);
            } else {
                String valueOf2 = String.valueOf(zzb3);
                str = valueOf2.length() != 0 ? "Encode: unknown output format: ".concat(valueOf2) : new String("Encode: unknown output format: ");
                zzdj.e(str);
                return zzgk.zzbgs();
            }
            return zzgk.zzam(str2);
        } catch (IllegalArgumentException unused) {
            str = "Encode: invalid input:";
        }
    }
}
