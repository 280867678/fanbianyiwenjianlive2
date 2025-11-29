package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;
import com.google.android.gms.signin.C3785b;
import com.google.android.gms.signin.internal.BinderC3791c;
import com.google.android.gms.signin.internal.zaj;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.internal.cf */
/* loaded from: classes.dex */
public final class BinderC2648cf extends BinderC3791c implements AbstractC2581i.AbstractC2583b, AbstractC2581i.AbstractC2584c {

    /* renamed from: c */
    private static C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> f19054c = C3785b.f21572a;

    /* renamed from: d */
    private final Context f19055d;

    /* renamed from: e */
    private final Handler f19056e;

    /* renamed from: f */
    private final C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> f19057f;

    /* renamed from: g */
    private Set<Scope> f19058g;

    /* renamed from: h */
    private C2865f f19059h;

    /* renamed from: i */
    private AbstractC3788e f19060i;

    /* renamed from: j */
    private AbstractC2651ci f19061j;

    @WorkerThread
    public BinderC2648cf(Context context, Handler handler, @NonNull C2865f fVar) {
        this(context, handler, fVar, f19054c);
    }

    @WorkerThread
    public BinderC2648cf(Context context, Handler handler, @NonNull C2865f fVar, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar) {
        this.f19055d = context;
        this.f19056e = handler;
        this.f19059h = (C2865f) C2793aa.m19049a(fVar, "ClientSettings must not be null");
        this.f19058g = fVar.m18926e();
        this.f19057f = aVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m19629a(AbstractC2651ci ciVar) {
        AbstractC3788e eVar = this.f19060i;
        if (eVar != null) {
            eVar.mo18690a();
        }
        this.f19059h.m18930a(Integer.valueOf(System.identityHashCode(this)));
        C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar = this.f19057f;
        Context context = this.f19055d;
        Looper looper = this.f19056e.getLooper();
        C2865f fVar = this.f19059h;
        this.f19060i = (AbstractC3788e) aVar.mo15645a(context, looper, fVar, fVar.m18920k(), this, this);
        this.f19061j = ciVar;
        Set<Scope> set = this.f19058g;
        if (set == null || set.isEmpty()) {
            this.f19056e.post(new RunnableC2649cg(this));
        } else {
            this.f19060i.mo15643D();
        }
    }

    /* renamed from: a */
    public final AbstractC3788e m19632a() {
        return this.f19060i;
    }

    /* renamed from: b */
    public final void m19628b() {
        AbstractC3788e eVar = this.f19060i;
        if (eVar != null) {
            eVar.mo18690a();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    @WorkerThread
    /* renamed from: a */
    public final void mo19466a(@Nullable Bundle bundle) {
        this.f19060i.mo15639a(this);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    @WorkerThread
    /* renamed from: a */
    public final void mo19467a(int i) {
        this.f19060i.mo18690a();
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2584c
    @WorkerThread
    /* renamed from: a */
    public final void mo19465a(@NonNull ConnectionResult connectionResult) {
        this.f19061j.mo19422b(connectionResult);
    }

    @Override // com.google.android.gms.signin.internal.BinderC3791c, com.google.android.gms.signin.internal.AbstractC3792d
    @BinderThread
    /* renamed from: a */
    public final void mo15630a(zaj zajVar) {
        this.f19056e.post(new RunnableC2650ch(this, zajVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: b */
    public final void m19627b(zaj zajVar) {
        ConnectionResult a = zajVar.m15623a();
        if (a.m19899b()) {
            ResolveAccountResponse b = zajVar.m15622b();
            ConnectionResult b2 = b.m19068b();
            if (!b2.m19899b()) {
                String valueOf = String.valueOf(b2);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                sb.append("Sign-in succeeded with resolve account failure: ");
                sb.append(valueOf);
                Log.wtf("SignInCoordinator", sb.toString(), new Exception());
                this.f19061j.mo19422b(b2);
                this.f19060i.mo18690a();
                return;
            }
            this.f19061j.mo19423a(b.m19071a(), this.f19058g);
        } else {
            this.f19061j.mo19422b(a);
        }
        this.f19060i.mo18690a();
    }
}
