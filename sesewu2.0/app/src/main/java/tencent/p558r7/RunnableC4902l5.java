package tencent.p558r7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.l5 */
/* loaded from: classes.dex */
public final class RunnableC4902l5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4788c f19055a;

    /* renamed from: b */
    public final /* synthetic */ BinderC4783b6 f19056b;

    public RunnableC4902l5(BinderC4783b6 b6Var, C4788c cVar) {
        this.f19056b = b6Var;
        this.f19055a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19056b.f18720a.m4211b();
        if (this.f19055a.f18738c.m4117w() == null) {
            C4859ha haVar = this.f19056b.f18720a;
            C4788c cVar = this.f19055a;
            Objects.requireNonNull(haVar);
            String str = cVar.f18736a;
            Objects.requireNonNull(str, "null reference");
            C4991sa z = haVar.m4191z(str);
            if (z != null) {
                haVar.m4203n(cVar, z);
                return;
            }
            return;
        }
        C4859ha haVar2 = this.f19056b.f18720a;
        C4788c cVar2 = this.f19055a;
        Objects.requireNonNull(haVar2);
        String str2 = cVar2.f18736a;
        Objects.requireNonNull(str2, "null reference");
        C4991sa z2 = haVar2.m4191z(str2);
        if (z2 != null) {
            haVar2.m4199r(cVar2, z2);
        }
    }
}
