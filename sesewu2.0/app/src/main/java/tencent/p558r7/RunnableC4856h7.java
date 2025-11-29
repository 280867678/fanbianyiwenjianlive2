package tencent.p558r7;

import tencent.p465o7.C4052zc;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.h7 */
/* loaded from: classes.dex */
public final class RunnableC4856h7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4860i f18889a;

    /* renamed from: b */
    public final /* synthetic */ int f18890b;

    /* renamed from: c */
    public final /* synthetic */ long f18891c;

    /* renamed from: d */
    public final /* synthetic */ boolean f18892d;

    /* renamed from: e */
    public final /* synthetic */ C4860i f18893e;

    /* renamed from: f */
    public final /* synthetic */ C4904l7 f18894f;

    public RunnableC4856h7(C4904l7 l7Var, C4860i iVar, int i, long j, boolean z, C4860i iVar2) {
        this.f18894f = l7Var;
        this.f18889a = iVar;
        this.f18890b = i;
        this.f18891c = j;
        this.f18892d = z;
        this.f18893e = iVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18894f.m4091z(this.f18889a);
        C4904l7.m4107I(this.f18894f, this.f18889a, this.f18890b, this.f18891c, false, this.f18892d);
        C4052zc.m5444b();
        if (this.f18894f.f18755a.f18955g.m4241v(null, C4924n3.f19133G0)) {
            C4904l7.m4108H(this.f18894f, this.f18889a, this.f18893e);
        }
    }
}
