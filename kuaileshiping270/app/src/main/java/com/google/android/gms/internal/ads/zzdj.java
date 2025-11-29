package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes6.dex */
public class zzdj extends IOException {
    public final int zza;

    public zzdj(int i) {
        this.zza = i;
    }

    public zzdj(@Nullable String str, int i) {
        super(str);
        this.zza = i;
    }

    public zzdj(@Nullable String str, @Nullable Throwable th, int i) {
        super(str, th);
        this.zza = i;
    }

    public zzdj(@Nullable Throwable th, int i) {
        super(th);
        this.zza = i;
    }
}
