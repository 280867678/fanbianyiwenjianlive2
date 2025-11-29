package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class zzfyl {
    public static final CopyOnWriteArrayList<zzfyk> zza = new CopyOnWriteArrayList<>();

    public static zzfyk zza(String str) throws GeneralSecurityException {
        Iterator<zzfyk> it = zza.iterator();
        while (it.hasNext()) {
            zzfyk next = it.next();
            if (next.zza()) {
                return next;
            }
        }
        String valueOf = String.valueOf(str);
        throw new GeneralSecurityException(valueOf.length() != 0 ? "No KMS client does support: ".concat(valueOf) : new String("No KMS client does support: "));
    }
}
