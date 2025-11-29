package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C3213c;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import java.util.concurrent.CancellationException;

/* renamed from: com.google.android.gms.common.api.internal.bu */
/* loaded from: classes.dex */
public class C2998bu extends AbstractDialogInterface$OnCancelListenerC3038dc {

    /* renamed from: e */
    private C4190l<Void> f21063e = new C4190l<>();

    /* renamed from: b */
    public static C2998bu m22228b(Activity activity) {
        AbstractC3067k a = m22345a(activity);
        C2998bu buVar = (C2998bu) a.mo21932a("GmsAvailabilityHelper", C2998bu.class);
        if (buVar == null) {
            return new C2998bu(a);
        }
        if (buVar.f21063e.m18152a().mo18176a()) {
            buVar.f21063e = new C4190l<>();
        }
        return buVar;
    }

    private C2998bu(AbstractC3067k kVar) {
        super(kVar);
        this.f20942a.mo21933a("GmsAvailabilityHelper", this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc
    /* renamed from: a */
    public final void mo22165a(ConnectionResult connectionResult, int i) {
        this.f21063e.m18150a(C3213c.m21584a(new Status(connectionResult.m22483c(), connectionResult.m22481e(), connectionResult.m22482d())));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc
    /* renamed from: f */
    protected final void mo22160f() {
        int a = this.f21140d.mo21783a((Context) this.f20942a.mo21936a());
        if (a == 0) {
            this.f21063e.m18149a((C4190l<Void>) null);
        } else if (!this.f21063e.m18152a().mo18176a()) {
            m22161b(new ConnectionResult(a, null), 0);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: e */
    public void mo22227e() {
        super.mo22227e();
        this.f21063e.m18148b(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    /* renamed from: g */
    public final AbstractC4189k<Void> m22226g() {
        return this.f21063e.m18152a();
    }
}
