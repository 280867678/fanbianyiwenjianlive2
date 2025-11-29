package com.google.android.exoplayer2.util;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.x */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2020x implements HostnameVerifier {
    public static final /* synthetic */ C2020x OooO00o = new C2020x();

    private /* synthetic */ C2020x() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return C1379f0.OooO0OO(str, sSLSession);
    }
}
