package com.google.android.exoplayer2.util;

import androidx.multidex.MultiDexExtractor;

/* loaded from: classes3.dex */
public enum oO000 {
    JSON(".json"),
    ZIP(MultiDexExtractor.EXTRACTED_SUFFIX);
    
    public final String OooO0Oo;

    oO000(String str) {
        this.OooO0Oo = str;
    }

    public String OooO00o() {
        return ".temp" + this.OooO0Oo;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.OooO0Oo;
    }
}
