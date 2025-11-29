package androidx.room.p059c;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.room.c.f */
/* loaded from: classes.dex */
public class SneakyThrow {
    /* renamed from: a */
    public static void m35951a(@NonNull Exception exc) {
        m35950a((Throwable) exc);
    }

    /* renamed from: a */
    private static <E extends Throwable> void m35950a(@NonNull Throwable th) throws Throwable {
        throw th;
    }

    private SneakyThrow() {
    }
}
