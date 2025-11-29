package androidx.core.p007os;

import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;

/* renamed from: androidx.core.os.OperationCanceledException */
/* loaded from: classes.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(@Nullable String str) {
        super(ObjectsCompat.m39791a((Object) str, "The operation has been canceled."));
    }
}
