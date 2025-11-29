package com.google.android.gms.internal.p198c;

/* renamed from: com.google.android.gms.internal.c.l */
/* loaded from: classes.dex */
final class C3065l extends AbstractC3060h {

    /* renamed from: a */
    private final C3064k f19909a = new C3064k();

    @Override // com.google.android.gms.internal.p198c.AbstractC3060h
    /* renamed from: a */
    public final void mo18230a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        } else if (th2 != null) {
            this.f19909a.m18231a(th, true).add(th2);
        } else {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
    }
}
