package androidx.room.c2;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* compiled from: SneakyThrow.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class f {
    private f() {
    }

    public static void a(@NonNull Exception exc) {
        a((Throwable) exc);
    }

    private static <E extends Throwable> void a(@NonNull Throwable th) throws Throwable {
        throw th;
    }
}
