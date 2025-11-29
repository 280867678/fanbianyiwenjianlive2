package com.google.android.gms.measurement.internal;

import android.net.Uri;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class e7 implements Runnable {
    private final /* synthetic */ boolean o0;
    private final /* synthetic */ Uri p0;
    private final /* synthetic */ String q0;
    private final /* synthetic */ String r0;
    private final /* synthetic */ b7 s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e7(b7 b7Var, boolean z, Uri uri, String str, String str2) {
        this.s0 = b7Var;
        this.o0 = z;
        this.p0 = uri;
        this.q0 = str;
        this.r0 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s0.a(this.o0, this.p0, this.q0, this.r0);
    }
}
