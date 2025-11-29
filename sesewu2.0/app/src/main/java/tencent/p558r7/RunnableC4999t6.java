package tencent.p558r7;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.t6 */
/* loaded from: classes.dex */
public final class RunnableC4999t6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f19437a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f19438b;

    public RunnableC4999t6(C4904l7 l7Var, long j) {
        this.f19438b = l7Var;
        this.f19437a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19438b.m4098s(this.f19437a, true);
        this.f19438b.f18755a.m4153y().m4339z(new AtomicReference());
    }
}
