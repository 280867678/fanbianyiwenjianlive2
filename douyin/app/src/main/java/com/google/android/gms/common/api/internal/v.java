package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;

@KeepForSdk
/* loaded from: classes.dex */
public class v extends BasePendingResult<Status> {
    public v(i iVar) {
        super(iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public /* synthetic */ Status b(Status status) {
        return status;
    }

    @Deprecated
    public v(Looper looper) {
        super(looper);
    }
}
