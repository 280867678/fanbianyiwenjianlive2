package com.google.android.gms.internal.p218c;

/* renamed from: com.google.android.gms.internal.c.l */
/* loaded from: classes.dex */
final class C3428l extends AbstractC3423h {

    /* renamed from: a */
    private final C3427k f21935a = new C3427k();

    @Override // com.google.android.gms.internal.p218c.AbstractC3423h
    /* renamed from: a */
    public final void mo20815a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        } else if (th2 != null) {
            this.f21935a.m20816a(th, true).add(th2);
        } else {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
    }
}
