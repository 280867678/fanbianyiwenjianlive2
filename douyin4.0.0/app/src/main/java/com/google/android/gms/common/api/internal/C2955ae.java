package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.p013b.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.C3156aa;

/* renamed from: com.google.android.gms.common.api.internal.ae */
/* loaded from: classes.dex */
public class C2955ae extends AbstractDialogInterface$OnCancelListenerC3038dc {

    /* renamed from: e */
    private final ArraySet<C3031cz<?>> f20951e = new ArraySet<>();

    /* renamed from: f */
    private C3058g f20952f;

    /* renamed from: a */
    public static void m22332a(Activity activity, C3058g gVar, C3031cz<?> czVar) {
        AbstractC3067k a = m22345a(activity);
        C2955ae aeVar = (C2955ae) a.mo21932a("ConnectionlessLifecycleHelper", C2955ae.class);
        if (aeVar == null) {
            aeVar = new C2955ae(a);
        }
        aeVar.f20952f = gVar;
        C3156aa.m21634a(czVar, "ApiKey cannot be null");
        aeVar.f20951e.add(czVar);
        gVar.m22076a(aeVar);
    }

    private C2955ae(AbstractC3067k kVar) {
        super(kVar);
        this.f20942a.mo21933a("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo22163b() {
        super.mo22163b();
        m22329i();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: c */
    public void mo22331c() {
        super.mo22331c();
        m22329i();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: d */
    public void mo18181d() {
        super.mo18181d();
        this.f20952f.m22069b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc
    /* renamed from: a */
    public final void mo22165a(ConnectionResult connectionResult, int i) {
        this.f20952f.m22071b(connectionResult, i);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC3038dc
    /* renamed from: f */
    protected final void mo22160f() {
        this.f20952f.m22064d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final ArraySet<C3031cz<?>> m22330g() {
        return this.f20951e;
    }

    /* renamed from: i */
    private final void m22329i() {
        if (!this.f20951e.isEmpty()) {
            this.f20952f.m22076a(this);
        }
    }
}
