package com.lingrui.app.base;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.base.-$$Lambda$BaseApplication$CUkVsZ3BXcoFe3g8JqpB3KfuSCs  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$BaseApplication$CUkVsZ3BXcoFe3g8JqpB3KfuSCs implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$BaseApplication$CUkVsZ3BXcoFe3g8JqpB3KfuSCs INSTANCE = new $$Lambda$BaseApplication$CUkVsZ3BXcoFe3g8JqpB3KfuSCs();

    private /* synthetic */ $$Lambda$BaseApplication$CUkVsZ3BXcoFe3g8JqpB3KfuSCs() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return BaseApplication.lambda$getSSLOkHttpClient$1(str, sSLSession);
    }
}
