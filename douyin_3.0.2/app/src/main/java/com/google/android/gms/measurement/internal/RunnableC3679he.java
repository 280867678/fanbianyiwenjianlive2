package com.google.android.gms.measurement.internal;

import android.net.Uri;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.he */
/* loaded from: classes.dex */
final class RunnableC3679he implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f21121a;

    /* renamed from: b */
    private final /* synthetic */ Uri f21122b;

    /* renamed from: c */
    private final /* synthetic */ String f21123c;

    /* renamed from: d */
    private final /* synthetic */ String f21124d;

    /* renamed from: e */
    private final /* synthetic */ C3676hb f21125e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3679he(C3676hb hbVar, boolean z, Uri uri, String str, String str2) {
        this.f21125e = hbVar;
        this.f21121a = z;
        this.f21122b = uri;
        this.f21123c = str;
        this.f21124d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21125e.m16143a(this.f21121a, this.f21122b, this.f21123c, this.f21124d);
    }
}
