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
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;
import com.google.android.gms.signin.C4148b;
import com.google.android.gms.signin.internal.BinderC4154c;
import com.google.android.gms.signin.internal.zaj;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.internal.cf */
/* loaded from: classes.dex */
public final class BinderC3011cf extends BinderC4154c implements AbstractC2944i.AbstractC2946b, AbstractC2944i.AbstractC2947c {

    /* renamed from: c */
    private static C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> f21080c = C4148b.f23598a;

    /* renamed from: d */
    private final Context f21081d;

    /* renamed from: e */
    private final Handler f21082e;

    /* renamed from: f */
    private final C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> f21083f;

    /* renamed from: g */
    private Set<Scope> f21084g;

    /* renamed from: h */
    private C3228f f21085h;

    /* renamed from: i */
    private AbstractC4151e f21086i;

    /* renamed from: j */
    private AbstractC3014ci f21087j;

    @WorkerThread
    public BinderC3011cf(Context context, Handler handler, @NonNull C3228f fVar) {
        this(context, handler, fVar, f21080c);
    }

    @WorkerThread
    public BinderC3011cf(Context context, Handler handler, @NonNull C3228f fVar, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar) {
        this.f21081d = context;
        this.f21082e = handler;
        this.f21085h = (C3228f) C3156aa.m21634a(fVar, "ClientSettings must not be null");
        this.f21084g = fVar.m21511e();
        this.f21083f = aVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22214a(AbstractC3014ci ciVar) {
        AbstractC4151e eVar = this.f21086i;
        if (eVar != null) {
            eVar.mo21275a();
        }
        this.f21085h.m21515a(Integer.valueOf(System.identityHashCode(this)));
        C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar = this.f21083f;
        Context context = this.f21081d;
        Looper looper = this.f21082e.getLooper();
        C3228f fVar = this.f21085h;
        this.f21086i = (AbstractC4151e) aVar.mo18230a(context, looper, fVar, fVar.m21505k(), this, this);
        this.f21087j = ciVar;
        Set<Scope> set = this.f21084g;
        if (set == null || set.isEmpty()) {
            this.f21082e.post(new RunnableC3012cg(this));
        } else {
            this.f21086i.mo18228D();
        }
    }

    /* renamed from: a */
    public final AbstractC4151e m22217a() {
        return this.f21086i;
    }

    /* renamed from: b */
    public final void m22213b() {
        AbstractC4151e eVar = this.f21086i;
        if (eVar != null) {
            eVar.mo21275a();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    @WorkerThread
    /* renamed from: a */
    public final void mo22051a(@Nullable Bundle bundle) {
        this.f21086i.mo18224a(this);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    @WorkerThread
    /* renamed from: a */
    public final void mo22052a(int i) {
        this.f21086i.mo21275a();
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2947c
    @WorkerThread
    /* renamed from: a */
    public final void mo22050a(@NonNull ConnectionResult connectionResult) {
        this.f21087j.mo22007b(connectionResult);
    }

    @Override // com.google.android.gms.signin.internal.BinderC4154c, com.google.android.gms.signin.internal.AbstractC4155d
    @BinderThread
    /* renamed from: a */
    public final void mo18215a(zaj zajVar) {
        this.f21082e.post(new RunnableC3013ch(this, zajVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: b */
    public final void m22212b(zaj zajVar) {
        ConnectionResult a = zajVar.m18208a();
        if (a.m22484b()) {
            ResolveAccountResponse b = zajVar.m18207b();
            ConnectionResult b2 = b.m21653b();
            if (!b2.m22484b()) {
                String valueOf = String.valueOf(b2);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                sb.append("Sign-in succeeded with resolve account failure: ");
                sb.append(valueOf);
                Log.wtf("SignInCoordinator", sb.toString(), new Exception());
                this.f21087j.mo22007b(b2);
                this.f21086i.mo21275a();
                return;
            }
            this.f21087j.mo22008a(b.m21656a(), this.f21084g);
        } else {
            this.f21087j.mo22007b(a);
        }
        this.f21086i.mo21275a();
    }
}
