package com.google.android.gms.measurement.internal;

import android.net.Uri;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzif implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f21717a;

    /* renamed from: b */
    public final /* synthetic */ Uri f21718b;

    /* renamed from: c */
    public final /* synthetic */ String f21719c;

    /* renamed from: d */
    public final /* synthetic */ String f21720d;

    /* renamed from: e */
    public final /* synthetic */ zzic f21721e;

    public zzif(zzic zzicVar, boolean z, Uri uri, String str, String str2) {
        this.f21721e = zzicVar;
        this.f21717a = z;
        this.f21718b = uri;
        this.f21719c = str;
        this.f21720d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21721e.m22273a(this.f21717a, this.f21718b, this.f21719c, this.f21720d);
    }
}
