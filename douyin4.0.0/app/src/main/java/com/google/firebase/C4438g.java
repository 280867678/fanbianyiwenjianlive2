package com.google.firebase;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC3081u;

@KeepForSdk
/* renamed from: com.google.firebase.g */
/* loaded from: classes2.dex */
public class C4438g implements AbstractC3081u {
    @Override // com.google.android.gms.common.api.internal.AbstractC3081u
    /* renamed from: a */
    public Exception mo16690a(Status status) {
        if (status.m22447g() == 8) {
            return new FirebaseException(status.m22445i());
        }
        return new FirebaseApiNotAvailableException(status.m22445i());
    }
}
