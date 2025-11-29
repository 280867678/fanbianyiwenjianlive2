package com.google.android.gms.common.api.internal;

import androidx.annotation.MainThread;
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.de */
/* loaded from: classes.dex */
public final class RunnableC2677de implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AbstractDialogInterface$OnCancelListenerC2675dc f19118a;

    /* renamed from: b */
    private final C2676dd f19119b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2677de(AbstractDialogInterface$OnCancelListenerC2675dc dcVar, C2676dd ddVar) {
        this.f19118a = dcVar;
        this.f19119b = ddVar;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        if (this.f19118a.f19112b) {
            ConnectionResult b = this.f19119b.m19572b();
            if (b.m19902a()) {
                this.f19118a.f18916a.startActivityForResult(GoogleApiActivity.m19870a(this.f19118a.m19761a(), b.m19897d(), this.f19119b.m19573a(), false), 1);
            } else if (this.f19118a.f19114d.mo19199a(b.m19898c())) {
                this.f19118a.f19114d.m19293a(this.f19118a.m19761a(), this.f19118a.f18916a, b.m19898c(), 2, this.f19118a);
            } else if (b.m19898c() == 18) {
                this.f19118a.f19114d.m19287a(this.f19118a.m19761a().getApplicationContext(), new C2678df(this, C2752d.m19294a(this.f19118a.m19761a(), this.f19118a)));
            } else {
                this.f19118a.mo19580a(b, this.f19119b.m19573a());
            }
        }
    }
}
