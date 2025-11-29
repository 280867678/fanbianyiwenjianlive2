package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C2850c;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;
import java.util.concurrent.CancellationException;

/* renamed from: com.google.android.gms.common.api.internal.bu */
/* loaded from: classes.dex */
public class C2635bu extends AbstractDialogInterface$OnCancelListenerC2675dc {

    /* renamed from: e */
    private C3827l<Void> f19037e = new C3827l<>();

    /* renamed from: b */
    public static C2635bu m19643b(Activity activity) {
        AbstractC2704k a = m19760a(activity);
        C2635bu buVar = (C2635bu) a.mo19347a("GmsAvailabilityHelper", C2635bu.class);
        if (buVar == null) {
            return new C2635bu(a);
        }
        if (buVar.f19037e.m15567a().mo15591a()) {
            buVar.f19037e = new C3827l<>();
        }
        return buVar;
    }

    private C2635bu(AbstractC2704k kVar) {
        super(kVar);
        this.f18916a.mo19348a("GmsAvailabilityHelper", this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc
    /* renamed from: a */
    public final void mo19580a(ConnectionResult connectionResult, int i) {
        this.f19037e.m15565a(C2850c.m18999a(new Status(connectionResult.m19898c(), connectionResult.m19896e(), connectionResult.m19897d())));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc
    /* renamed from: f */
    protected final void mo19575f() {
        int a = this.f19114d.mo19198a((Context) this.f18916a.mo19351a());
        if (a == 0) {
            this.f19037e.m15564a((C3827l<Void>) null);
        } else if (!this.f19037e.m15567a().mo15591a()) {
            m19576b(new ConnectionResult(a, null), 0);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: e */
    public void mo19642e() {
        super.mo19642e();
        this.f19037e.m15563b(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    /* renamed from: g */
    public final AbstractC3826k<Void> m19641g() {
        return this.f19037e.m15567a();
    }
}
