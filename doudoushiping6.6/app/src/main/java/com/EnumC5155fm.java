package com;

import java.io.IOException;

/* compiled from: ۢۖۢۖۖۢۖۢۢۖۢۢۖۢۖۖۖۖۢۖۖۖۢۢۖۢۢۖۢۖ */
/* renamed from: com.fm */
/* loaded from: classes6.dex */
public enum EnumC5155fm {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");
    
    public final String protocol;

    EnumC5155fm(String str) {
        this.protocol = str;
    }

    public static EnumC5155fm get(String str) {
        if (str.equals(HTTP_1_0.protocol)) {
            return HTTP_1_0;
        }
        if (str.equals(HTTP_1_1.protocol)) {
            return HTTP_1_1;
        }
        if (str.equals(HTTP_2.protocol)) {
            return HTTP_2;
        }
        if (str.equals(SPDY_3.protocol)) {
            return SPDY_3;
        }
        throw new IOException(C7565hQ.m44560a("Unexpected protocol: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
