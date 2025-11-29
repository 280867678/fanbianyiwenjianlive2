package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.p013b.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.C2793aa;

/* renamed from: com.google.android.gms.common.api.internal.ae */
/* loaded from: classes.dex */
public class C2592ae extends AbstractDialogInterface$OnCancelListenerC2675dc {

    /* renamed from: e */
    private final ArraySet<C2668cz<?>> f18925e = new ArraySet<>();

    /* renamed from: f */
    private C2695g f18926f;

    /* renamed from: a */
    public static void m19747a(Activity activity, C2695g gVar, C2668cz<?> czVar) {
        AbstractC2704k a = m19760a(activity);
        C2592ae aeVar = (C2592ae) a.mo19347a("ConnectionlessLifecycleHelper", C2592ae.class);
        if (aeVar == null) {
            aeVar = new C2592ae(a);
        }
        aeVar.f18926f = gVar;
        C2793aa.m19049a(czVar, "ApiKey cannot be null");
        aeVar.f18925e.add(czVar);
        gVar.m19491a(aeVar);
    }

    private C2592ae(AbstractC2704k kVar) {
        super(kVar);
        this.f18916a.mo19348a("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo19578b() {
        super.mo19578b();
        m19744i();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: c */
    public void mo19746c() {
        super.mo19746c();
        m19744i();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc, com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: d */
    public void mo15596d() {
        super.mo15596d();
        this.f18926f.m19484b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc
    /* renamed from: a */
    public final void mo19580a(ConnectionResult connectionResult, int i) {
        this.f18926f.m19486b(connectionResult, i);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractDialogInterface$OnCancelListenerC2675dc
    /* renamed from: f */
    protected final void mo19575f() {
        this.f18926f.m19479d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final ArraySet<C2668cz<?>> m19745g() {
        return this.f18925e;
    }

    /* renamed from: i */
    private final void m19744i() {
        if (!this.f18925e.isEmpty()) {
            this.f18926f.m19491a(this);
        }
    }
}
