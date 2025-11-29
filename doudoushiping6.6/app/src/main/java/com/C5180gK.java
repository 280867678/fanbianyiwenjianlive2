package com;

import java.io.IOException;

/* compiled from: ۖۖۖۖۢۢۢۢۢۖۢۖۖۖۢۖۢۖۖۢۖۢۖۖۖۖۢۖۖۢ */
/* renamed from: com.gK */
/* loaded from: classes6.dex */
public final class C5180gK extends IOException {
    public final EnumC8090mG errorCode;

    public C5180gK(EnumC8090mG mGVar) {
        super("stream was reset: " + mGVar);
        this.errorCode = mGVar;
    }
}
