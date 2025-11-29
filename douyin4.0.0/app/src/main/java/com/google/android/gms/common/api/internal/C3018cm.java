package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.AbstractC4181c;
import com.google.android.gms.tasks.AbstractC4189k;

/* renamed from: com.google.android.gms.common.api.internal.cm */
/* loaded from: classes.dex */
final class C3018cm implements AbstractC4181c<Boolean, Void> {
    @Override // com.google.android.gms.tasks.AbstractC4181c
    /* renamed from: a */
    public final /* synthetic */ Void mo16506a(@NonNull AbstractC4189k<Boolean> kVar) throws Exception {
        if (kVar.mo18154d().booleanValue()) {
            return null;
        }
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}
