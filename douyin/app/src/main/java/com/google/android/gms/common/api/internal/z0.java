package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;

/* loaded from: classes.dex */
final class z0 implements i.c {

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ v f5914c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z0(w0 w0Var, v vVar) {
        this.f5914c = vVar;
    }

    @Override // com.google.android.gms.common.api.i.c
    public final void a(@NonNull ConnectionResult connectionResult) {
        this.f5914c.a((v) new Status(8));
    }
}
