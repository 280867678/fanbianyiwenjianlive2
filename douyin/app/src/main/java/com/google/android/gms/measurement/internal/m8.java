package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class m8 implements Runnable {
    private final /* synthetic */ ComponentName o0;
    private final /* synthetic */ k8 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m8(k8 k8Var, ComponentName componentName) {
        this.p0 = k8Var;
        this.o0 = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.q0.a(this.o0);
    }
}
