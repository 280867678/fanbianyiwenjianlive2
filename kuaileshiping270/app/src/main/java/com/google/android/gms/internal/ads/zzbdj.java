package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public enum zzbdj implements zzgkn {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);
    
    public static final zzgko<zzbdj> zzg = new zzgko<zzbdj>() { // from class: com.google.android.gms.internal.ads.zzbdh
    };
    public final int zzi;

    zzbdj(int i) {
        this.zzi = i;
    }

    public static zzbdj zzb(int i) {
        if (i == 0) {
            return UNSPECIFIED;
        }
        if (i == 1) {
            return CONNECTING;
        }
        if (i == 2) {
            return CONNECTED;
        }
        if (i == 3) {
            return DISCONNECTING;
        }
        if (i == 4) {
            return DISCONNECTED;
        }
        if (i != 5) {
            return null;
        }
        return SUSPENDED;
    }

    public static zzgkp zzc() {
        return zzbdi.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    public final int zza() {
        return this.zzi;
    }
}
