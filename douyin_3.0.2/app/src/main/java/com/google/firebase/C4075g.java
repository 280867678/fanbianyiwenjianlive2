package com.google.firebase;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC2718u;

@KeepForSdk
/* renamed from: com.google.firebase.g */
/* loaded from: classes.dex */
public class C4075g implements AbstractC2718u {
    @Override // com.google.android.gms.common.api.internal.AbstractC2718u
    /* renamed from: a */
    public Exception mo14105a(Status status) {
        if (status.m19862g() == 8) {
            return new FirebaseException(status.m19860i());
        }
        return new FirebaseApiNotAvailableException(status.m19860i());
    }
}
