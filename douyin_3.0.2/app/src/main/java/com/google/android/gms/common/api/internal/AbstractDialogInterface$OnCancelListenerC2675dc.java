package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.HandlerC3051o;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.common.api.internal.dc */
/* loaded from: classes.dex */
public abstract class AbstractDialogInterface$OnCancelListenerC2675dc extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: b */
    protected volatile boolean f19112b;

    /* renamed from: c */
    protected final AtomicReference<C2676dd> f19113c;

    /* renamed from: d */
    protected final C2752d f19114d;

    /* renamed from: e */
    private final Handler f19115e;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractDialogInterface$OnCancelListenerC2675dc(AbstractC2704k kVar) {
        this(kVar, C2752d.m19299a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo19580a(ConnectionResult connectionResult, int i);

    /* renamed from: f */
    protected abstract void mo19575f();

    @VisibleForTesting
    private AbstractDialogInterface$OnCancelListenerC2675dc(AbstractC2704k kVar, C2752d dVar) {
        super(kVar);
        this.f19113c = new AtomicReference<>(null);
        this.f19115e = new HandlerC3051o(Looper.getMainLooper());
        this.f19114d = dVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        mo19580a(new ConnectionResult(13, null), m19579a(this.f19113c.get()));
        m19574h();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: a */
    public void mo19581a(Bundle bundle) {
        super.mo19581a(bundle);
        if (bundle != null) {
            this.f19113c.set(bundle.getBoolean("resolving_error", false) ? new C2676dd(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo19577b(Bundle bundle) {
        super.mo19577b(bundle);
        C2676dd ddVar = this.f19113c.get();
        if (ddVar != null) {
            bundle.putBoolean("resolving_error", true);
            bundle.putInt("failed_client_id", ddVar.m19573a());
            bundle.putInt("failed_status", ddVar.m19572b().m19898c());
            bundle.putParcelable("failed_resolution", ddVar.m19572b().m19897d());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: b */
    public void mo19578b() {
        super.mo19578b();
        this.f19112b = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: a */
    public void mo19582a(int i, int i2, Intent intent) {
        C2676dd ddVar = this.f19113c.get();
        boolean z = true;
        switch (i) {
            case 1:
                if (i2 != -1) {
                    if (i2 == 0) {
                        int i3 = 13;
                        if (intent != null) {
                            i3 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                        }
                        C2676dd ddVar2 = new C2676dd(new ConnectionResult(i3, null), m19579a(ddVar));
                        this.f19113c.set(ddVar2);
                        ddVar = ddVar2;
                        z = false;
                        break;
                    }
                    z = false;
                    break;
                }
                break;
            case 2:
                int a = this.f19114d.mo19198a((Context) m19761a());
                if (a != 0) {
                    z = false;
                }
                if (ddVar != null) {
                    if (ddVar.m19572b().m19898c() == 18 && a == 18) {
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
            m19574h();
        } else if (ddVar != null) {
            mo19580a(ddVar.m19572b(), ddVar.m19573a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /* renamed from: d */
    public void mo15596d() {
        super.mo15596d();
        this.f19112b = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final void m19574h() {
        this.f19113c.set(null);
        mo19575f();
    }

    /* renamed from: b */
    public final void m19576b(ConnectionResult connectionResult, int i) {
        C2676dd ddVar = new C2676dd(connectionResult, i);
        if (this.f19113c.compareAndSet(null, ddVar)) {
            this.f19115e.post(new RunnableC2677de(this, ddVar));
        }
    }

    /* renamed from: a */
    private static int m19579a(@Nullable C2676dd ddVar) {
        if (ddVar == null) {
            return -1;
        }
        return ddVar.m19573a();
    }
}
