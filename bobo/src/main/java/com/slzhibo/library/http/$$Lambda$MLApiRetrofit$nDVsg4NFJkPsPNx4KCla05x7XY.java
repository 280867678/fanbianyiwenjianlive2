package com.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: com.slzhibo.library.http.-$$Lambda$MLApiRetrofit$nDVsg-4NFJkPsPNx4KCla05x7XY  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$MLApiRetrofit$nDVsg4NFJkPsPNx4KCla05x7XY implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$MLApiRetrofit$nDVsg4NFJkPsPNx4KCla05x7XY INSTANCE = new $$Lambda$MLApiRetrofit$nDVsg4NFJkPsPNx4KCla05x7XY();

    private /* synthetic */ $$Lambda$MLApiRetrofit$nDVsg4NFJkPsPNx4KCla05x7XY() {
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        return MLApiRetrofit.lambda$initApiService$0(str, sSLSession);
    }
}
