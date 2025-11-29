package tencent.p558r7;

import android.content.ServiceConnection;
import android.os.Bundle;
import com.umeng.commonsdk.proguard.UMCommonContent;
import tencent.p465o7.AbstractC3922r0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.o4 */
/* loaded from: classes.dex */
public final class RunnableC4937o4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3922r0 f19254a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnection f19255b;

    /* renamed from: c */
    public final /* synthetic */ ServiceConnectionC4949p4 f19256c;

    public RunnableC4937o4(ServiceConnectionC4949p4 p4Var, AbstractC3922r0 r0Var, ServiceConnection serviceConnection) {
        this.f19256c = p4Var;
        this.f19254a = r0Var;
        this.f19255b = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC4949p4 p4Var = this.f19256c;
        C4961q4 q4Var = p4Var.f19290b;
        String str = p4Var.f19289a;
        AbstractC3922r0 r0Var = this.f19254a;
        q4Var.f19312a.mo4177a().mo4266h();
        Bundle bundle = new Bundle();
        bundle.putString(UMCommonContent.f4376n, str);
        try {
            if (r0Var.mo5778a(bundle) == null) {
                q4Var.f19312a.mo4174d().f19578f.m3909a("Install Referrer Service returned a null response");
            }
        } catch (Exception e) {
            q4Var.f19312a.mo4174d().f19578f.m3908b("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        q4Var.f19312a.mo4177a().mo4266h();
        C4866i5.m4168j();
        throw null;
    }
}
