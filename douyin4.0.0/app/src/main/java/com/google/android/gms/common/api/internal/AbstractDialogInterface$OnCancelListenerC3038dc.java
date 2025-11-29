package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.HandlerC3414o;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.common.api.internal.dc */
/* loaded from: classes.dex */
public abstract class AbstractDialogInterface$OnCancelListenerC3038dc extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: b */
    protected volatile boolean f21138b;

    /* renamed from: c */
    protected final AtomicReference<C3039dd> f21139c;

    /* renamed from: d */
    protected final C3115d f21140d;

    /* renamed from: e */
    private final Handler f21141e;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractDialogInterface$OnCancelListenerC3038dc(AbstractC3067k kVar) {
        this(kVar, C3115d.m21884a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo22165a(ConnectionResult connectionResult, int i);

    /* renamed from: f */
    protected abstract void mo22160f();

    @VisibleForTesting
    private AbstractDialogInterface$OnCancelListenerC3038dc(AbstractC3067k kVar, C3115d dVar) {
        super(kVar);
        this.f21139c = new AtomicReference<>(null);
        this.f21141e = new HandlerC3414o(Looper.getMainLooper());
        this.f21140d = dVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        mo22165a(new ConnectionResult(13, null), m22164a(this.f21139c.get()));
        m22159h();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: a */
    public void mo22166a(Bundle bundle) {
        super.mo22166a(bundle);
        if (bundle != null) {
            this.f21139c.set(bundle.getBoolean("resolving_error", false) ? new C3039dd(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo22162b(Bundle bundle) {
        super.mo22162b(bundle);
        C3039dd ddVar = this.f21139c.get();
        if (ddVar != null) {
            bundle.putBoolean("resolving_error", true);
            bundle.putInt("failed_client_id", ddVar.m22158a());
            bundle.putInt("failed_status", ddVar.m22157b().m22483c());
            bundle.putParcelable("failed_resolution", ddVar.m22157b().m22482d());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo22163b() {
        super.mo22163b();
        this.f21138b = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: a */
    public void mo22167a(int i, int i2, Intent intent) {
        C3039dd ddVar = this.f21139c.get();
        boolean z = true;
        switch (i) {
            case 1:
                if (i2 != -1) {
                    if (i2 == 0) {
                        int i3 = 13;
                        if (intent != null) {
                            i3 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                        }
                        C3039dd ddVar2 = new C3039dd(new ConnectionResult(i3, null), m22164a(ddVar));
                        this.f21139c.set(ddVar2);
                        ddVar = ddVar2;
                        z = false;
                        break;
                    }
                    z = false;
                    break;
                }
                break;
            case 2:
                int a = this.f21140d.mo21783a((Context) m22346a());
                if (a != 0) {
                    z = false;
                }
                if (ddVar != null) {
                    if (ddVar.m22157b().m22483c() == 18 && a == 18) {
                        return;
                    }
                } else {
                    return;
                }
                break;
            default:
                z = false;
                break;
        }
        if (z) {
            m22159h();
        } else if (ddVar != null) {
            mo22165a(ddVar.m22157b(), ddVar.m22158a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: d */
    public void mo18181d() {
        super.mo18181d();
        this.f21138b = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final void m22159h() {
        this.f21139c.set(null);
        mo22160f();
    }

    /* renamed from: b */
    public final void m22161b(ConnectionResult connectionResult, int i) {
        C3039dd ddVar = new C3039dd(connectionResult, i);
        if (this.f21139c.compareAndSet(null, ddVar)) {
            this.f21141e.post(new RunnableC3040de(this, ddVar));
        }
    }

    /* renamed from: a */
    private static int m22164a(@Nullable C3039dd ddVar) {
        if (ddVar == null) {
            return -1;
        }
        return ddVar.m22158a();
    }
}
