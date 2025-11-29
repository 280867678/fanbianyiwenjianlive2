package com.google.android.exoplayer2.util;

import androidx.core.view.PointerIconCompat;

/* renamed from: com.google.android.exoplayer2.util.z */
/* loaded from: classes3.dex */
public enum EnumC2094z {
    UNKNOWN(1000, "请求失败，请稍后再试"),
    PARSE_ERROR(1001, "解析错误，请稍后再试"),
    NETWORK_ERROR(PointerIconCompat.TYPE_HAND, "网络连接错误，请稍后重试"),
    SSL_ERROR(PointerIconCompat.TYPE_WAIT, "证书出错，请稍后再试"),
    TIMEOUT_ERROR(PointerIconCompat.TYPE_CELL, "网络连接超时，请稍后重试");
    
    public final int OooO0Oo;
    public final String OooO0o0;

    EnumC2094z(int i, String str) {
        this.OooO0Oo = i;
        this.OooO0o0 = str;
    }

    public final int OooO00o() {
        return this.OooO0Oo;
    }

    public final String OooO0O0() {
        return this.OooO0o0;
    }
}
