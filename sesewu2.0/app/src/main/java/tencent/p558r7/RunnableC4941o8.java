package tencent.p558r7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.o8 */
/* loaded from: classes.dex */
public final class RunnableC4941o8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f19267a;

    /* renamed from: b */
    public final /* synthetic */ boolean f19268b;

    /* renamed from: c */
    public final /* synthetic */ C5016v f19269c;

    /* renamed from: d */
    public final /* synthetic */ C4773a9 f19270d;

    public RunnableC4941o8(C4773a9 a9Var, C4991sa saVar, boolean z, C5016v vVar, String str) {
        this.f19270d = a9Var;
        this.f19267a = saVar;
        this.f19268b = z;
        this.f19269c = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f19270d;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Discarding data. Failed to send event to service");
            return;
        }
        Objects.requireNonNull(this.f19267a, "null reference");
        this.f19270d.m4353l(q3Var, this.f19268b ? null : this.f19269c, this.f19267a);
        this.f19270d.m4346s();
    }
}
