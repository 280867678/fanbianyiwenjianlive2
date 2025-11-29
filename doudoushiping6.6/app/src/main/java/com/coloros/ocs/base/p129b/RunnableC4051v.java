package com.coloros.ocs.base.p129b;

/* renamed from: com.coloros.ocs.base.b.v */
/* loaded from: classes2.dex */
final class RunnableC4051v implements Runnable {

    /* renamed from: a */
    private C4050u f11782a;

    /* renamed from: b */
    private AbstractC4032g f11783b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4051v(C4050u uVar, AbstractC4032g gVar) {
        this.f11782a = uVar;
        this.f11783b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f11782a.m57057a() != null) {
            this.f11782a.m57057a().mo57053a(this.f11783b.mo57083d());
        }
    }
}
