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
import c.c.a.a.g.b;
import c.c.a.a.g.e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.signin.internal.c;
import com.google.android.gms.signin.internal.zaj;
import java.util.Set;

/* loaded from: classes.dex */
public final class f2 extends c implements i.b, i.c {
    private static a.AbstractC0213a<? extends e, c.c.a.a.g.a> k = b.f2732c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f5808d;
    private final Handler e;
    private final a.AbstractC0213a<? extends e, c.c.a.a.g.a> f;
    private Set<Scope> g;
    private f h;
    private e i;
    private i2 j;

    @WorkerThread
    public f2(Context context, Handler handler, @NonNull f fVar) {
        this(context, handler, fVar, k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void b(zaj zajVar) {
        ConnectionResult X = zajVar.X();
        if (X.b0()) {
            ResolveAccountResponse Y = zajVar.Y();
            ConnectionResult Y2 = Y.Y();
            if (!Y2.b0()) {
                String valueOf = String.valueOf(Y2);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                sb.append("Sign-in succeeded with resolve account failure: ");
                sb.append(valueOf);
                Log.wtf("SignInCoordinator", sb.toString(), new Exception());
                this.j.b(Y2);
                this.i.disconnect();
                return;
            }
            this.j.a(Y.X(), this.g);
        } else {
            this.j.b(X);
        }
        this.i.disconnect();
    }

    @WorkerThread
    public final void a(i2 i2Var) {
        e eVar = this.i;
        if (eVar != null) {
            eVar.disconnect();
        }
        this.h.a(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0213a<? extends e, c.c.a.a.g.a> aVar = this.f;
        Context context = this.f5808d;
        Looper looper = this.e.getLooper();
        f fVar = this.h;
        this.i = (e) aVar.a(context, looper, fVar, fVar.k(), this, this);
        this.j = i2Var;
        Set<Scope> set = this.g;
        if (set == null || set.isEmpty()) {
            this.e.post(new g2(this));
        } else {
            this.i.connect();
        }
    }

    @Override // com.google.android.gms.common.api.i.b
    @WorkerThread
    public final void g(int i) {
        this.i.disconnect();
    }

    public final e v() {
        return this.i;
    }

    public final void w() {
        e eVar = this.i;
        if (eVar != null) {
            eVar.disconnect();
        }
    }

    @WorkerThread
    public f2(Context context, Handler handler, @NonNull f fVar, a.AbstractC0213a<? extends e, c.c.a.a.g.a> aVar) {
        this.f5808d = context;
        this.e = handler;
        this.h = (f) a0.a(fVar, "ClientSettings must not be null");
        this.g = fVar.j();
        this.f = aVar;
    }

    @Override // com.google.android.gms.common.api.i.b
    @WorkerThread
    public final void a(@Nullable Bundle bundle) {
        this.i.a(this);
    }

    @Override // com.google.android.gms.common.api.i.c
    @WorkerThread
    public final void a(@NonNull ConnectionResult connectionResult) {
        this.j.b(connectionResult);
    }

    @Override // com.google.android.gms.signin.internal.c, com.google.android.gms.signin.internal.d
    @BinderThread
    public final void a(zaj zajVar) {
        this.e.post(new h2(this, zajVar));
    }
}
