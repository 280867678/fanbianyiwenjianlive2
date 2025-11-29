package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.k;

/* loaded from: classes.dex */
final class m2 implements c<Boolean, Void> {
    @Override // com.google.android.gms.tasks.c
    public final /* synthetic */ Void a(@NonNull k<Boolean> kVar) throws Exception {
        if (kVar.b().booleanValue()) {
            return null;
        }
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}
