package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public enum p70 {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);
    
    public final int OooO0Oo;

    p70(int i) {
        this.OooO0Oo = i;
    }

    public static p70 OooO00o(int i) {
        p70[] values;
        for (p70 p70Var : values()) {
            if (p70Var.OooO0Oo == i) {
                return p70Var;
            }
        }
        return null;
    }
}
