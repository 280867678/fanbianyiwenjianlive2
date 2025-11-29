package tencent.p558r7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import tencent.p465o7.AbstractBinderC3907q0;
import tencent.p465o7.AbstractC3922r0;
import tencent.p465o7.C3892p0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.p4 */
/* loaded from: classes.dex */
public final class ServiceConnectionC4949p4 implements ServiceConnection {

    /* renamed from: a */
    public final String f19289a;

    /* renamed from: b */
    public final /* synthetic */ C4961q4 f19290b;

    public ServiceConnectionC4949p4(C4961q4 q4Var, String str) {
        this.f19290b = q4Var;
        this.f19289a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder != null) {
            try {
                int i = AbstractBinderC3907q0.f16025a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                AbstractC3922r0 p0Var = queryLocalInterface instanceof AbstractC3922r0 ? (AbstractC3922r0) queryLocalInterface : new C3892p0(iBinder);
                if (p0Var == null) {
                    this.f19290b.f19312a.mo4174d().f19581i.m3909a("Install Referrer Service implementation was not found");
                    return;
                }
                this.f19290b.f19312a.mo4174d().f19586n.m3909a("Install Referrer Service connected");
                this.f19290b.f19312a.mo4177a().m4262r(new RunnableC4937o4(this, p0Var, this));
            } catch (RuntimeException e) {
                this.f19290b.f19312a.mo4174d().f19581i.m3908b("Exception occurred while calling Install Referrer API", e);
            }
        } else {
            this.f19290b.f19312a.mo4174d().f19581i.m3909a("Install Referrer connection returned with null binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f19290b.f19312a.mo4174d().f19586n.m3909a("Install Referrer Service disconnected");
    }
}
