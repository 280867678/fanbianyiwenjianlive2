package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fd */
/* loaded from: classes.dex */
public final class RunnableC3987fd implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4015ge f22974a;

    /* renamed from: b */
    private final /* synthetic */ C3985fb f22975b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3987fd(C3985fb fbVar, C4015ge geVar) {
        this.f22975b = fbVar;
        this.f22974a = geVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22975b.m18917a(this.f22974a);
        this.f22975b.m18924a();
    }
}
