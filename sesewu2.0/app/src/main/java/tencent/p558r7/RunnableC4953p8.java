package tencent.p558r7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.p8 */
/* loaded from: classes.dex */
public final class RunnableC4953p8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f19296a;

    /* renamed from: b */
    public final /* synthetic */ boolean f19297b;

    /* renamed from: c */
    public final /* synthetic */ C4788c f19298c;

    /* renamed from: d */
    public final /* synthetic */ C4773a9 f19299d;

    public RunnableC4953p8(C4773a9 a9Var, C4991sa saVar, boolean z, C4788c cVar, C4788c cVar2) {
        this.f19299d = a9Var;
        this.f19296a = saVar;
        this.f19297b = z;
        this.f19298c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f19299d;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        Objects.requireNonNull(this.f19296a, "null reference");
        this.f19299d.m4353l(q3Var, this.f19297b ? null : this.f19298c, this.f19296a);
        this.f19299d.m4346s();
    }
}
