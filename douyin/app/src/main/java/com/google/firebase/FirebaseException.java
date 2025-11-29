package com.google.firebase;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.a0;

/* loaded from: classes.dex */
public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(@NonNull String str) {
        super(a0.a(str, (Object) "Detail message must not be empty"));
    }

    public FirebaseException(@NonNull String str, Throwable th) {
        super(a0.a(str, (Object) "Detail message must not be empty"), th);
    }
}
