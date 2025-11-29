package tencent.p558r7;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.w6 */
/* loaded from: classes.dex */
public final class RunnableC5035w6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f19512a;

    /* renamed from: b */
    public final /* synthetic */ String f19513b;

    /* renamed from: c */
    public final /* synthetic */ String f19514c;

    /* renamed from: d */
    public final /* synthetic */ C4904l7 f19515d;

    public RunnableC5035w6(C4904l7 l7Var, AtomicReference atomicReference, String str, String str2) {
        this.f19515d = l7Var;
        this.f19512a = atomicReference;
        this.f19513b = str;
        this.f19514c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 y = this.f19515d.f18755a.m4153y();
        AtomicReference atomicReference = this.f19512a;
        String str = this.f19513b;
        String str2 = this.f19514c;
        y.mo4266h();
        y.m4334i();
        y.m4345t(new RunnableC4965q8(y, atomicReference, str, str2, y.m4348q(false)));
    }
}
