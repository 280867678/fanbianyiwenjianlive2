package com.google.android.gms.measurement.internal;

import android.net.Uri;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.he */
/* loaded from: classes.dex */
final class RunnableC4042he implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f23147a;

    /* renamed from: b */
    private final /* synthetic */ Uri f23148b;

    /* renamed from: c */
    private final /* synthetic */ String f23149c;

    /* renamed from: d */
    private final /* synthetic */ String f23150d;

    /* renamed from: e */
    private final /* synthetic */ C4039hb f23151e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4042he(C4039hb hbVar, boolean z, Uri uri, String str, String str2) {
        this.f23151e = hbVar;
        this.f23147a = z;
        this.f23148b = uri;
        this.f23149c = str;
        this.f23150d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23151e.m18728a(this.f23147a, this.f23148b, this.f23149c, this.f23150d);
    }
}
