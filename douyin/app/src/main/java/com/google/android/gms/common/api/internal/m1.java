package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.g;

/* loaded from: classes.dex */
final class m1 implements Runnable {
    private final /* synthetic */ ConnectionResult o0;
    private final /* synthetic */ g.a p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m1(g.a aVar, ConnectionResult connectionResult) {
        this.p0 = aVar;
        this.o0 = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.a(this.o0);
    }
}
