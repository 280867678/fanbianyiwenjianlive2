package com.hex.wanshiwu.v2.nidongde.p357hg.util;

import org.jetbrains.annotations.NotNull;

/* compiled from: HGRequestType.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.util.HGRequestType */
/* loaded from: classes2.dex */
public enum HGRequestType {
    HG_GET("GET"),
    HG_POST("POST");
    
    @NotNull

    /* renamed from: d */
    public final String f29900d;

    HGRequestType(String str) {
        this.f29900d = str;
    }

    @NotNull
    /* renamed from: d */
    public final String m13465d() {
        return this.f29900d;
    }
}
