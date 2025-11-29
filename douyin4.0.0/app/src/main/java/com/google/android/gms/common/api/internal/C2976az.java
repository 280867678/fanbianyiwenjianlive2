package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.common.api.internal.az */
/* loaded from: classes.dex */
final class C2976az implements AbstractC2944i.AbstractC2947c {

    /* renamed from: a */
    private final /* synthetic */ C3082v f21027a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2976az(C2973aw awVar, C3082v vVar) {
        this.f21027a = vVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2947c
    /* renamed from: a */
    public final void mo22050a(@NonNull ConnectionResult connectionResult) {
        this.f21027a.m22353b((C3082v) new Status(8));
    }
}
