package com.google.android.gms.internal;

import java.io.IOException;

public final class zzfgv<K, V> {
    private final V value;
    private final K zzmmo;
    private final zzfgx<K, V> zzpin;

    private zzfgv(zzfiy zzfiy, K k, zzfiy zzfiy2, V v) {
        this.zzpin = new zzfgx<>(zzfiy, k, zzfiy2, v);
        this.zzmmo = k;
        this.value = v;
    }

    static <K, V> int zza(zzfgx<K, V> zzfgx, K k, V v) {
        return zzffq.zza(zzfgx.zzpio, 1, k) + zzffq.zza(zzfgx.zzpiq, 2, v);
    }

    public static <K, V> zzfgv<K, V> zza(zzfiy zzfiy, K k, zzfiy zzfiy2, V v) {
        return new zzfgv<>(zzfiy, k, zzfiy2, v);
    }

    private static <T> T zza(zzffb zzffb, zzffm zzffm, zzfiy zzfiy, T t) throws IOException {
        int i = zzfgw.zzpgo[zzfiy.ordinal()];
        if (i == 1) {
            zzfhf zzcxp = t.zzcxp();
            zzffb.zza(zzcxp, zzffm);
            return (T) zzcxp.zzcxu();
        } else if (i == 2) {
            return (T) Integer.valueOf(zzffb.zzcwd());
        } else {
            if (i != 3) {
                return (T) zzffq.zza(zzffb, zzfiy, true);
            }
            throw new RuntimeException("Groups are not allowed in maps.");
        }
    }

    static <K, V> void zza(zzffg zzffg, zzfgx<K, V> zzfgx, K k, V v) throws IOException {
        zzffq.zza(zzffg, zzfgx.zzpio, 1, k);
        zzffq.zza(zzffg, zzfgx.zzpiq, 2, v);
    }

    public final void zza(zzffg zzffg, int i, K k, V v) throws IOException {
        zzffg.zzz(i, 2);
        zzffg.zzld(zza(this.zzpin, k, v));
        zza(zzffg, this.zzpin, k, v);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.google.android.gms.internal.zzfgy<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void zza(zzfgy<K, V> zzfgy, zzffb zzffb, zzffm zzffm) throws IOException {
        int zzks = zzffb.zzks(zzffb.zzcwi());
        Object obj = this.zzpin.zzpip;
        Object obj2 = this.zzpin.zzjxd;
        while (true) {
            int zzcvt = zzffb.zzcvt();
            if (zzcvt == 0) {
                break;
            } else if (zzcvt == (this.zzpin.zzpio.zzdae() | 8)) {
                obj = zza(zzffb, zzffm, this.zzpin.zzpio, obj);
            } else if (zzcvt == (this.zzpin.zzpiq.zzdae() | 16)) {
                obj2 = zza(zzffb, zzffm, this.zzpin.zzpiq, obj2);
            } else if (!zzffb.zzkq(zzcvt)) {
                break;
            }
        }
        zzffb.zzkp(0);
        zzffb.zzkt(zzks);
        zzfgy.put(obj, obj2);
    }

    public final int zzb(int i, K k, V v) {
        return zzffg.zzlg(i) + zzffg.zzln(zza(this.zzpin, k, v));
    }
}
