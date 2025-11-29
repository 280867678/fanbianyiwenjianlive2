package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class p0 implements e.b {
    private final /* synthetic */ i.c o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p0(i.c cVar) {
        this.o0 = cVar;
    }

    @Override // com.google.android.gms.common.internal.e.b
    public final void a(@NonNull ConnectionResult connectionResult) {
        this.o0.a(connectionResult);
    }
}
