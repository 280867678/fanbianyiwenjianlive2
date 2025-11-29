package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzbw extends zzbr {
    private static final String ID = zzbg.HASH.toString();
    private static final String zzkfo = zzbh.ARG0.toString();
    private static final String zzkfq = zzbh.INPUT_FORMAT.toString();
    private static final String zzkfu = zzbh.ALGORITHM.toString();

    public zzbw() {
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
        zzbs zzbs = map.get(zzkfo);
        if (zzbs == null || zzbs == zzgk.zzbgs()) {
            return zzgk.zzbgs();
        }
        String zzb = zzgk.zzb(zzbs);
        zzbs zzbs2 = map.get(zzkfu);
        String zzb2 = zzbs2 == null ? "MD5" : zzgk.zzb(zzbs2);
        zzbs zzbs3 = map.get(zzkfq);
        String zzb3 = zzbs3 == null ? "text" : zzgk.zzb(zzbs3);
        if ("text".equals(zzb3)) {
            bArr = zzb.getBytes();
        } else if ("base16".equals(zzb3)) {
            bArr = zzo.decode(zzb);
        } else {
            String valueOf = String.valueOf(zzb3);
            str = valueOf.length() != 0 ? "Hash: unknown input format: ".concat(valueOf) : new String("Hash: unknown input format: ");
            zzdj.e(str);
            return zzgk.zzbgs();
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(zzb2);
            instance.update(bArr);
            return zzgk.zzam(zzo.zzk(instance.digest()));
        } catch (NoSuchAlgorithmException unused) {
            String valueOf2 = String.valueOf(zzb2);
            str = valueOf2.length() != 0 ? "Hash: unknown algorithm: ".concat(valueOf2) : new String("Hash: unknown algorithm: ");
        }
    }
}
