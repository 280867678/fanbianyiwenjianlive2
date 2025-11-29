package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.common.api.internal.az */
/* loaded from: classes.dex */
final class C2613az implements AbstractC2581i.AbstractC2584c {

    /* renamed from: a */
    private final /* synthetic */ C2719v f19001a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2613az(C2610aw awVar, C2719v vVar) {
        this.f19001a = vVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2584c
    /* renamed from: a */
    public final void mo19465a(@NonNull ConnectionResult connectionResult) {
        this.f19001a.m19768b((C2719v) new Status(8));
    }
}
