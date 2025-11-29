package tencent.p558r7;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import tencent.p465o7.AbstractC3743f1;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
/* renamed from: tencent.r7.ra */
/* loaded from: classes.dex */
public final class C4979ra implements AbstractC4867i6 {

    /* renamed from: a */
    public final AbstractC3743f1 f19374a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f19375b;

    public C4979ra(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3743f1 f1Var) {
        this.f19375b = appMeasurementDynamiteService;
        this.f19374a = f1Var;
    }

    @Override // tencent.p558r7.AbstractC4867i6
    /* renamed from: a */
    public final void mo3944a(String str, String str2, Bundle bundle, long j) {
        try {
            this.f19374a.mo6238i(str, str2, bundle, j);
        } catch (RemoteException e) {
            C4866i5 i5Var = this.f19375b.f1935a;
            if (i5Var != null) {
                i5Var.mo4174d().f19581i.m3908b("Event listener threw exception", e);
            }
        }
    }
}
