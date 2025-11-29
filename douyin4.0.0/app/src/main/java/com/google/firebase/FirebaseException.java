package com.google.firebase;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C3156aa;

/* loaded from: classes2.dex */
public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(@NonNull String str) {
        super(C3156aa.m21632a(str, (Object) "Detail message must not be empty"));
    }

    public FirebaseException(@NonNull String str, Throwable th) {
        super(C3156aa.m21632a(str, (Object) "Detail message must not be empty"), th);
    }
}
