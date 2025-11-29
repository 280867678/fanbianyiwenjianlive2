package com;

/* compiled from: ۢۢۖۖۢۖۖۢۢۖۖۖۖۖۢۢۖۖۖۢۢۢۢۢۢۖۢۖۢۢ */
/* renamed from: com.mG */
/* loaded from: classes6.dex */
public enum EnumC8090mG {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8);
    
    public final int httpCode;

    EnumC8090mG(int i) {
        this.httpCode = i;
    }

    public static EnumC8090mG fromHttp2(int i) {
        EnumC8090mG[] values;
        for (EnumC8090mG mGVar : values()) {
            if (mGVar.httpCode == i) {
                return mGVar;
            }
        }
        return null;
    }
}
