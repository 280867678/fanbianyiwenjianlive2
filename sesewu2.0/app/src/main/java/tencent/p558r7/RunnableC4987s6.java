package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.s6 */
/* loaded from: classes.dex */
public final class RunnableC4987s6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f19385a;

    /* renamed from: b */
    public final /* synthetic */ String f19386b;

    /* renamed from: c */
    public final /* synthetic */ Object f19387c;

    /* renamed from: d */
    public final /* synthetic */ long f19388d;

    /* renamed from: e */
    public final /* synthetic */ C4904l7 f19389e;

    public RunnableC4987s6(C4904l7 l7Var, String str, String str2, Object obj, long j) {
        this.f19389e = l7Var;
        this.f19385a = str;
        this.f19386b = str2;
        this.f19387c = obj;
        this.f19388d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19389e.m4113C(this.f19385a, this.f19386b, this.f19387c, this.f19388d);
    }
}
