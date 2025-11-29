package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.core.view.PointerIconCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes6.dex */
public class zzds extends zzdj {
    public final zzdm zzb;

    public zzds(zzdm zzdmVar, int i, int i2) {
        super(zzb(2008, 1));
        this.zzb = zzdmVar;
    }

    public static zzds zza(IOException iOException, zzdm zzdmVar, int i) {
        String message = iOException.getMessage();
        int i2 = 2001;
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = PointerIconCompat.TYPE_WAIT;
        } else if (message != null && zzfpn.zza(message).matches("cleartext.*not permitted.*")) {
            i2 = 2007;
        }
        if (i2 == 2007) {
            return new zzdr(iOException, zzdmVar);
        }
        return new zzds(iOException, zzdmVar, i2, i);
    }

    public static int zzb(int i, int i2) {
        return i == 2000 ? i2 != 1 ? 2000 : 2001 : i;
    }

    public zzds(IOException iOException, zzdm zzdmVar, int i, int i2) {
        super(iOException, zzb(i, i2));
        this.zzb = zzdmVar;
    }

    public zzds(String str, zzdm zzdmVar, int i, int i2) {
        super(str, zzb(2001, 1));
        this.zzb = zzdmVar;
    }

    @Deprecated
    public zzds(String str, IOException iOException, zzdm zzdmVar, int i) {
        this(str, iOException, zzdmVar, 2000, 1);
    }

    public zzds(String str, @Nullable IOException iOException, zzdm zzdmVar, int i, int i2) {
        super(str, iOException, zzb(i, 1));
        this.zzb = zzdmVar;
    }
}
