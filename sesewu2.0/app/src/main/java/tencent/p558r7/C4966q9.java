package tencent.p558r7;

import android.os.Handler;
import android.os.Looper;
import tencent.p465o7.HandlerC3967u0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.q9 */
/* loaded from: classes.dex */
public final class C4966q9 extends AbstractC4781b4 {

    /* renamed from: c */
    public Handler f19322c;

    /* renamed from: d */
    public final C4954p9 f19323d = new C4954p9(this);

    /* renamed from: e */
    public final C4942o9 f19324e = new C4942o9(this);

    /* renamed from: f */
    public final C4918m9 f19325f = new C4918m9(this);

    public C4966q9(C4866i5 i5Var) {
        super(i5Var);
    }

    @Override // tencent.p558r7.AbstractC4781b4
    /* renamed from: k */
    public final boolean mo3936k() {
        return false;
    }

    /* renamed from: l */
    public final void m3954l() {
        mo4266h();
        if (this.f19322c == null) {
            this.f19322c = new HandlerC3967u0(Looper.getMainLooper());
        }
    }
}
