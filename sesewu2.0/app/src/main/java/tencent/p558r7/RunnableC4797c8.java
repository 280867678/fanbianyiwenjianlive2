package tencent.p558r7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.c8 */
/* loaded from: classes.dex */
public final class RunnableC4797c8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f18758a;

    /* renamed from: b */
    public final /* synthetic */ boolean f18759b;

    /* renamed from: c */
    public final /* synthetic */ C4895ka f18760c;

    /* renamed from: d */
    public final /* synthetic */ C4773a9 f18761d;

    public RunnableC4797c8(C4773a9 a9Var, C4991sa saVar, boolean z, C4895ka kaVar) {
        this.f18761d = a9Var;
        this.f18758a = saVar;
        this.f18759b = z;
        this.f18760c = kaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f18761d;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Discarding data. Failed to set user property");
            return;
        }
        Objects.requireNonNull(this.f18758a, "null reference");
        this.f18761d.m4353l(q3Var, this.f18759b ? null : this.f18760c, this.f18758a);
        this.f18761d.m4346s();
    }
}
