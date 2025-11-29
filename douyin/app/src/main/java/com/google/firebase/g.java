package com.google.firebase;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.u;

@KeepForSdk
/* loaded from: classes.dex */
public class g implements u {
    @Override // com.google.android.gms.common.api.internal.u
    public Exception a(Status status) {
        if (status.Y() == 8) {
            return new FirebaseException(status.e0());
        }
        return new FirebaseApiNotAvailableException(status.e0());
    }
}
