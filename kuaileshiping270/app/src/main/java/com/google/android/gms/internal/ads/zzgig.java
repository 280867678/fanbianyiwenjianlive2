package com.google.android.gms.internal.ads;

import java.security.SecureRandom;

/* loaded from: classes6.dex */
public final class zzgig {
    public static final ThreadLocal<SecureRandom> zza = new zzgif();

    public static byte[] zza(int i) {
        byte[] bArr = new byte[i];
        zza.get().nextBytes(bArr);
        return bArr;
    }
}
