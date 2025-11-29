package tencent.p558r7;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.z6 */
/* loaded from: classes.dex */
public final class RunnableC5071z6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f19594a;

    /* renamed from: b */
    public final /* synthetic */ String f19595b;

    /* renamed from: c */
    public final /* synthetic */ String f19596c;

    /* renamed from: d */
    public final /* synthetic */ boolean f19597d;

    /* renamed from: e */
    public final /* synthetic */ C4904l7 f19598e;

    public RunnableC5071z6(C4904l7 l7Var, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.f19598e = l7Var;
        this.f19594a = atomicReference;
        this.f19595b = str;
        this.f19596c = str2;
        this.f19597d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 y = this.f19598e.f18755a.m4153y();
        AtomicReference atomicReference = this.f19594a;
        String str = this.f19595b;
        String str2 = this.f19596c;
        boolean z = this.f19597d;
        y.mo4266h();
        y.m4334i();
        y.m4345t(new RunnableC4989s8(y, atomicReference, str, str2, y.m4348q(false), z));
    }
}
