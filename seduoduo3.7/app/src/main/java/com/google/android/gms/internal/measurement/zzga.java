package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzga extends zzfz {

    /* renamed from: b */
    public final zzfy f20500b = new zzfy();

    @Override // com.google.android.gms.internal.measurement.zzfz
    /* renamed from: a */
    public final void mo23813a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        } else if (th2 != null) {
            this.f20500b.m23815a(th, true).add(th2);
        } else {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
    }
}
