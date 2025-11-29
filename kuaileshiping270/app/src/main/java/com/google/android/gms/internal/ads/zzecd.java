package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public class zzecd extends Exception {
    public final int zza;

    public zzecd(int i) {
        this.zza = i;
    }

    public final int zza() {
        return this.zza;
    }

    public zzecd(int i, String str) {
        super(str);
        this.zza = i;
    }

    public zzecd(int i, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}
