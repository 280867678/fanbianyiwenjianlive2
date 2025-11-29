package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class j implements Runnable {
    private final /* synthetic */ z5 o0;
    private final /* synthetic */ g p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(g gVar, z5 z5Var) {
        this.p0 = gVar;
        this.o0 = z5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o0.q();
        if (fa.a()) {
            this.o0.a().a(this);
            return;
        }
        boolean b2 = this.p0.b();
        this.p0.f6488c = 0L;
        if (b2) {
            this.p0.a();
        }
    }
}
