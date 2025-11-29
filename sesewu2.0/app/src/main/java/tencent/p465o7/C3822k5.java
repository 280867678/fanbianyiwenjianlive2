package tencent.p465o7;

import android.database.ContentObserver;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.k5 */
/* loaded from: classes.dex */
public final class C3822k5 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ C3837l5 f15747a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3822k5(C3837l5 l5Var) {
        super(null);
        this.f15747a = l5Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        C3837l5 l5Var = this.f15747a;
        synchronized (l5Var.f15854d) {
            l5Var.f15855e = null;
            AbstractC3688b6.f15525h.incrementAndGet();
        }
        synchronized (l5Var) {
            for (AbstractC3852m5 m5Var : l5Var.f15856f) {
                m5Var.m5856c();
            }
        }
    }
}
