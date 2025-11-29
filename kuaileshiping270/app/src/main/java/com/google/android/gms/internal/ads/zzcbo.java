package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public enum zzcbo {
    BEGIN_TO_RENDER("beginToRender"),
    DEFINED_BY_JAVASCRIPT("definedByJavascript"),
    ONE_PIXEL("onePixel"),
    UNSPECIFIED("unspecified");
    
    public final String zzf;

    zzcbo(String str) {
        this.zzf = str;
    }

    @Override // java.lang.Enum
    @NonNull
    public final String toString() {
        return this.zzf;
    }
}
