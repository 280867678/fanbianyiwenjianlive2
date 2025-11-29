package tencent.p186f7;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;
import tencent.p090c7.C1255b;
import tencent.p186f7.AbstractC1864b;
import tencent.p558r7.AbstractC4960q3;
import tencent.p558r7.C4936o3;
import tencent.p558r7.C5020v3;
import tencent.p558r7.RunnableC5025v8;
import tencent.p558r7.ServiceConnectionC5073z8;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.w */
/* loaded from: classes.dex */
public final class C1899w extends AbstractC1887k {

    /* renamed from: g */
    public final IBinder f9032g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC1864b f9033h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1899w(AbstractC1864b bVar, int i, IBinder iBinder, Bundle bundle) {
        super(bVar, i, bundle);
        this.f9033h = bVar;
        this.f9032g = iBinder;
    }

    @Override // tencent.p186f7.AbstractC1887k
    /* renamed from: d */
    public final void mo8656d(C1255b bVar) {
        AbstractC1864b.AbstractC1866b bVar2 = this.f9033h.f8959o;
        if (bVar2 != null) {
            ((ServiceConnectionC5073z8) bVar2).m3884a(bVar);
        }
        Objects.requireNonNull(this.f9033h);
        System.currentTimeMillis();
    }

    @Override // tencent.p186f7.AbstractC1887k
    /* renamed from: e */
    public final boolean mo8655e() {
        IInterface iInterface;
        try {
            IBinder iBinder = this.f9032g;
            Objects.requireNonNull(iBinder, "null reference");
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            Objects.requireNonNull(this.f9033h);
            if (!"com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                Objects.requireNonNull(this.f9033h);
                StringBuilder sb = new StringBuilder(97 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append("com.google.android.gms.measurement.internal.IMeasurementService");
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            AbstractC1864b bVar = this.f9033h;
            IBinder iBinder2 = this.f9032g;
            Objects.requireNonNull((C5020v3) bVar);
            if (iBinder2 == null) {
                iInterface = null;
            } else {
                IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                iInterface = queryLocalInterface instanceof AbstractC4960q3 ? (AbstractC4960q3) queryLocalInterface : new C4936o3(iBinder2);
            }
            if (iInterface == null) {
                return false;
            }
            if (!AbstractC1864b.m8677g(this.f9033h, 2, 4, iInterface) && !AbstractC1864b.m8677g(this.f9033h, 3, 4, iInterface)) {
                return false;
            }
            AbstractC1864b bVar2 = this.f9033h;
            bVar2.f8962r = null;
            AbstractC1864b.AbstractC1865a aVar = bVar2.f8958n;
            if (aVar != null) {
                ServiceConnectionC5073z8 z8Var = (ServiceConnectionC5073z8) aVar;
                C5817h0.m2442l("MeasurementServiceConnection.onConnected");
                synchronized (z8Var) {
                    try {
                        Objects.requireNonNull(z8Var.f19601b, "null reference");
                        z8Var.f19602c.f18755a.mo4177a().m4262r(new RunnableC5025v8(z8Var, (AbstractC4960q3) z8Var.f19601b.m8682b()));
                    } catch (DeadObjectException | IllegalStateException unused) {
                        z8Var.f19601b = null;
                        z8Var.f19600a = false;
                    }
                }
            }
            return true;
        } catch (RemoteException unused2) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
