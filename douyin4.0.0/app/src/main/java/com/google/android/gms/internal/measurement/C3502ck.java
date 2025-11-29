package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ck */
/* loaded from: classes.dex */
final class C3502ck extends AbstractC3497cg {

    /* renamed from: a */
    private final C3501cj f22057a = new C3501cj();

    @Override // com.google.android.gms.internal.measurement.AbstractC3497cg
    /* renamed from: a */
    public final void mo20706a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        } else if (th2 != null) {
            this.f22057a.m20707a(th, true).add(th2);
        } else {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
    }
}
