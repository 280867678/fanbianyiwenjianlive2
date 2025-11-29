package tencent.p558r7;

import tencent.p465o7.C4009wc;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.z5 */
/* loaded from: classes.dex */
public final class RunnableC5070z5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f19589a;

    /* renamed from: b */
    public final /* synthetic */ String f19590b;

    /* renamed from: c */
    public final /* synthetic */ String f19591c;

    /* renamed from: d */
    public final /* synthetic */ long f19592d;

    /* renamed from: e */
    public final /* synthetic */ BinderC4783b6 f19593e;

    public RunnableC5070z5(BinderC4783b6 b6Var, String str, String str2, String str3, long j) {
        this.f19593e = b6Var;
        this.f19589a = str;
        this.f19590b = str2;
        this.f19591c = str3;
        this.f19592d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4009wc.m5589b();
        if (this.f19593e.f18720a.m4219K().m4241v(null, C4924n3.f19193r0)) {
            String str = this.f19589a;
            if (str == null) {
                this.f19593e.f18720a.m4200q(this.f19590b, null);
                return;
            }
            this.f19593e.f18720a.m4200q(this.f19590b, new C4988s7(this.f19591c, str, this.f19592d));
        } else if (this.f19589a == null) {
            this.f19593e.f18720a.f18915l.m4154x().m4355r(this.f19590b, null);
        } else {
            C4772a8 x = this.f19593e.f18720a.f18915l.m4154x();
            String str2 = this.f19590b;
            x.mo4266h();
            synchronized (x) {
                String str3 = x.f18668m;
                if (str3 != null) {
                    str3.equals(str2);
                }
                x.f18668m = str2;
            }
        }
    }
}
