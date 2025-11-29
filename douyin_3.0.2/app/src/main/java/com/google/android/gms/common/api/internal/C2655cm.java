package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.AbstractC3818c;
import com.google.android.gms.tasks.AbstractC3826k;

/* renamed from: com.google.android.gms.common.api.internal.cm */
/* loaded from: classes.dex */
final class C2655cm implements AbstractC3818c<Boolean, Void> {
    @Override // com.google.android.gms.tasks.AbstractC3818c
    /* renamed from: a */
    public final /* synthetic */ Void mo13921a(@NonNull AbstractC3826k<Boolean> kVar) throws Exception {
        if (kVar.mo15569d().booleanValue()) {
            return null;
        }
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}
