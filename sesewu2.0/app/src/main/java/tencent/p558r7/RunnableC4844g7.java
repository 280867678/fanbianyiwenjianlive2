package tencent.p558r7;

import tencent.p465o7.C4052zc;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.g7 */
/* loaded from: classes.dex */
public final class RunnableC4844g7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4860i f18863a;

    /* renamed from: b */
    public final /* synthetic */ long f18864b;

    /* renamed from: c */
    public final /* synthetic */ int f18865c;

    /* renamed from: d */
    public final /* synthetic */ long f18866d;

    /* renamed from: e */
    public final /* synthetic */ boolean f18867e;

    /* renamed from: f */
    public final /* synthetic */ C4860i f18868f;

    /* renamed from: g */
    public final /* synthetic */ C4904l7 f18869g;

    public RunnableC4844g7(C4904l7 l7Var, C4860i iVar, long j, int i, long j2, boolean z, C4860i iVar2) {
        this.f18869g = l7Var;
        this.f18863a = iVar;
        this.f18864b = j;
        this.f18865c = i;
        this.f18866d = j2;
        this.f18867e = z;
        this.f18868f = iVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18869g.m4091z(this.f18863a);
        this.f18869g.m4098s(this.f18864b, false);
        C4904l7.m4107I(this.f18869g, this.f18863a, this.f18865c, this.f18866d, true, this.f18867e);
        C4052zc.m5444b();
        if (this.f18869g.f18755a.f18955g.m4241v(null, C4924n3.f19133G0)) {
            C4904l7.m4108H(this.f18869g, this.f18863a, this.f18868f);
        }
    }
}
