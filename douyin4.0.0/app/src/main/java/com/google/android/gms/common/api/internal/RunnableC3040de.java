package com.google.android.gms.common.api.internal;

import androidx.annotation.MainThread;
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.de */
/* loaded from: classes.dex */
public final class RunnableC3040de implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AbstractDialogInterface$OnCancelListenerC3038dc f21144a;

    /* renamed from: b */
    private final C3039dd f21145b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3040de(AbstractDialogInterface$OnCancelListenerC3038dc dcVar, C3039dd ddVar) {
        this.f21144a = dcVar;
        this.f21145b = ddVar;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        if (this.f21144a.f21138b) {
            ConnectionResult b = this.f21145b.m22157b();
            if (b.m22487a()) {
                this.f21144a.f20942a.startActivityForResult(GoogleApiActivity.m22455a(this.f21144a.m22346a(), b.m22482d(), this.f21145b.m22158a(), false), 1);
            } else if (this.f21144a.f21140d.mo21784a(b.m22483c())) {
                this.f21144a.f21140d.m21878a(this.f21144a.m22346a(), this.f21144a.f20942a, b.m22483c(), 2, this.f21144a);
            } else if (b.m22483c() == 18) {
                this.f21144a.f21140d.m21872a(this.f21144a.m22346a().getApplicationContext(), new C3041df(this, C3115d.m21879a(this.f21144a.m22346a(), this.f21144a)));
            } else {
                this.f21144a.mo22165a(b, this.f21145b.m22158a());
            }
        }
    }
}
