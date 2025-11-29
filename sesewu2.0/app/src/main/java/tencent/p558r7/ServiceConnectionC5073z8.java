package tencent.p558r7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import tencent.p090c7.C1255b;
import tencent.p186f7.AbstractC1864b;
import tencent.p248h7.C2236a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.z8 */
/* loaded from: classes.dex */
public final class ServiceConnectionC5073z8 implements ServiceConnection, AbstractC1864b.AbstractC1865a, AbstractC1864b.AbstractC1866b {

    /* renamed from: a */
    public volatile boolean f19600a;

    /* renamed from: b */
    public volatile C5020v3 f19601b;

    /* renamed from: c */
    public final /* synthetic */ C4773a9 f19602c;

    public ServiceConnectionC5073z8(C4773a9 a9Var) {
        this.f19602c = a9Var;
    }

    /* renamed from: a */
    public final void m3884a(C1255b bVar) {
        C5817h0.m2442l("MeasurementServiceConnection.onConnectionFailed");
        C5068z3 z3Var = this.f19602c.f18755a.f18957i;
        if (z3Var == null || !z3Var.m4273n()) {
            z3Var = null;
        }
        if (z3Var != null) {
            z3Var.f19581i.m3908b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.f19600a = false;
            this.f19601b = null;
        }
        this.f19602c.f18755a.mo4177a().m4262r(new RunnableC5049x8(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC4960q3 o3Var;
        C5817h0.m2442l("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f19600a = false;
                this.f19602c.f18755a.mo4174d().f19578f.m3909a("Service connected with null binder");
                return;
            }
            AbstractC4960q3 q3Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    if (queryLocalInterface instanceof AbstractC4960q3) {
                        o3Var = (AbstractC4960q3) queryLocalInterface;
                    } else {
                        o3Var = new C4936o3(iBinder);
                    }
                    q3Var = o3Var;
                    this.f19602c.f18755a.mo4174d().f19586n.m3909a("Bound to IMeasurementService interface");
                } else {
                    this.f19602c.f18755a.mo4174d().f19578f.m3908b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f19602c.f18755a.mo4174d().f19578f.m3909a("Service connect failed to get IMeasurementService");
            }
            if (q3Var == null) {
                this.f19600a = false;
                try {
                    C2236a b = C2236a.m8323b();
                    C4773a9 a9Var = this.f19602c;
                    b.m8322c(a9Var.f18755a.f18949a, a9Var.f18669c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f19602c.f18755a.mo4177a().m4262r(new RunnableC5001t8(this, q3Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C5817h0.m2442l("MeasurementServiceConnection.onServiceDisconnected");
        this.f19602c.f18755a.mo4174d().f19585m.m3909a("Service disconnected");
        this.f19602c.f18755a.mo4177a().m4262r(new RunnableC5013u8(this, componentName));
    }
}
