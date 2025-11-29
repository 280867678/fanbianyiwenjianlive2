package com.google.firebase;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C2793aa;

/* loaded from: classes.dex */
public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(@NonNull String str) {
        super(C2793aa.m19047a(str, (Object) "Detail message must not be empty"));
    }

    public FirebaseException(@NonNull String str, Throwable th) {
        super(C2793aa.m19047a(str, (Object) "Detail message must not be empty"), th);
    }
}
