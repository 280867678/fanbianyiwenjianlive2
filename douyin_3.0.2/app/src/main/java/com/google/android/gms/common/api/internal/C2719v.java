package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.Status;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.v */
/* loaded from: classes.dex */
public class C2719v extends BasePendingResult<Status> {
    public C2719v(AbstractC2581i iVar) {
        super(iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* renamed from: b */
    public /* synthetic */ Status mo19024b(Status status) {
        return status;
    }

    @Deprecated
    public C2719v(Looper looper) {
        super(looper);
    }
}
