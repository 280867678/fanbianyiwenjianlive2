package com.coloros.ocs.base.p129b;

/* renamed from: com.coloros.ocs.base.b.y */
/* loaded from: classes2.dex */
final class RunnableC4054y implements Runnable {

    /* renamed from: a */
    private C4053x f11789a;

    /* renamed from: b */
    private AbstractC4032g f11790b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4054y(C4053x xVar, AbstractC4032g gVar) {
        this.f11789a = xVar;
        this.f11790b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC4032g a = this.f11789a.f11786a.m57111a(this.f11790b.mo57083d());
            if (a == null) {
                this.f11789a.mo57054a((Exception) new NullPointerException("Continuation returned null"));
                return;
            }
            a.mo57091a(C4034i.f11743b, (AbstractC4030e) this.f11789a);
            a.mo57092a(C4034i.f11743b, (AbstractC4029d) this.f11789a);
            a.mo57094a(C4034i.f11743b, (AbstractC4027b) this.f11789a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.f11789a.mo57054a((Exception) e.getCause());
            } else {
                this.f11789a.mo57054a((Exception) e);
            }
        } catch (Exception e2) {
            this.f11789a.mo57054a(e2);
        }
    }
}
