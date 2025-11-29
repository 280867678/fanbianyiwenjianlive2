package com;

/* compiled from: ۖۖۖۢۖۢۢۢۢۖۢۖۢۢۢۢۖۖۢۢۖۢۢۖۢۖۢۖۢۖ */
/* renamed from: com.tP */
/* loaded from: classes6.dex */
public enum EnumC12073tP {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    UNKNOWN(false);
    
    public final boolean hasAlpha;

    EnumC12073tP(boolean z) {
        this.hasAlpha = z;
    }

    public boolean hasAlpha() {
        return this.hasAlpha;
    }
}
